package com.violet.fabulousstructures.entity.custom;

import com.violet.fabulousstructures.entity.FabulousEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SimpleExplosionDamageCalculator;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

public class ActivatedWindCharge extends WindCharge {
    private static final ExplosionDamageCalculator EXPLOSION_DAMAGE_CALCULATOR;
    public static final Set<UUID> AFFECTED_ENTITIES = new HashSet<>();

    public ActivatedWindCharge(
            EntityType<? extends AbstractWindCharge> type,
            Level level
    ) {
        super(type, level);
    }

    public ActivatedWindCharge(
            Player player,
            Level level,
            double x,
            double y,
            double z
    ) {
        super(FabulousEntities.ACTIVATED_WIND_CHARGE.get(), level);

        this.setOwner(player);
        this.setPos(x, y, z);
    }

    public ActivatedWindCharge(
            Level level,
            double x,
            double y,
            double z,
            Vec3 direction
    ) {
        super(FabulousEntities.ACTIVATED_WIND_CHARGE.get(), level);
    }

    @Override
    protected void explode(Vec3 position) {
        this.level().explode(
                this,
                null,
                EXPLOSION_DAMAGE_CALCULATOR,
                position.x(), position.y(), position.z(),
                1.2F,
                false
                , Level.ExplosionInteraction.TRIGGER,
                ParticleTypes.GUST_EMITTER_SMALL, ParticleTypes.GUST_EMITTER_LARGE, WeightedList.of(),
                SoundEvents.WIND_CHARGE_BURST);

        if (!this.level().isClientSide()) {
            AABB area = new AABB(position, position).inflate(1.5);

            for (Entity entity : this.level().getEntities(this, area)) {
                if (entity instanceof LivingEntity living) {
                    AFFECTED_ENTITIES.add(living.getUUID());
                }
            }
        }

    }

    static {
        EXPLOSION_DAMAGE_CALCULATOR = new SimpleExplosionDamageCalculator(true, false, Optional.of(1.22F), BuiltInRegistries.BLOCK.get(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
    }
}
