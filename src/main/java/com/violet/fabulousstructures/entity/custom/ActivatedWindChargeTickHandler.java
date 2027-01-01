package com.violet.fabulousstructures.entity.custom;

import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static com.violet.fabulousstructures.entity.custom.ActivatedWindCharge.AFFECTED_ENTITIES;

@EventBusSubscriber(modid = FabulousStructures.MODID)
public class ActivatedWindChargeTickHandler {
    @SubscribeEvent
    public static void tick(EntityTickEvent.Post event){
        Entity entity = event.getEntity();

        if (!(entity instanceof LivingEntity living)) {
            return;
        }

        if (!AFFECTED_ENTITIES.contains(entity.getUUID())) {
            return;
        }
        if (entity.onGround()) {
            AFFECTED_ENTITIES.remove(entity.getUUID());
            living.removeEffect(MobEffects.SLOW_FALLING);
            return;
        }

        living.addEffect(new MobEffectInstance(
                MobEffects.SLOW_FALLING,
                5,
                0,
                false,
                false,
                false
        ));
    }
}
