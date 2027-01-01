package com.violet.fabulousstructures.core;

import com.violet.fabulous_adventures.core.FabulousAdventures;
import com.violet.fabulousstructures.entity.FabulousEntities;
import com.violet.fabulousstructures.entity_renderer.ActivatedWindChargeRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FabulousStructures.MODID,value = Dist.CLIENT)
public class FabulousEntityRendererRegistry{
    //register the entity renderers
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(FabulousEntities.ACTIVATED_WIND_CHARGE.get(), ActivatedWindChargeRenderer::new);
    }
}
