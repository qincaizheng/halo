package com.qdd.halo;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = halo.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();



    public static final ForgeConfigSpec.IntValue speed = BUILDER
            .comment("RotationSpeed")
            .defineInRange("speed", 2, 0, 10);

    public static final ForgeConfigSpec.IntValue scale = BUILDER
            .comment("Scale")
            .defineInRange("scale", 5, 1, 10);

    static final ForgeConfigSpec SPEC = BUILDER.build();



    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {

    }
}
