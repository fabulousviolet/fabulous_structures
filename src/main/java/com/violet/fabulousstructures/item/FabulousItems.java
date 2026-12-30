package com.violet.fabulousstructures.item;

import com.violet.fabulousstructures.core.FabulousStructures;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FabulousItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FabulousStructures.MODID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
