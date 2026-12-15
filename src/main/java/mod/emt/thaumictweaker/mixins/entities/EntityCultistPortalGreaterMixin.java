package mod.emt.thaumictweaker.mixins.entities;

import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.BossInfoServer;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;

@Mixin(value = EntityCultistPortalGreater.class, remap = false)
public abstract class EntityCultistPortalGreaterMixin extends EntityMob {
    @Shadow
    @Final
    protected BossInfoServer bossInfo;

    public EntityCultistPortalGreaterMixin(World worldIn) {
        super(worldIn);
    }

    @ModifyConstant(method = "onUpdate", constant = @Constant(intValue = 12), remap = true)
    private int modifyRegenerationStage(int original) {
        return 13;
    }

    @Inject(method = "onUpdate", at = @At("TAIL"), remap = true)
    private void updateBossBar(CallbackInfo ci) {
        if (!this.world.isRemote) {
            this.bossInfo.setPercent(this.getHealth() / this.getMaxHealth());
        }
    }
}