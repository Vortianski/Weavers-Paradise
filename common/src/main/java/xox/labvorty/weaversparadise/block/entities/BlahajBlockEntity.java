package xox.labvorty.weaversparadise.block.entities;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.DataComponentType;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseComponents;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.weaversparadise.cinit.WeaversParadiseBlockEntities;

public class BlahajBlockEntity extends BlockEntity {
    private ItemStack itemStack = ItemStack.EMPTY;

    public BlahajBlockEntity(BlockPos pos, BlockState state) {
        super(WeaversParadiseBlockEntities.BLAHAJ_BE.get(), pos, state);
    }

    public void setItemStack(ItemStack stack) {
        this.itemStack = stack.copy();
        this.itemStack.setCount(1);
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public ItemStack getItemStack() {
        return itemStack.isEmpty() ? WeaversParadiseItems.BLAHAJ.get().getDefaultInstance() : itemStack;
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.saveAdditional(tag, registries);
        if (!itemStack.isEmpty()) {
            ItemStack.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), itemStack)
                    .resultOrPartial(err -> {})
                    .ifPresent(encoded -> tag.put("item", encoded));
        }
    }

    @Override
    protected void loadAdditional(@NotNull CompoundTag tag, HolderLookup.@NotNull Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("item")) {
            ItemStack.CODEC.parse(registries.createSerializationContext(NbtOps.INSTANCE), tag.get("item"))
                    .resultOrPartial(err -> {})
                    .ifPresent(loaded -> this.itemStack = loaded);
        }
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder builder) {
        super.collectImplicitComponents(builder);
        ItemStack stack = getItemStack();
        copyComponent(builder, stack, WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        copyComponent(builder, stack, WeaversParadiseComponents.QUALITY.get());
        copyComponent(builder, stack, DataComponents.CUSTOM_NAME);
        copyComponent(builder, stack, DataComponents.ENCHANTMENTS);
    }

    private static <T> void copyComponent(DataComponentMap.Builder builder, ItemStack stack, DataComponentType<T> type) {
        T value = stack.get(type);
        if (value != null) builder.set(type, value);
    }

    @Override
    protected void applyImplicitComponents(DataComponentInput input) {
        super.applyImplicitComponents(input);
        ItemStack stack = getItemStack().copy();

        var clothing = input.get(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get());
        if (clothing != null) stack.set(WeaversParadiseComponents.DOUBLE_SIDED_CLOTHING_DATA.get(), clothing);

        var quality = input.get(WeaversParadiseComponents.QUALITY.get());
        if (quality != null) stack.set(WeaversParadiseComponents.QUALITY.get(), quality);

        var name = input.get(DataComponents.CUSTOM_NAME);
        if (name != null) stack.set(DataComponents.CUSTOM_NAME, name);

        var enchantments = input.get(DataComponents.ENCHANTMENTS);
        if (enchantments != null) stack.set(DataComponents.ENCHANTMENTS, enchantments);

        setItemStack(stack);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public @NotNull CompoundTag getUpdateTag(HolderLookup.@NotNull Provider registries) {
        return saveWithoutMetadata(registries);
    }
}