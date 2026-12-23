package mod.emt.thaumictweaker.mixins.tiles;

import mod.emt.thaumictweaker.api.IJarWobble;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.common.tiles.devices.TileJarBrain;
import thaumcraft.common.tiles.essentia.TileJar;

@Mixin(value = TileJarBrain.class, remap = false)
public abstract class TileJarBrainMixin extends TileJar implements IJarWobble {
    @Unique
    private float thaumicTweaker$wobbleX;

    @Unique
    private float thaumicTweaker$wobbleZ;

    @Unique
    private int thaumicTweaker$shake;

    @Unique
    private int thaumicTweaker$miningTicks;

    @Inject(method = "update", at = @At("HEAD"), remap = true)
    private void thaumicTweaker$updateWobble(CallbackInfo ci) {
        if (!hasWorld() || !world.isRemote) {
            return;
        }

        if (thaumicTweaker$miningTicks > 0) {
            --thaumicTweaker$miningTicks;
            thaumicTweaker$wobbleX = rand.nextInt(11) - 5;
            thaumicTweaker$wobbleZ = rand.nextInt(11) - 5;
            return;
        }

        if (thaumicTweaker$shake == 0 && rand.nextInt(2000) == 0) {
            thaumicTweaker$shake = 5 + rand.nextInt(50);
        }

        if (thaumicTweaker$shake > 0) {
            --thaumicTweaker$shake;

            if (thaumicTweaker$isStationary()) {
                world.playSound(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundsTC.jar, SoundCategory.BLOCKS, 0.1F, 1.0F, false);

                switch (rand.nextInt(4)) {
                    case 0:
                        thaumicTweaker$wobbleZ = 2 + rand.nextInt(5);
                        break;
                    case 1:
                        thaumicTweaker$wobbleZ = -2 - rand.nextInt(5);
                        break;
                    case 2:
                        thaumicTweaker$wobbleX = 2 + rand.nextInt(5);
                        break;
                    case 3:
                        thaumicTweaker$wobbleX = -2 - rand.nextInt(5);
                        break;
                }
            }
        }

        thaumicTweaker$wobbleX -= Math.signum(thaumicTweaker$wobbleX);
        thaumicTweaker$wobbleZ -= Math.signum(thaumicTweaker$wobbleZ);
    }

    @Override
    public float thaumicTweaker$getWobbleX() {
        return thaumicTweaker$wobbleX;
    }

    @Override
    public float thaumicTweaker$getWobbleZ() {
        return thaumicTweaker$wobbleZ;
    }

    @Override
    public void thaumicTweaker$wobble(EnumFacing side) {
        if (side.getAxis() == EnumFacing.Axis.Y) {
            side = EnumFacing.HORIZONTALS[rand.nextInt(4)];
        }

        switch (side) {
            case NORTH:
                thaumicTweaker$wobbleZ = 5.0F;
                break;
            case SOUTH:
                thaumicTweaker$wobbleZ = -5.0F;
                break;
            case WEST:
                thaumicTweaker$wobbleX = 5.0F;
                break;
            case EAST:
                thaumicTweaker$wobbleX = -5.0F;
                break;
        }
    }

    @Override
    public void thaumicTweaker$shake() {
        thaumicTweaker$miningTicks = 2;
    }
}