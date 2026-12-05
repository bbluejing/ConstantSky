package com.bbluejing.constant_sky.mixin;

import com.bbluejing.constant_sky.ConstantSky;
import net.minecraft.client.renderer.LevelRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Replaces LevelRenderer's fog/clear color with the configured constant color.
 *
 * The method name changed between Minecraft releases (renderLevel in 26.1.2,
 * render in later releases), and the argument list changed again in 26.3.
 * Targeting the Vector4f argument by type avoids hard-coding the full method
 * descriptor. Each injector is optional by itself, while the group requires
 * one supported target to be found. Unsupported future layouts therefore
 * fail during mixin application instead of silently losing the effect.
 */
@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    @Group(name = "constantSky$clearColor", min = 1)
    @ModifyVariable(
            method = "renderLevel",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0,
            require = 0
    )
    private Vector4f constantSky$constantClearColor26_1(Vector4f fogColor) {
        return constantSky$setClearColor(fogColor);
    }

    @Group(name = "constantSky$clearColor", min = 1)
    @ModifyVariable(
            method = "render",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0,
            require = 0
    )
    private Vector4f constantSky$constantClearColor26_2Plus(Vector4f fogColor) {
        return constantSky$setClearColor(fogColor);
    }

    private static Vector4f constantSky$setClearColor(Vector4f fogColor) {
        // Keep the framebuffer background exactly the same at all times.
        return fogColor.set(
                ConstantSky.SKY_RED / 255.0f,
                ConstantSky.SKY_GREEN / 255.0f,
                ConstantSky.SKY_BLUE / 255.0f,
                1.0f
        );
    }
}
