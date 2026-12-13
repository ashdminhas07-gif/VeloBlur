package com.veloblur.mixin;

import com.veloblur.client.VeloBlurClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleEngine.class)
abstract class ParticleEngineMixin {
    /*
     * This hook is deliberately fail-soft (defaultRequire=0 in the mixin config).
     * Verify the target descriptor against the 26.2 client jar during the first
     * Gradle compile/run pass. Class-name filtering avoids linking against
     * unstable concrete particle subclasses.
     */
    @Inject(method = "add(Lnet/minecraft/client/particle/Particle;)V",
        at = @At("HEAD"), cancellable = true, require = 0)
    private void veloblur$filterCommonVisualNoise(Particle particle, CallbackInfo ci) {
        if (particle != null && VeloBlurClient.shouldFilterParticle(particle.getClass().getSimpleName())) {
            ci.cancel();
        }
    }
}
