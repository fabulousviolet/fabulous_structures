package com.violet.fabulousstructures.datagen;

import com.violet.fabulous_adventures.core.FabulousAdventures;
import com.violet.fabulousstructures.core.FabulousEquipmentAssets;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.Registry;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Optional;
import java.util.function.BiConsumer;

public class FabulousEquipmentAssetProvider extends EquipmentAssetProvider {
    public FabulousEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        bootstrap(output);
    }

    private static void bootstrap(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> consumer) {
//        consumer.accept(
//                FabulousEquipmentAssets.REINFORCED_ELYTRA,
//                EquipmentClientInfo.builder()
//                        .addLayers(
//                                EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Identifier.fromNamespaceAndPath(FabulousStructures.MODID,"reinforced_elytra"),Optional.empty(),false)
//                        )
//                        .build()
//        );
        consumer.accept(
                FabulousEquipmentAssets.REINFORCED_ELYTRA,
                EquipmentClientInfo.builder()
                        .addLayers(
                                EquipmentClientInfo.LayerType.WINGS,
                                new EquipmentClientInfo.Layer[]{new EquipmentClientInfo.Layer(Identifier.fromNamespaceAndPath(FabulousStructures.MODID,"reinforced_elytra"), Optional.empty(), false)})
                        .build());

    }
}
