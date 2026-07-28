package com.example.chaosorb.item;

import com.example.chaosorb.ChaosOrbMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ChaosOrbMod.MODID);

    public static final RegistryObject<Item> CHAOS_ORB = ITEMS.register("chaos_orb",
            () -> new ChaosOrbItem(new Item.Properties().stacksTo(16)));
}
