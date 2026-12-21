package xox.labvorty.weaversparadise.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseEntities;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;

import java.util.Optional;

public class HangingFlagEntity extends HangingEntity {
    private static final EntityDataAccessor<String> FLAG_TYPE = SynchedEntityData.defineId(HangingFlagEntity.class, EntityDataSerializers.STRING);

    private HangingFlagEntity(Level level, BlockPos pos) {
        super(WeaversParadiseEntities.FLAG_ENTITY.get(), level, pos);
    }

    public HangingFlagEntity(Level level, BlockPos pos, Direction direction, String variant) {
        this(level, pos);
        this.setVariant(variant);
        this.setDirection(direction);
    }

    public HangingFlagEntity(EntityType<? extends HangingFlagEntity> entityEntityType, Level level) {
        super(entityEntityType, level);
    }

    public static Optional<HangingFlagEntity> create(Level level, BlockPos pos, Direction direction, String variant) {
        HangingFlagEntity hangingFlagEntity = new HangingFlagEntity(level, pos);

        hangingFlagEntity.setDirection(direction);

        hangingFlagEntity.setVariant(variant);
        hangingFlagEntity.setDirection(direction);

        return Optional.of(hangingFlagEntity);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(FLAG_TYPE, "");
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (FLAG_TYPE.equals(key)) {
            this.recalculateBoundingBox();
        }
    }

    public void setVariant(String variant) {
        this.entityData.set(FLAG_TYPE, variant);
    }

    public String getVariant() {
        return this.entityData.get(FLAG_TYPE);
    }

    @Override
    protected @NotNull AABB calculateBoundingBox(BlockPos blockPos, Direction direction) {
        double wallOffset = 0.46875D;

        int widthBlocks = 2;
        int heightBlocks = 1;
        double depth = 0.0625D;

        Vec3 center = Vec3.atCenterOf(blockPos).relative(direction, -wallOffset);

        double xOffset = offsetForSize(widthBlocks);
        double yOffset = offsetForSize(heightBlocks);

        Direction ccw = direction.getCounterClockWise();
        center = center.relative(ccw, xOffset).relative(Direction.UP, yOffset);

        Direction.Axis axis = direction.getAxis();
        double xSize = (axis == Direction.Axis.X) ? depth : (double) widthBlocks;
        double zSize = (axis == Direction.Axis.Z) ? depth : (double) widthBlocks;
        double ySize = (double) heightBlocks;

        return AABB.ofSize(center, xSize, ySize, zSize);
    }

    @Override
    public void playPlacementSound() {

    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putByte("facing", (byte)this.direction.get2DDataValue());
        compound.putString("variant", this.getVariant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.direction = Direction.from2DDataValue(compound.getByte("facing"));
        this.setDirection(this.direction);
        if (compound.contains("variant", CompoundTag.TAG_STRING)) {
            this.setVariant(compound.getString("variant"));
        }
    }

    @Override
    public void dropItem(@Nullable Entity entity) {
        if (this.level().getGameRules().getBoolean(GameRules.RULE_DOENTITYDROPS)) {
            //this.playSound(SoundEvents.PAINTING_BREAK, 1.0F, 1.0F);

            if (entity instanceof Player player && player.hasInfiniteMaterials()) {
                return;
            }

            String variant = getVariant();
            switch (variant) {
                case "agender" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_AGENDER.get());
                case "aroace" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_AROACE.get());
                case "aromantic" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_AROMANTIC.get());
                case "asexual" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_ASEXUAL.get());
                case "bisexual" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_BISEXUAL.get());
                case "demiboy" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_DEMIBOY.get());
                case "demigender" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_DEMIGENDER.get());
                case "demigirl" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_DEMIGIRL.get());
                case "gay" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_GAY.get());
                case "genderfluid" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_GENDERFLUID.get());
                case "genderqueer" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_GENDERQUEER.get());
                case "intersex" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_INTERSEX.get());
                case "lesbian" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_LESBIAN.get());
                case "nonbinary" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_NONBINARY.get());
                case "pansexual" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_PANSEXUAL.get());
                case "pride" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_PRIDE.get());
                case "trans" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_TRANS.get());
                case "transfeminine" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_TRANSFEMININE.get());
                case "transmasculine" -> this.spawnAtLocation(WeaversParadiseItems.FLAG_TRANSMASCULINE.get());
                default -> this.spawnAtLocation(WeaversParadiseItems.FLAG.get());
            }
        }
    }

    @Override
    public void moveTo(double x, double y, double z, float yaw, float pitch) {
        this.setPos(x, y, z);
    }

    @Override
    public void lerpTo(double x, double y, double z, float yRot, float xRot, int steps) {
        this.setPos(x, y, z);
    }

    @Override
    public @NotNull Vec3 trackingPosition() {
        return Vec3.atLowerCornerOf(this.pos);
    }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity entity) {
        return new ClientboundAddEntityPacket(this, this.direction.get3DDataValue(), this.getPos());
    }

    @Override
    public void recreateFromPacket(ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        this.setDirection(Direction.from3DDataValue(packet.getData()));
    }

    @Override
    public ItemStack getPickResult() {
        String variant = getVariant();
        return switch (variant) {
            case "agender" -> WeaversParadiseItems.FLAG_AGENDER.get().getDefaultInstance();
            case "aroace" -> WeaversParadiseItems.FLAG_AROACE.get().getDefaultInstance();
            case "aromantic" -> WeaversParadiseItems.FLAG_AROMANTIC.get().getDefaultInstance();
            case "asexual" -> WeaversParadiseItems.FLAG_ASEXUAL.get().getDefaultInstance();
            case "bisexual" -> WeaversParadiseItems.FLAG_BISEXUAL.get().getDefaultInstance();
            case "demiboy" -> WeaversParadiseItems.FLAG_DEMIBOY.get().getDefaultInstance();
            case "demigender" -> WeaversParadiseItems.FLAG_DEMIGENDER.get().getDefaultInstance();
            case "demigirl" -> WeaversParadiseItems.FLAG_DEMIGIRL.get().getDefaultInstance();
            case "gay" -> WeaversParadiseItems.FLAG_GAY.get().getDefaultInstance();
            case "genderfluid" -> WeaversParadiseItems.FLAG_GENDERFLUID.get().getDefaultInstance();
            case "genderqueer" -> WeaversParadiseItems.FLAG_GENDERQUEER.get().getDefaultInstance();
            case "intersex" -> WeaversParadiseItems.FLAG_INTERSEX.get().getDefaultInstance();
            case "lesbian" -> WeaversParadiseItems.FLAG_LESBIAN.get().getDefaultInstance();
            case "nonbinary" -> WeaversParadiseItems.FLAG_NONBINARY.get().getDefaultInstance();
            case "pansexual" -> WeaversParadiseItems.FLAG_PANSEXUAL.get().getDefaultInstance();
            case "pride" -> WeaversParadiseItems.FLAG_PRIDE.get().getDefaultInstance();
            case "trans" -> WeaversParadiseItems.FLAG_TRANS.get().getDefaultInstance();
            case "transfeminine" -> WeaversParadiseItems.FLAG_TRANSFEMININE.get().getDefaultInstance();
            case "transmasculine" -> WeaversParadiseItems.FLAG_TRANSMASCULINE.get().getDefaultInstance();
            default -> WeaversParadiseItems.FLAG.get().getDefaultInstance();
        };
    }

    private double offsetForSize(int size) {
        return (size % 2 == 0) ? 0.5D : 0.0D;
    }
}