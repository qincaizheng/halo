package com.qdd.halo;

import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import com.mojang.logging.LogUtils;
import com.qdd.halo.NetWork.ModNetWork;
import com.qdd.halo.client.layer.HaloLayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(halo.MODID)
public class halo
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "halo";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();


    public halo(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Some common setup code
        event.enqueueWork(ModNetWork::registerMessage);

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {

        }
        @SubscribeEvent // on the mod event bus only on the physical client
        public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
            // Iterate over all possible player models.
            for (String skin : event.getSkins()) {
                // Get the associated PlayerRenderer.
                if (event.getSkin(skin) instanceof PlayerRenderer playerRenderer) {
                    // Add the layer to the renderer. This assumes that the render layer
                    // has proper generics to support players and player renderers.
                    playerRenderer.addLayer(new HaloLayer<>(playerRenderer));
                }
            }
        }
    }
}
