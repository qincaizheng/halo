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
import net.minecraft.world.entity.player.Player;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.qdd.halo.Config;
import com.qdd.halo.cap.HaloCapProvider;
import com.qdd.halo.halo;

public class HaloLayer<T extends Entity, M extends EntityModel<T>> extends RenderLayer <T, M> {
    private static final ResourceLocation RUNE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(halo.MODID, "textures/layer/halo.png");

    public HaloLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T p_117352_, float p_117353_, float p_117354_, float partialTicks, float p_117356_, float p_117357_, float p_117358_) {
        if(p_117352_ instanceof Player player){
            player.getCapability(HaloCapProvider.PLAYER_DATA).ifPresent(data -> {
                if (data.haloopen()){
                    poseStack.pushPose();
                    RenderSystem.enableBlend();
                    RenderSystem.blendFuncSeparate(
                            GlStateManager.SourceFactor.SRC_ALPHA,
                            GlStateManager.DestFactor.ONE,          // 加法混合增强亮度
                            GlStateManager.SourceFactor.ONE,
                            GlStateManager.DestFactor.ZERO
                    );
                    poseStack.translate(0, 1.4, 0);
                    poseStack.mulPose(Axis.XP.rotationDegrees(-90));
                    poseStack.mulPose(Axis.ZP.rotationDegrees(-(partialTicks+player.tickCount)*Config.speed.get()));
                    poseStack.scale(2* Config.scale.get(), 2* Config.scale.get(), 2* Config.scale.get());
                    VertexConsumer vertexBuilder = buffer.getBuffer(RenderType.entityTranslucentEmissive(RUNE_TEXTURE));
                    vertex(vertexBuilder, poseStack.last(), -0.5f, -0.5f, 0.0F, 0.0F, packedLight);
                    vertex(vertexBuilder, poseStack.last(),  0.5f, -0.5f, 1, 0.0F, packedLight);
                    vertex(vertexBuilder, poseStack.last(), 0.5f,  0.5f, 1, 1, packedLight);
                    vertex(vertexBuilder, poseStack.last(), -0.5f,  0.5f, 0.0F, 1F, packedLight);
                    RenderSystem.defaultBlendFunc();
                    poseStack.popPose();
                }
            });
        }
    }
    private static void vertex(VertexConsumer vertexConsumer, PoseStack.Pose pose, float x, float y, float z, float u, int v) {
        vertexConsumer.vertex(pose.pose(),x, y, 0.0F).color(1, 0.85f, 0, 0.6f).uv(z, u).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(LightTexture.FULL_BRIGHT).normal(0,0,0).endVertex();
    }
}
