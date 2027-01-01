package com.violet.fabulousstructures.block;

import com.violet.fabulousstructures.block.custom.ResonatingVoidstoneBlock;
import com.violet.fabulousstructures.core.FabulousStructures;
import com.violet.fabulousstructures.item.FabulousItems;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class FabulousBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FabulousStructures.MODID);

    public static final DeferredBlock<Block> VOIDSTONE = registerBlock("voidstone", properties -> new Block(properties.strength(2.5F, 7.0F).sound(SoundType.STONE)), true);
    public static final DeferredBlock<StairBlock> VOIDSTONE_STAIRS = registerStair("voidstone_stairs", VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<SlabBlock> VOIDSTONE_SLAB = registerSlab("voidstone_slab", VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<WallBlock> VOIDSTONE_WALL = registerWall("voidstone_wall", VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<Block> POLISHED_VOIDSTONE = registerBlock("polished_voidstone", properties -> new Block(properties.strength(2.5F, 7.0F).sound(SoundType.STONE)), true);
    public static final DeferredBlock<StairBlock> POLISHED_VOIDSTONE_STAIRS = registerStair("polished_voidstone_stairs", POLISHED_VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<SlabBlock> POLISHED_VOIDSTONE_SLAB = registerSlab("polished_voidstone_slab", POLISHED_VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<WallBlock> POLISHED_VOIDSTONE_WALL = registerWall("polished_voidstone_wall", POLISHED_VOIDSTONE, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<Block> VOIDSTONE_BRICKS = registerBlock("voidstone_bricks", properties -> new Block(properties.strength(2.5F, 7.0F).sound(SoundType.STONE)), true);
    public static final DeferredBlock<StairBlock> VOIDSTONE_BRICK_STAIRS = registerStair("voidstone_brick_stairs", VOIDSTONE_BRICKS, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<SlabBlock> VOIDSTONE_BRICK_SLAB = registerSlab("voidstone_brick_slab", VOIDSTONE_BRICKS, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<WallBlock> VOIDSTONE_BRICK_WALL = registerWall("voidstone_brick_wall", VOIDSTONE_BRICKS, properties -> properties.strength(2.5F, 7.0F).sound(SoundType.STONE));
    public static final DeferredBlock<Block> CHISELED_VOIDSTONE = registerBlock("chiseled_voidstone", properties -> new Block(properties.strength(2.5F, 7.0F).sound(SoundType.STONE)), true);
    public static final DeferredBlock<Block> RESONATING_VOIDSTONE = registerBlock("resonating_voidstone", properties -> new ResonatingVoidstoneBlock(VOIDSTONE.get(), SoundEvents.BRUSH_GENERIC,SoundEvents.STONE_HIT,properties.strength(2.5F, 7.0F).sound(SoundType.STONE)), true);
    public static final DeferredBlock<Block> LATICITE_BLOCK = registerBlock("laticite_block", properties -> new Block(properties.strength(2.0F, 6.0F).sound(SoundType.METAL)), true);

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

    public static DeferredBlock<StairBlock> registerStair(String name, DeferredBlock<Block> base, UnaryOperator<BlockBehaviour.Properties> propertyModifier) {
        DeferredBlock<StairBlock> toReturn = BLOCKS.registerBlock(name, properties -> new StairBlock(
                        base.get().defaultBlockState(),
                        properties),
                properties -> propertyModifier.apply(BlockBehaviour.Properties.ofFullCopy(base.get())
                )
        );

        registerBlockItem(name, toReturn);

        return toReturn;
    }

    public static DeferredBlock<SlabBlock> registerSlab(String name, DeferredBlock<Block> base, UnaryOperator<BlockBehaviour.Properties> propertyModifier) {
        DeferredBlock<SlabBlock> toReturn = BLOCKS.registerBlock(name, SlabBlock::new, properties -> propertyModifier.apply(BlockBehaviour.Properties.ofFullCopy(base.get())
                )
        );

        registerBlockItem(name, toReturn);

        return toReturn;
    }

    public static DeferredBlock<WallBlock> registerWall(String name, DeferredBlock<Block> base, UnaryOperator<BlockBehaviour.Properties> propertyModifier) {
        DeferredBlock<WallBlock> toReturn = BLOCKS.registerBlock(name, WallBlock::new, properties -> propertyModifier.apply(BlockBehaviour.Properties.ofFullCopy(base.get())
                )
        );

        registerBlockItem(name, toReturn);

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