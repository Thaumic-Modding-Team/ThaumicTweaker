package mod.emt.thaumictweaker.mixins.client;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.fx.ParticleEngine;

@Mixin(value = ParticleEngine.class, remap = false)
public abstract class ParticleEngineMixin {
    @Inject(method = "updateParticles", at = @At("HEAD"), cancellable = true)
    private static void thaumicTweaker$pauseParticles(TickEvent.ClientTickEvent event, CallbackInfo ci) {
        if (Minecraft.getMinecraft().isGamePaused()) {
            ci.cancel();
        }
    }
}