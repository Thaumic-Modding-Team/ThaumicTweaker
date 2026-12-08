package mod.emt.thaumictweaker.mixins.blocks;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import thaumcraft.common.blocks.devices.BlockHungryChest;
import thaumcraft.common.tiles.devices.TileHungryChest;

// Restores Hungry Chest nom animation from Thaumcraft 4 (1.7.10)
@Mixin(value = BlockHungryChest.class, remap = false)
public abstract class BlockHungryChestMixin extends BlockContainer {
    protected BlockHungryChestMixin(Material material) {
        super(material);
    }

    @Inject(method = "onEntityCollision", at = @At("HEAD"), remap = true)
    public void onEntityCollisionClientMixin(World world, BlockPos pos, IBlockState state, Entity entity, CallbackInfo ci) {
        if (!world.isRemote || !(entity instanceof EntityItem) || entity.isDead) {
            return;
        }

        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TileHungryChest) {
            tile.receiveClientEvent(2, 2);
        }
    }

    @Inject(
            method = "onEntityCollision",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/Entity;playSound(Lnet/minecraft/util/SoundEvent;FF)V",
                    shift = At.Shift.AFTER
            ),
            require = 1,
            remap = true
    )
    public void onEntityCollisionServerMixin(World world, BlockPos pos, IBlockState state, Entity entity, CallbackInfo ci) {
        if (!world.isRemote) {
            world.addBlockEvent(pos, this, 2, 2);
        }
    }
}