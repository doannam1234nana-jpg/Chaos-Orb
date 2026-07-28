package com.example.chaosorb.registry;

import com.example.chaosorb.ChaosOrbMod;
import com.example.chaosorb.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChaosOrbMod.MODID);

    public static final RegistryObject<CreativeModeTab> CHAOS_TAB = CREATIVE_MODE_TABS.register("chaos_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .title(Component.translatable("itemGroup.chaosorb.chaos_tab"))
                    .icon(() -> new ItemStack(ModItems.CHAOS_ORB.get()))
                    .displayItems((parameters, output) -> output.accept(ModItems.CHAOS_ORB.get()))
                    .build());
}
