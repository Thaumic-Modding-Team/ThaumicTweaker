package mod.emt.thaumictweaker.mixins.blocks;

import mod.emt.thaumictweaker.config.ConfigTweaksTT;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;
import thaumcraft.api.research.theorycraft.TheorycraftManager;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import thaumcraft.common.blocks.crafting.BlockResearchTable;

import java.util.Random;

@Mixin(value = BlockResearchTable.class, remap = false)
public abstract class BlockResearchTableMixin {
    @SideOnly(Side.CLIENT)
    @Inject(method = "randomDisplayTick", at = @At("TAIL"), remap = true)
    private void thaumicTweaker$researchAidParticles(IBlockState state, World world, BlockPos pos, Random rand, CallbackInfo ci) {
        if (!ConfigTweaksTT.research_table.aidResearchParticles) {
            return;
        }

        for (int i = 0; i < 24; ++i) {
            BlockPos aidPos = pos.add(rand.nextInt(9) - 4, rand.nextInt(3) - 1, rand.nextInt(9) - 4);

            if (aidPos.equals(pos) || !world.isBlockLoaded(aidPos) || world.isAirBlock(aidPos)) {
                continue;
            }

            if (thaumicTweaker$isResearchAid(world, aidPos)) {
                double x = aidPos.getX() + 0.25 + rand.nextFloat() * 0.5;
                double y = aidPos.getY() + world.getBlockState(aidPos).getBoundingBox(world, aidPos).maxY + 0.1;
                double z = aidPos.getZ() + 0.25 + rand.nextFloat() * 0.5;
                int age = 25 + rand.nextInt(10);
                FXGeneric fb = new FXGeneric(world, x, y, z, (pos.getX() + 0.5 - x) / age, (pos.getY() + 0.85 - y) / age, (pos.getZ() + 0.5 - z) / age);
                fb.setMaxAge(age);
                fb.setRBGColorF(0.8F + rand.nextFloat() * 0.2F, 0.8F + rand.nextFloat() * 0.2F, 0.8F + rand.nextFloat() * 0.2F);
                fb.setAlphaF(0.25F, 0.9F, 0.9F, 0.9F, 0.0F);
                fb.setParticles(384 + rand.nextInt(16), 1, 1);
                fb.setScale(1.4F + rand.nextFloat() * 0.4F, 0.6F);
                fb.setGravity(0.0F);
                fb.setSlowDown(1.0);
                fb.setNoClip(false);
                fb.setLayer(0);
                ParticleEngine.addEffect(world, fb);
            }
        }
    }

    @SuppressWarnings("deprecation")
    @Unique
    private boolean thaumicTweaker$isResearchAid(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        ItemStack stack = null;

        for (ITheorycraftAid aid : TheorycraftManager.aids.values()) {
            Object object = aid.getAidObject();

            if (object instanceof Block && state.getBlock() == object) {
                return true;
            }

            if (object instanceof ItemStack) {
                if (stack == null) {
                    stack = state.getBlock().getItem(world, pos, state);
                }

                if (stack != null && !stack.isEmpty() && stack.isItemEqualIgnoreDurability((ItemStack) object)) {
                    return true;
                }
            }
        }

        return false;
    }
}