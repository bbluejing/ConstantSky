package com.bbluejing.constant_sky.mixin;

import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Removes the parts of the vanilla sky that would otherwise draw over the
 * constant-color sky: celestial bodies, sunrise/sunset, the dark disc used
 * below the horizon, and the End's special sky/flash.
 */
@Mixin(SkyRenderer.class)
public abstract class SkyRendererMixin {

    @Inject(method = "renderSunriseAndSunset", at = @At("HEAD"), cancellable = true)
    private void constantSky$disableSunriseSunset(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderSunMoonAndStars", at = @At("HEAD"), cancellable = true)
    private void constantSky$disableCelestials(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderDarkDisc", at = @At("HEAD"), cancellable = true)
    private void constantSky$disableDarkDisc(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderEndSky", at = @At("HEAD"), cancellable = true)
    private void constantSky$disableEndSky(CallbackInfo ci) {
        ci.cancel();
    }

    @Inject(method = "renderEndFlash", at = @At("HEAD"), cancellable = true)
    private void constantSky$disableEndFlash(CallbackInfo ci) {
        ci.cancel();
    }
}
