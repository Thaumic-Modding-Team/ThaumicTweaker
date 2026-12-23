package mod.emt.thaumictweaker.api;

import net.minecraft.util.EnumFacing;

public interface IJarWobble {
    float thaumicTweaker$getWobbleX();

    float thaumicTweaker$getWobbleZ();

    void thaumicTweaker$wobble(EnumFacing side);

    void thaumicTweaker$shake();

    default boolean thaumicTweaker$isStationary() {
        return thaumicTweaker$getWobbleX() == 0.0F && thaumicTweaker$getWobbleZ() == 0.0F;
    }
}