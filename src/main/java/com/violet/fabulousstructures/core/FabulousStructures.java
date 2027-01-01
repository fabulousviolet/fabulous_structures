package com.violet.fabulousstructures.core;

import com.violet.fabulous_adventures.CreativeModeTabs.FabulousCreativeModeTabs;
import com.violet.fabulous_adventures.core.FabulousAdventures;
import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.block_entity.FabulousBlockEntities;
import com.violet.fabulousstructures.entity.FabulousEntities;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(FabulousStructures.MODID)
public class FabulousStructures {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "fabulousstructures";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();


    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public FabulousStructures(IEventBus modEventBus, ModContainer modContainer) {


        FabulousBlocks.register(modEventBus);
        FabulousItems.register(modEventBus);
        FabulousBlockEntities.register(modEventBus);
        FabulousEntities.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey().equals(ResourceKey.create(
                Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(
                        FabulousAdventures.MODID,
                        "fabulous_adventures_tab"
                )
        ))){
            event.accept(FabulousBlocks.VOIDSTONE);
            event.accept(FabulousBlocks.VOIDSTONE_SLAB);
            event.accept(FabulousBlocks.VOIDSTONE_STAIRS);
            event.accept(FabulousBlocks.VOIDSTONE_WALL);
            event.accept(FabulousBlocks.POLISHED_VOIDSTONE);
            event.accept(FabulousBlocks.POLISHED_VOIDSTONE_SLAB);
            event.accept(FabulousBlocks.POLISHED_VOIDSTONE_STAIRS);
            event.accept(FabulousBlocks.POLISHED_VOIDSTONE_WALL);
            event.accept(FabulousBlocks.VOIDSTONE_BRICKS);
            event.accept(FabulousBlocks.VOIDSTONE_BRICK_SLAB);
            event.accept(FabulousBlocks.VOIDSTONE_BRICK_STAIRS);
            event.accept(FabulousBlocks.VOIDSTONE_BRICK_WALL);
            event.accept(FabulousBlocks.CHISELED_VOIDSTONE);
            event.accept(FabulousBlocks.RESONATING_VOIDSTONE);
            event.accept(FabulousItems.LATICITE_CHUNK);
            event.accept(FabulousItems.LATICITE_DUST);
            event.accept(FabulousItems.LATICITE_INGOT);
            event.accept(FabulousItems.ACTIVATED_WIND_CHARGE);
            event.accept(FabulousItems.REINFORCED_ELYTRA);
            event.accept(FabulousBlocks.LATICITE_BLOCK);
        }
    }
    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts

    }
}
