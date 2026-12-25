package mod.emt.thaumictweaker.mixins.blocks;

import mod.emt.thaumictweaker.api.IJarWobble;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.common.blocks.BlockTCTile;
import thaumcraft.common.blocks.essentia.BlockJar;

@Mixin(value = BlockJar.class, remap = false)
public abstract class BlockJarMixin extends BlockTCTile {
    protected BlockJarMixin(Material material, Class tile, String name) {
        super(material, tile, name);
    }

    @Inject(method = "onBlockActivated", at = @At("HEAD"), remap = true)
    private void thaumicTweaker$onActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ, CallbackInfoReturnable<Boolean> cir) {
        if (world.isRemote) {
            TileEntity tile = world.getTileEntity(pos);

            if (tile instanceof IJarWobble) {
                ((IJarWobble) tile).thaumicTweaker$wobble(side);
            }
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean addHitEffects(@NotNull IBlockState state, World world, RayTraceResult target, @NotNull ParticleManager manager) {
        TileEntity tile = world.getTileEntity(target.getBlockPos());

        if (tile instanceof IJarWobble) {
            ((IJarWobble) tile).thaumicTweaker$shake();
            return true;
        }

        return super.addHitEffects(state, world, target, manager);
    }

    @SuppressWarnings("deprecation")
    @Override
    public @NotNull EnumBlockRenderType getRenderType(IBlockState state) {
        if (state.getBlock() == BlocksTC.jarBrain) {
            return EnumBlockRenderType.INVISIBLE;
        }

        return super.getRenderType(state);
    }
}