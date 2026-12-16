package mod.emt.thaumictweaker.mixins.thaumicaugmentation;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchWarden;

@Mixin(value = EntityTAEldritchWarden.class, remap = false)
public abstract class EntityTAEldritchWardenMixin extends EntityEldritchWarden {
    public EntityTAEldritchWardenMixin(World worldIn) {
        super(worldIn);
    }

    @Inject(method = "generateName()V", at = @At("HEAD"), cancellable = true)
    private void preventInvalidChampionName(CallbackInfo ci) {
        int champion = (int) this.getEntityAttribute(ThaumcraftApiHelper.CHAMPION_MOD).getAttributeValue();

        if (champion < 0) {
            ci.cancel();
        }
    }
}