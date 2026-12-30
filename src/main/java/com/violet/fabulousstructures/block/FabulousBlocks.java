package com.violet.fabulousstructures.block;

import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;

public class FabulousBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FabulousStructures.MODID);

    public static final DeferredBlock<Block> VOIDSTONE = registerBlock("voidstone",properties -> new Block(properties.strength(2.5F,7.0F).sound(SoundType.STONE)),true);

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, boolean register_item) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        if (register_item) registerBlockItem(name, toReturn);
        return toReturn;

    }

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, boolean register_item, Component... components) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        if (register_item) registerBlockItem(name, toReturn, components);
        return toReturn;

    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        FabulousItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Component... components) {
        FabulousItems.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()) {
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                for (var component : components) {
                    builder.accept(component);
                }
                super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
            }
        });
    }

    public static void register(IEventBus event_bus) {
        BLOCKS.register(event_bus);
    }
}