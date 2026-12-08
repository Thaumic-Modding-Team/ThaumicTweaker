package mod.emt.thaumictweaker.mixins.focus;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import mod.emt.thaumictweaker.config.ConfigEnhancementsTT;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.api.casters.FocusEffect;
import thaumcraft.api.casters.ICaster;
import thaumcraft.api.casters.Trajectory;
import thaumcraft.common.items.casters.ItemCaster;
import thaumcraft.common.items.casters.foci.FocusEffectExchange;
import thaumcraft.common.lib.SoundsTC;
import thaumcraft.common.lib.events.ServerEvents;

//Revamps cast sound and adds an impact sound.
@Mixin(value = FocusEffectExchange.class, remap = false)
public abstract class FocusEffectExchangeMixin extends FocusEffect {

    @Override
    public void onCast(final Entity caster) {
        try {
            if(ConfigEnhancementsTT.enableFocusEffects)
                caster.world.playSound(null, caster.getPosition().up(), SoundsTC.hhoff, SoundCategory.PLAYERS, 0.8F, 0.45F + (float) (caster.world.rand.nextGaussian() * 0.05F));
        } catch (Exception ignored) {
        }
    }

    @ModifyReturnValue(method = "execute", at = @At(value = "RETURN", ordinal = 0))
    private boolean fixHardcodedCasterCheck(boolean original, @Local(argsOnly = true) RayTraceResult target) {
        if(!original && target.typeOfHit == RayTraceResult.Type.BLOCK) {
            EntityLivingBase entity = this.getPackage().getCaster();
            ItemStack casterStack = ItemStack.EMPTY;
            for (EnumHand hand : EnumHand.values()) {
                ItemStack handStack = entity.getHeldItem(hand);
                if (!handStack.isEmpty() && handStack.getItem() instanceof ICaster && !(handStack.getItem() instanceof ItemCaster)) {
                    casterStack = handStack;
                    break;
                }
            }

            if (!casterStack.isEmpty()) {
                ItemStack pickBlock = ((ICaster) casterStack.getItem()).getPickedBlock(casterStack);
                boolean silk = this.getSettingValue("silk") > 0;
                int fortune = this.getSettingValue("fortune");
                if (entity instanceof EntityPlayer && pickBlock != null && !pickBlock.isEmpty()) {
                    ServerEvents.addSwapper(this.getPackage().world, target.getBlockPos(), this.getPackage().world.getBlockState(target.getBlockPos()), ((ItemCaster) casterStack.getItem()).getPickedBlock(casterStack), true, 0, (EntityPlayer) this.getPackage().getCaster(), true, false, 8038177, true, silk, fortune, ServerEvents.DEFAULT_PREDICATE, 0.25F + (silk ? 0.25F : 0.0F) + (float) fortune * 0.1F);
                }
            }
            return true;
        }
        return false;
    }

    @Inject(method = "execute", at = @At(value = "RETURN"), remap = false)
    public void exchangeFocusImpactSound(RayTraceResult target, Trajectory trajectory, float finalPower, int num, CallbackInfoReturnable<Boolean> cir) {
        try {
            if(ConfigEnhancementsTT.enableFocusEffects)
                this.getPackage().world.playSound(null, target.hitVec.x, target.hitVec.y, target.hitVec.z, SoundsTC.hhon, SoundCategory.PLAYERS, 0.8F, 0.85F + (float) (this.getPackage().getCaster().world.rand.nextGaussian() * 0.05F));
        } catch (Exception ignored) {
        }
    }

}
