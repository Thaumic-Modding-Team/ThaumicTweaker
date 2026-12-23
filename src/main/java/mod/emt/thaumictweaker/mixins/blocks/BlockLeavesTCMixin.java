package mod.emt.thaumictweaker.mixins.blocks;

import mod.emt.thaumictweaker.client.fx.FXSilverwoodSparkle;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.common.blocks.world.plants.BlockLeavesTC;

import java.util.Random;

@Mixin(value = BlockLeavesTC.class, remap = false)
public abstract class BlockLeavesTCMixin extends BlockLeaves {
    @Unique
    private int[] thaumicTweaker$surroundings;

    @Inject(method = "updateTick", at = @At("HEAD"), cancellable = true, remap = true)
    private void thaumicTweaker$updateTick(World worldIn, BlockPos pos, IBlockState state, Random rand, CallbackInfo ci) {
        if (state.getBlock() != BlocksTC.leafGreatwood) return;
        ci.cancel();
        if (worldIn.isRemote || !state.getValue(CHECK_DECAY) || !state.getValue(DECAYABLE)) return;
        final int radius = 8;
        if (!worldIn.isAreaLoaded(pos, 1) || !worldIn.isAreaLoaded(pos, radius + 2)) return;

        final int size = radius * 2 + 1;
        final int sizeSq = size * size;

        if (thaumicTweaker$surroundings == null) {
            thaumicTweaker$surroundings = new int[size * size * size];
        }

        final int x = pos.getX();
        final int y = pos.getY();
        final int z = pos.getZ();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        for (int dx = -radius; dx <= radius; dx++) {
            for (int dy = -radius; dy <= radius; dy++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    IBlockState s = worldIn.getBlockState(mutable.setPos(x + dx, y + dy, z + dz));
                    Block b = s.getBlock();
                    int idx = (dx + radius) * sizeSq + (dy + radius) * size + (dz + radius);

                    if (b.canSustainLeaves(s, worldIn, mutable)) thaumicTweaker$surroundings[idx] = 0;
                    else if (b.isLeaves(s, worldIn, mutable)) thaumicTweaker$surroundings[idx] = -2;
                    else thaumicTweaker$surroundings[idx] = -1;
                }
            }
        }

        for (int dist = 1; dist <= radius; dist++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        int idx = (dx + radius) * sizeSq + (dy + radius) * size + (dz + radius);

                        if (thaumicTweaker$surroundings[idx] != dist - 1) continue;
                        if (dx > -radius && thaumicTweaker$surroundings[idx - sizeSq] == -2)
                            thaumicTweaker$surroundings[idx - sizeSq] = dist;
                        if (dx < radius && thaumicTweaker$surroundings[idx + sizeSq] == -2)
                            thaumicTweaker$surroundings[idx + sizeSq] = dist;
                        if (dy > -radius && thaumicTweaker$surroundings[idx - size] == -2)
                            thaumicTweaker$surroundings[idx - size] = dist;
                        if (dy < radius && thaumicTweaker$surroundings[idx + size] == -2)
                            thaumicTweaker$surroundings[idx + size] = dist;
                        if (dz > -radius && thaumicTweaker$surroundings[idx - 1] == -2)
                            thaumicTweaker$surroundings[idx - 1] = dist;
                        if (dz < radius && thaumicTweaker$surroundings[idx + 1] == -2)
                            thaumicTweaker$surroundings[idx + 1] = dist;
                    }
                }
            }
        }

        int centerIdx = radius * sizeSq + radius * size + radius;
        int distance = thaumicTweaker$surroundings[centerIdx];

        if (distance >= 0) {
            worldIn.setBlockState(pos, state.withProperty(CHECK_DECAY, false), 4);
        } else {
            dropBlockAsItem(worldIn, pos, worldIn.getBlockState(pos), 0);
            worldIn.setBlockToAir(pos);
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(@NotNull IBlockState state, @NotNull World world, @NotNull BlockPos pos, @NotNull Random rand) {
        super.randomDisplayTick(state, world, pos, rand);

        if (state.getBlock() == BlocksTC.leafSilverwood && rand.nextInt(10) == 0) {
            double x = pos.getX() + 0.5F + rand.nextFloat() - rand.nextFloat();
            double y = pos.getY() + 0.5F + rand.nextFloat() - rand.nextFloat();
            double z = pos.getZ() + 0.5F + rand.nextFloat() - rand.nextFloat();
            FXSilverwoodSparkle fx = new FXSilverwoodSparkle(world, x, y, z);
            ParticleEngine.addEffect(world, fx);
        }
    }
}