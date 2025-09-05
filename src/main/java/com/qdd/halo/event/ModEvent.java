package com.qdd.halo.event;

import com.qdd.halo.command.HaloCommand;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber
public class ModEvent {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        HaloCommand.register(event.getDispatcher());
    }
}
