package com.violet.fabulousstructures.entity_renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.violet.fabulous_adventures.core.FabulousAdventures;
import com.violet.fabulous_adventures.entity.custom.RopeArrow;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.entity.custom.ActivatedWindCharge;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.projectile.WindChargeModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.WindChargeRenderer;
import net.minecraft.client.renderer.entity.state.ArrowRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;


public class ActivatedWindChargeRenderer extends WindChargeRenderer {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "textures/entity/activated_wind_charge.png");
    private final WindChargeModel model;
    public ActivatedWindChargeRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new WindChargeModel(context.bakeLayer(ModelLayers.WIND_CHARGE));
    }

    @Override
    public void submit(EntityRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera
    ) {
        collector.submitModel(
                this.model,
                state,
                poseStack,
                RenderTypes.breezeWind(
                        TEXTURE,
                        this.xOffset(state.ageInTicks) % 1.0F,
                        0.0F
                ),
                state.lightCoords,
                OverlayTexture.NO_OVERLAY,
                state.outlineColor
        );
    }
}

