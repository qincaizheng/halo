package com.qdd.halo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import com.qdd.halo.client.layer.HaloLayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = halo.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = halo.MODID, value = Dist.CLIENT)
public class haloClient {
    public haloClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
    }
    @SubscribeEvent // on the mod event bus only on the physical client
    public static void addPlayerLayers(EntityRenderersEvent.AddLayers event) {
        // Iterate over all possible player models.
        for (PlayerSkin.Model skin : event.getSkins()) {
            // Get the associated PlayerRenderer.
            if (event.getSkin(skin) instanceof PlayerRenderer playerRenderer) {
                // Add the layer to the renderer. This assumes that the render layer
                // has proper generics to support players and player renderers.
                playerRenderer.addLayer(new HaloLayer<>(playerRenderer));
            }
        }
    }
}
