package com.violet.fabulousstructures.datagen;

import com.violet.fabulousstructures.block.FabulousBlocks;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;

public class FabulousModelProvider extends ModelProvider {
    public FabulousModelProvider(PackOutput output) {
        super(output, FabulousStructures.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        blockModels.createTrivialCube(FabulousBlocks.VOIDSTONE.get());
    }
}
