package com.example.chaosorb.entity;

import com.example.chaosorb.chaos.ChaosEffects;
import com.example.chaosorb.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;

/**
 * The flying Chaos Orb. Behaves like a snowball/ender pearl in flight,
 * but when it hits something it rolls the dice on a random chaos effect.
 */
public class ChaosOrbEntity extends ThrowableItemProjectile {

    public ChaosOrbEntity(EntityType<? extends ChaosOrbEntity> type, Level level) {
        super(type, level);
    }

    public ChaosOrbEntity(Level level, LivingEntity shooter) {
        super(ModEntities.CHAOS_ORB.get(), shooter, level);
    }

    public ChaosOrbEntity(Level level, double x, double y, double z) {
        super(ModEntities.CHAOS_ORB.get(), x, y, z, level);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.CHAOS_ORB.get();
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);

        if (!this.level().isClientSide && this.level() instanceof ServerLevel serverLevel) {
            ChaosEffects.runRandom(serverLevel, this.position(), this.getOwner(), this.level().getRandom());
            this.discard();
        }
    }
}
