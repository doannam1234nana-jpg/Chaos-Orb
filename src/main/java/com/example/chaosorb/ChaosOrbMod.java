package com.example.chaosorb;

import com.example.chaosorb.entity.ModEntities;
import com.example.chaosorb.item.ModItems;
import com.example.chaosorb.registry.ModCreativeModeTabs;
import com.mojang.logging.LogUtils;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Chaos Orb - a special "not basic" Minecraft mod.
 * <p>
 * Instead of just another weapon/armor/block, this mod adds a single
 * magical throwable item: the Chaos Orb. Throwing it triggers one of
 * many random effects - see {@link com.example.chaosorb.chaos.ChaosEffects}.
 */
@Mod(ChaosOrbMod.MODID)
public class ChaosOrbMod {

    public static final String MODID = "chaosorb";
    private static final Logger LOGGER = LogUtils.getLogger();

    public ChaosOrbMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register our deferred registers to the mod event bus
        ModItems.ITEMS.register(modEventBus);
        ModEntities.ENTITY_TYPES.register(modEventBus);
        ModCreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Chaos Orb mod loaded - reality is no longer stable.");
    }

    /**
     * Client-only setup, only ever loaded on the physical client.
     */
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
            // The orb renders as its held item while flying, exactly like a snowball or ender pearl.
            event.registerEntityRenderer(ModEntities.CHAOS_ORB.get(), ThrownItemRenderer::new);
        }
    }
}
