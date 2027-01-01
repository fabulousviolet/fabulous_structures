package com.violet.fabulousstructures.item;

import com.violet.fabulousstructures.core.FabulousEquipmentAssets;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.custom.ActivatedWindChargeItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.minecraft.world.item.Items.PHANTOM_MEMBRANE;

public class FabulousItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FabulousStructures.MODID);

    public static final DeferredItem<Item> LATICITE_CHUNK = ITEMS.registerSimpleItem("laticite_chunk");
    public static final DeferredItem<Item> LATICITE_DUST = ITEMS.registerSimpleItem("laticite_dust");
    public static final DeferredItem<Item> LATICITE_INGOT = ITEMS.registerSimpleItem("laticite_ingot");
    public static final DeferredItem<Item> ACTIVATED_WIND_CHARGE = ITEMS.registerItem("activated_wind_charge", ActivatedWindChargeItem::new);
    public static final DeferredItem<Item> REINFORCED_ELYTRA = ITEMS.registerSimpleItem("reinforced_elytra",properties -> properties
            .durability(1064)
            .rarity(Rarity.EPIC)
            .component(DataComponents.GLIDER, Unit.INSTANCE)
            .component(
                    DataComponents.EQUIPPABLE,
                    Equippable.builder(EquipmentSlot.CHEST)
                            .setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA)
                            .setAsset(FabulousEquipmentAssets.REINFORCED_ELYTRA)
                            .setDamageOnHurt(false)
                            .build()
            )
            .repairable(LATICITE_INGOT.get()));
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
