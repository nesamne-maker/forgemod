package com.example.forgemod;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class MoldBlockEntity extends BlockEntity {
    public static final int DURATION = 60;
    private int progress = -1;
    private String inputId = "";

    public MoldBlockEntity(BlockPos pos, BlockState state) { super(ModBlockEntities.MOLD, pos, state); }

    public boolean isBusy() { return progress >= 0; }
    public int getProgress() { return progress; }

    private Item getInput() {
        Identifier id = Identifier.tryParse(inputId);
        return id == null ? Items.AIR : Registries.ITEM.get(id);
    }

    public ItemStack getDisplayStack() {
        Item in = getInput();
        MoldRecipes.Recipe r = MoldRecipes.get(in);
        if (r != null && progress >= DURATION * 2 / 3) return new ItemStack(r.output());
        return new ItemStack(in);
    }

    public void start(Item input) {
        this.inputId = Registries.ITEM.getId(input).toString();
        this.progress = 0;
        sync();
    }

    private void sync() {
        markDirty();
        if (world != null) world.updateListeners(pos, getCachedState(), getCachedState(), Block.NOTIFY_ALL);
    }

    public static void tick(World world, BlockPos pos, BlockState state, MoldBlockEntity be) {
        if (be.progress < 0) return;
        if (world.isClient) {
            if (be.progress < DURATION) {
                be.progress++;
                if (be.progress % 3 == 0) {
                    world.addParticle(ParticleTypes.CRIT,
                        pos.getX() + world.random.nextDouble(), pos.getY() + 0.6, pos.getZ() + world.random.nextDouble(), 0, 0.1, 0);
                }
            }
            return;
        }
        be.progress++;
        if (be.progress >= DURATION) {
            MoldRecipes.Recipe r = MoldRecipes.get(be.getInput());
            if (r != null) {
                ItemScatterer.spawn(world, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, new ItemStack(r.output()));
            }
            world.playSound(null, pos, SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 1f, 1f);
            be.progress = -1;
            be.inputId = "";
            be.sync();
        }
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.writeNbt(nbt, lookup);
        nbt.putInt("progress", progress);
        nbt.putString("input", inputId);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.readNbt(nbt, lookup);
        progress = nbt.getInt("progress");
        inputId = nbt.getString("input");
    }

    @Override
    public Packet<ClientPlayPacketListener> toUpdatePacket() { return BlockEntityUpdateS2CPacket.create(this); }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup lookup) { return createNbt(lookup); }
}
