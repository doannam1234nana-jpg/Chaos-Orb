package com.example.chaosorb.chaos;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

/**
 * One random effect the Chaos Orb can trigger on impact.
 */
@FunctionalInterface
public interface ChaosEffect {
    void apply(ServerLevel level, Vec3 pos, @Nullable Entity thrower, RandomSource random);
}
