package mod.emt.thaumictweaker.mixins.client;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.lib.events.RenderEventHandler;

@Mixin(value = RenderEventHandler.class, remap = false)
public abstract class RenderEventHandlerMixin {
    @Inject(method = "fogDensityEvent", at = @At("HEAD"), cancellable = true)
    private static void thaumicTweaker$fixFogDensity(EntityViewRenderEvent.RenderFogEvent event, CallbackInfo ci) {
        ci.cancel();
        if (RenderEventHandler.fogFiddled && RenderEventHandler.fogTarget > 0.0F) {
            GlStateManager.setFog(GlStateManager.FogMode.EXP);
            GlStateManager.setFogDensity(RenderEventHandler.fogTarget);
        }
    }
}