package com.violet.fabulousstructures.item.custom;

import com.violet.fabulousstructures.entity.custom.ActivatedWindCharge;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.WindChargeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class ActivatedWindChargeItem extends WindChargeItem {
    public ActivatedWindChargeItem(Properties properties) {
        super(properties);
    }
    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (level instanceof ServerLevel serverLevel) {
            Projectile.spawnProjectileFromRotation((source, l, itemStack) -> new ActivatedWindCharge(player, level, player.position().x(), player.getEyePosition().y(), player.position().z()), serverLevel, stack, player, 0.0F, 1.5F, 1.0F);
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.WIND_CHARGE_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        player.awardStat(Stats.ITEM_USED.get(this));
        stack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
    @Override
    public Projectile asProjectile(
            Level level,
            Position position,
            ItemStack itemStack,
            Direction direction
    ) {
        RandomSource random = level.getRandom();

        double dirX = random.triangle(direction.getStepX(), 0.11485);
        double dirY = random.triangle(direction.getStepY(), 0.11485);
        double dirZ = random.triangle(direction.getStepZ(), 0.11485);

        Vec3 dir = new Vec3(dirX, dirY, dirZ);

        return new ActivatedWindCharge(
                level,
                position.x(),
                position.y(),
                position.z(),
                dir
        );
    }
}
