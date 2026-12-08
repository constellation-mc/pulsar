package dev.zenfyr.pulsar.impl.mixins.client.particles;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import dev.zenfyr.pulsar.api.client.fakelevel.BrightLightTexture;
import dev.zenfyr.pulsar.impl.client.particles.GuiParticleRenderer;
import net.minecraft.client.renderer.feature.QuadParticleFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(QuadParticleFeatureRenderer.class)
public class ParticleFeatureRendererMixin {

  @ModifyExpressionValue(
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/renderer/feature/FeatureFrameContext;lightmap()Lcom/mojang/renderpearl/api/textures/GpuTextureView;"),
      method = "executeGroup")
  private GpuTextureView pulsar$setLightTextureForParticles(GpuTextureView original) {
    return GuiParticleRenderer.RENDERING.get()
        ? BrightLightTexture.getInstance().getTextureView()
        : original;
  }
}
