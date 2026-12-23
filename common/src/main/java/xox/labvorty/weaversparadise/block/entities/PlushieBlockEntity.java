package xox.labvorty.weaversparadise.block.entities;

import com.mojang.authlib.properties.PropertyMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class PlushieBlockEntity extends BlockEntity {
    private static final UUID DEFAULT_PROFILE_ID = new UUID(0, 0);
    private static final long PROFILE_REFRESH_INTERVAL = TimeUnit.HOURS.toMillis(24);
    private static final long PROFILE_RETRY_INTERVAL = TimeUnit.MINUTES.toMillis(1);

    private ResolvableProfile profile;
    private long profileResolvedAt;
    private long nextProfileAttempt;
    private long profileRevision;
    private boolean resolvingProfile;

    public PlushieBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.PLUSHIE_BE.get(), pos, state);
    }

    public void setProfile(ResolvableProfile profile) {
        if (Objects.equals(this.profile, profile)) return;

        this.profile = profile;
        profileRevision++;
        profileResolvedAt = 0;
        nextProfileAttempt = 0;
        resolvingProfile = false;

        syncProfile();
    }

    public long getProfileRevision() {
        return profileRevision;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, PlushieBlockEntity plushie) {
        if (level instanceof ServerLevel serverLevel && level.getGameTime() % 20 == 0) {
            plushie.refreshProfile(serverLevel);
        }
    }

    private void refreshProfile(ServerLevel serverLevel) {
        ResolvableProfile current = profile;
        if (current == null || resolvingProfile || current.id().filter(DEFAULT_PROFILE_ID::equals).isPresent() || (current.id().isEmpty() && current.name().isEmpty())) return;

        long now = System.currentTimeMillis();
        if (now < nextProfileAttempt) return;
        if (current.isResolved() && profileResolvedAt > 0 && now >= profileResolvedAt && now - profileResolvedAt < PROFILE_REFRESH_INTERVAL) return;

        // Resolve by UUID whenever possible, even if the existing profile is complete.
        // An ID-only (or name-only) request forces resolution instead of returning the old properties.
        ResolvableProfile request = current.id().isPresent()
                ? new ResolvableProfile(Optional.empty(), current.id(), new PropertyMap())
                : new ResolvableProfile(current.name(), Optional.empty(), new PropertyMap());

        long revision = profileRevision;
        resolvingProfile = true;
        nextProfileAttempt = now + PROFILE_RETRY_INTERVAL;

        request.resolve().copy().orTimeout(15, TimeUnit.SECONDS).whenComplete((resolved, failure) ->
                serverLevel.getServer().execute(() -> {
                    if (profileRevision != revision || profile != current) return;
                    resolvingProfile = false;
                    if (isRemoved() || level != serverLevel) return;

                    if (failure != null || resolved == null || !resolved.isResolved() || resolved.id().isEmpty() || resolved.name().isEmpty() || (current.id().isPresent() && !current.id().equals(resolved.id()))) return;

                    // Keep the existing texture properties if a refresh returns incomplete data.
                    if (current.properties().containsKey("textures") && !resolved.properties().containsKey("textures")) return;

                    profileResolvedAt = System.currentTimeMillis();
                    if (!Objects.equals(current, resolved)) {
                        profile = resolved;
                        syncProfile();
                    } else {
                        setChanged();
                    }
                }));
    }

    private void syncProfile() {
        setChanged();
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    @Nullable
    public ResolvableProfile getProfile() {
        return profile;
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        if (profile != null) {
            ResolvableProfile.CODEC.encodeStart(NbtOps.INSTANCE, profile)
                    .resultOrPartial(err -> {})
                    .ifPresent(encoded -> tag.put("profile", encoded));
            tag.putLong("profile_resolved_at", profileResolvedAt);
        }
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        ResolvableProfile loaded = tag.contains("profile")
                ? ResolvableProfile.CODEC.parse(NbtOps.INSTANCE, tag.get("profile"))
                        .resultOrPartial(err -> {}).orElse(null)
                : null;
        if (!Objects.equals(profile, loaded)) {
            profileRevision++;
            resolvingProfile = false;
            nextProfileAttempt = 0;
            profile = loaded;
        }
        profileResolvedAt = tag.getLong("profile_resolved_at");
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.@NotNull Builder builder) {
        super.collectImplicitComponents(builder);
        if (profile != null) {
            builder.set(DataComponents.PROFILE, profile);
        }
    }

    @Override
    public void applyImplicitComponents(@NotNull DataComponentInput componentInput) {
        super.applyImplicitComponents(componentInput);
        ResolvableProfile value = componentInput.get(DataComponents.PROFILE);
        if (value != null) setProfile(value);
    }
}