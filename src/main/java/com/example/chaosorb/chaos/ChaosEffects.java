package com.example.chaosorb.chaos;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * The full table of random effects the Chaos Orb can trigger. Add your own
 * here to expand the mod - just build a new ChaosEffect and add it to
 * BASE_EFFECTS (or leave it out of BASE_EFFECTS and only reference it from
 * CHAIN if you want something that never happens on its own).
 */
public final class ChaosEffects {

    private ChaosEffects() {
    }

    // ---- Positive & negative "surprise" potion effects ----
    private static final MobEffect[] GOOD_EFFECTS = {
            MobEffects.MOVEMENT_SPEED, MobEffects.JUMP, MobEffects.DAMAGE_BOOST,
            MobEffects.REGENERATION, MobEffects.ABSORPTION, MobEffects.LUCK,
            MobEffects.FIRE_RESISTANCE, MobEffects.INVISIBILITY
    };

    private static final MobEffect[] QUIRKY_EFFECTS = {
            MobEffects.LEVITATION, MobEffects.CONFUSION, MobEffects.WEAKNESS,
            MobEffects.MOVEMENT_SLOWDOWN, MobEffects.BLINDNESS
    };

    private static final Item[] BONUS_LOOT = {
            Items.EMERALD, Items.GOLD_NUGGET, Items.APPLE, Items.ENDER_PEARL,
            Items.ARROW, Items.EXPERIENCE_BOTTLE
    };

    private static final EntityType<?>[] FRIENDLY_MOBS = {
            EntityType.CHICKEN, EntityType.RABBIT
    };

    private static final Block[] CHAOS_FLOWERS = {
            Blocks.POPPY, Blocks.DANDELION, Blocks.BLUE_ORCHID, Blocks.ALLIUM, Blocks.CORNFLOWER
    };

    private static final int[] FIREWORK_COLORS = {
            0xFF0000, 0x00FF00, 0x0000FF, 0xFFFF00, 0xFF00FF, 0x00FFFF, 0xFFA500
    };

    public static final ChaosEffect LIGHTNING = (level, pos, thrower, random) -> {
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.moveTo(pos.x, pos.y, pos.z);
            level.addFreshEntity(bolt);
        }
        sendMessage(thrower, "message.chaosorb.effect.lightning");
    };

    public static final ChaosEffect FIREWORK = (level, pos, thrower, random) -> {
        ItemStack fireworkStack = new ItemStack(Items.FIREWORK_ROCKET);

        CompoundTag explosion = new CompoundTag();
        explosion.putBoolean("Flicker", random.nextBoolean());
        explosion.putBoolean("Trail", random.nextBoolean());
        explosion.putInt("Type", random.nextInt(5));
        explosion.putIntArray("Colors", new int[]{FIREWORK_COLORS[random.nextInt(FIREWORK_COLORS.length)]});

        ListTag explosions = new ListTag();
        explosions.add(explosion);

        CompoundTag fireworksTag = new CompoundTag();
        fireworksTag.put("Explosions", explosions);
        fireworksTag.putByte("Flight", (byte) 1);

        fireworkStack.getOrCreateTag().put("Fireworks", fireworksTag);

        FireworkRocketEntity rocket = new FireworkRocketEntity(level, pos.x, pos.y + 0.2, pos.z, fireworkStack);
        level.addFreshEntity(rocket);
        sendMessage(thrower, "message.chaosorb.effect.firework");
    };

    public static final ChaosEffect BUFF = (level, pos, thrower, random) -> {
        if (thrower instanceof LivingEntity living) {
            MobEffect chosen = GOOD_EFFECTS[random.nextInt(GOOD_EFFECTS.length)];
            living.addEffect(new MobEffectInstance(chosen, 400, 1));
        }
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.x, pos.y, pos.z, 20, 0.4, 0.4, 0.4, 0.0);
        sendMessage(thrower, "message.chaosorb.effect.buff");
    };

    public static final ChaosEffect QUIRK = (level, pos, thrower, random) -> {
        if (thrower instanceof LivingEntity living) {
            MobEffect chosen = QUIRKY_EFFECTS[random.nextInt(QUIRKY_EFFECTS.length)];
            int duration = chosen == MobEffects.LEVITATION ? 60 : 100;
            living.addEffect(new MobEffectInstance(chosen, duration, 0));
        }
        level.sendParticles(ParticleTypes.WITCH, pos.x, pos.y, pos.z, 20, 0.4, 0.4, 0.4, 0.05);
        sendMessage(thrower, "message.chaosorb.effect.quirk");
    };

    public static final ChaosEffect LOOT = (level, pos, thrower, random) -> {
        int count = 1 + random.nextInt(3);
        for (int i = 0; i < count; i++) {
            Item chosen = BONUS_LOOT[random.nextInt(BONUS_LOOT.length)];
            ItemEntity itemEntity = new ItemEntity(level, pos.x, pos.y + 0.5, pos.z, new ItemStack(chosen));
            itemEntity.setDeltaMovement(
                    (random.nextDouble() - 0.5) * 0.2,
                    0.2 + random.nextDouble() * 0.2,
                    (random.nextDouble() - 0.5) * 0.2
            );
            level.addFreshEntity(itemEntity);
        }
        sendMessage(thrower, "message.chaosorb.effect.loot");
    };

    public static final ChaosEffect MOBS = (level, pos, thrower, random) -> {
        int count = 2 + random.nextInt(2);
        for (int i = 0; i < count; i++) {
            EntityType<?> type = FRIENDLY_MOBS[random.nextInt(FRIENDLY_MOBS.length)];
            Entity entity = type.create(level);
            if (entity != null) {
                double x = pos.x + (random.nextDouble() - 0.5) * 3;
                double z = pos.z + (random.nextDouble() - 0.5) * 3;
                entity.moveTo(x, pos.y, z, random.nextFloat() * 360.0F, 0.0F);
                level.addFreshEntity(entity);
            }
        }
        sendMessage(thrower, "message.chaosorb.effect.mobs");
    };

    public static final ChaosEffect FLOWERS = (level, pos, thrower, random) -> {
        BlockPos center = BlockPos.containing(pos);
        for (BlockPos p : BlockPos.betweenClosed(center.offset(-2, -1, -2), center.offset(2, 1, 2))) {
            if (random.nextFloat() < 0.45F
                    && level.getBlockState(p).is(Blocks.GRASS_BLOCK)
                    && level.getBlockState(p.above()).isAir()) {
                Block flower = CHAOS_FLOWERS[random.nextInt(CHAOS_FLOWERS.length)];
                level.setBlockAndUpdate(p.above(), flower.defaultBlockState());
            }
        }
        sendMessage(thrower, "message.chaosorb.effect.flowers");
    };

    public static final ChaosEffect TELEPORT = (level, pos, thrower, random) -> {
        if (thrower instanceof LivingEntity livingThrower) {
            double dx = (random.nextDouble() - 0.5) * 10;
            double dz = (random.nextDouble() - 0.5) * 10;
            level.sendParticles(ParticleTypes.PORTAL, thrower.getX(), thrower.getY() + 1, thrower.getZ(), 30, 0.3, 0.5, 0.3, 0.05);
            livingThrower.randomTeleport(thrower.getX() + dx, thrower.getY() + random.nextInt(3), thrower.getZ() + dz, true);
            level.playSound(null, thrower.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        sendMessage(thrower, "message.chaosorb.effect.teleport");
    };

    public static final ChaosEffect RAIN = (level, pos, thrower, random) -> {
        level.setWeatherParameters(0, 200 + random.nextInt(400), true, false);
        sendMessage(thrower, "message.chaosorb.effect.rain");
    };

    public static final ChaosEffect GLOW = (level, pos, thrower, random) -> {
        AABB box = new AABB(pos, pos).inflate(6);
        List<LivingEntity> nearby = level.getEntitiesOfClass(LivingEntity.class, box);
        for (LivingEntity entity : nearby) {
            entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 0));
        }
        sendMessage(thrower, "message.chaosorb.effect.glow");
    };

    /** Effects that CHAIN is allowed to pick from - keeps CHAIN itself out of the pool. */
    private static final List<ChaosEffect> BASE_EFFECTS = List.of(
            LIGHTNING, FIREWORK, BUFF, QUIRK, LOOT, MOBS, FLOWERS, TELEPORT, RAIN, GLOW
    );

    public static final ChaosEffect CHAIN = (level, pos, thrower, random) -> {
        level.sendParticles(ParticleTypes.EXPLOSION, pos.x, pos.y, pos.z, 3, 0.2, 0.2, 0.2, 0.0);
        for (int i = 0; i < 2; i++) {
            ChaosEffect effect = BASE_EFFECTS.get(random.nextInt(BASE_EFFECTS.size()));
            Vec3 offset = pos.add((random.nextDouble() - 0.5) * 3, 0, (random.nextDouble() - 0.5) * 3);
            effect.apply(level, offset, thrower, random);
        }
        sendMessage(thrower, "message.chaosorb.effect.chain");
    };

    private static final List<ChaosEffect> ALL_EFFECTS;

    static {
        List<ChaosEffect> list = new ArrayList<>(BASE_EFFECTS);
        list.add(CHAIN);
        ALL_EFFECTS = List.copyOf(list);
    }

    /**
     * Picks one effect from the full table (including CHAIN) and runs it.
     */
    public static void runRandom(ServerLevel level, Vec3 pos, @Nullable Entity thrower, RandomSource random) {
        ChaosEffect effect = ALL_EFFECTS.get(random.nextInt(ALL_EFFECTS.size()));
        effect.apply(level, pos, thrower, random);
    }

    private static void sendMessage(@Nullable Entity thrower, String translationKey) {
        if (thrower instanceof Player player) {
            player.displayClientMessage(Component.translatable(translationKey), true);
        }
    }
}
