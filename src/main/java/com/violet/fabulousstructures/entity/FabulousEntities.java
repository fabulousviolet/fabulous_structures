package com.violet.fabulousstructures.entity;

import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.entity.custom.ActivatedWindCharge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class FabulousEntities {
    //create a deferred register for entities
    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(FabulousStructures.MODID);
    //register entities here vvv
    public static final Supplier<EntityType<ActivatedWindCharge>> ACTIVATED_WIND_CHARGE = ENTITIES.register("activated_wind_charge"
            ,() -> EntityType.Builder.<ActivatedWindCharge>of(
                            ActivatedWindCharge::new,
                            MobCategory.MISC
                    )
                    .noLootTable()
                    .sized(0.3125F, 0.3125F)
                    .eyeHeight(0.0F)
                    .clientTrackingRange(4)
                    .updateInterval(4)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE,
                            Identifier.fromNamespaceAndPath(FabulousStructures.MODID,"activated_wind_charge")))

    );

    public static void register(IEventBus eventBus){
        ENTITIES.register(eventBus);
    }
}
