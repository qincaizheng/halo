package com.qdd.halo.client.layer;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.qdd.halo.Config;
import com.qdd.halo.halo;

public class HaloLayer<T extends Entity, M extends EntityModel<T>> extends RenderLayer<T,M> {
    private static final ResourceLocation RUNE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(halo.MODID, "textures/layer/halo.png");

    // Create the render layer. The renderer parameter is required for passing to super.
    // Other parameters can be added as needed. For example, we need the EntityModelSet for model baking.
    public HaloLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, Entity entity, float v, float v1, float partialTicks, float v3, float v4, float v5) {
        if (entity.getData(halo.haloopen)) {
            poseStack.pushPose();
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(
                    GlStateManager.SourceFactor.SRC_ALPHA,
                    GlStateManager.DestFactor.ONE,          // 加法混合增强亮度
                    GlStateManager.SourceFactor.ONE,
                    GlStateManager.DestFactor.ZERO
            );
            poseStack.translate(0, 1.3, 0);
            poseStack.mulPose(Axis.XP.rotationDegrees(-90));
            poseStack.mulPose(Axis.ZP.rotationDegrees(-(partialTicks+entity.tickCount)* Config.Speed.get()));
            poseStack.scale(2*Config.scale.get(), 2*Config.scale.get(), 2*Config.scale.get());
            VertexConsumer vertexBuilder = buffer.getBuffer(RenderType.entityTranslucentEmissive(RUNE_TEXTURE));
            vertex(vertexBuilder, poseStack.last(), -0.5f, -0.5f, 0.0F, 0.0F, packedLight);
            vertex(vertexBuilder, poseStack.last(),  0.5f, -0.5f, 1, 0.0F, packedLight);
            vertex(vertexBuilder, poseStack.last(), 0.5f,  0.5f, 1, 1, packedLight);
            vertex(vertexBuilder, poseStack.last(), -0.5f,  0.5f, 0.0F, 1F, packedLight);
            RenderSystem.defaultBlendFunc();
            poseStack.popPose();
        }
    }
    private static void vertex(VertexConsumer vertexConsumer, PoseStack.Pose pose, float x, float y, float z, float u, int v) {
        vertexConsumer.addVertex(pose, x, y, 0.0F).setColor(255, 255, 100, 200).setUv(z, u).setOverlay(OverlayTexture.NO_OVERLAY).setLight(LightTexture.FULL_BRIGHT).setNormal(pose, 0.0F, 0.0F, 0.0F);
    }
}