package com.example.chaosorb.entity;

import com.example.chaosorb.ChaosOrbMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ChaosOrbMod.MODID);

    public static final RegistryObject<EntityType<ChaosOrbEntity>> CHAOS_ORB = ENTITY_TYPES.register("chaos_orb",
            () -> EntityType.Builder.<ChaosOrbEntity>of(ChaosOrbEntity::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(new ResourceLocation(ChaosOrbMod.MODID, "chaos_orb").toString()));
}
