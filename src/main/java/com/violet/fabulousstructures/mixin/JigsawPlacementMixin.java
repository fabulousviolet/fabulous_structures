package com.violet.fabulousstructures.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.violet.fabulousstructures.core.FabulousStructures;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(JigsawPlacement.class)
public class JigsawPlacementMixin {    
    @ModifyArg(
            method = "addPieces",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/structure/PoolElementStructurePiece;<init>(Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplateManager;Lnet/minecraft/world/level/levelgen/structure/pools/StructurePoolElement;Lnet/minecraft/core/BlockPos;ILnet/minecraft/world/level/block/Rotation;Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/levelgen/structure/templatesystem/LiquidSettings;)V"
            ),
            index = 3
    )
    private static int fabulousstructures$modifyCenterGroundLevelDelta(
            int original,
            @Local(argsOnly = true) Holder<StructureTemplatePool> startPool
    ) {
        ResourceLocation poolId = startPool.unwrapKey()
                .map(key -> key.location())
                .orElse(null);

        if (ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "oasis_start").equals(poolId)) {
            return original + 3;
        }
        if (ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "mining_rift_start").equals(poolId)) {
                    return original + 38;
                }
        if (ResourceLocation.fromNamespaceAndPath(FabulousStructures.MODID, "mining_rift_ends").equals(poolId)) {
                    return original + 38;
                }

        return original;
    }
}
