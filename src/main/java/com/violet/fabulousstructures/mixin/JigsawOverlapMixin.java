package com.violet.fabulousstructures.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement$Placer")
public class JigsawOverlapMixin {

    @ModifyExpressionValue(
            method = "tryPlacingChildren",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/phys/shapes/Shapes;joinIsNotEmpty(Lnet/minecraft/world/phys/shapes/VoxelShape;Lnet/minecraft/world/phys/shapes/VoxelShape;Lnet/minecraft/world/phys/shapes/BooleanOp;)Z"
            )
    )
    private boolean fabulousstructures$allowPoolOverlap(
            boolean original,
            @Local ResourceKey<StructureTemplatePool> poolName
    ) {
        Identifier poolId = poolName.identifier();

        if (Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "oasis_palms").equals(poolId)
            || Identifier.fromNamespaceAndPath(FabulousStructures.MODID, "mining_rift_features").equals(poolId)) {
            return false;
        }

        return original;
    }
}
