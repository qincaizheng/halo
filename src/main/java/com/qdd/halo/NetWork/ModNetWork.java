package com.qdd.halo.NetWork;

import net.minecraft.resources.ResourceLocation;
import com.qdd.halo.halo;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModNetWork {
    public static SimpleChannel INSTANCE;
    public static final String VERSION = "1.0";
    private static int ID = 0;

    public static int nextID() {
        return ID++;
    }

    public static void registerMessage() {
        INSTANCE = NetworkRegistry.newSimpleChannel(
                ResourceLocation.fromNamespaceAndPath(halo.MODID, "networking"),
                () -> VERSION,
                (version) -> version.equals(VERSION),
                (version) -> version.equals(VERSION)
        );
        INSTANCE.messageBuilder(haloPack.class, nextID())
                .encoder(haloPack::toBytes)
                .decoder(haloPack::new)
                .consumerMainThread(haloPack::handler)
                .add();
    }
}
