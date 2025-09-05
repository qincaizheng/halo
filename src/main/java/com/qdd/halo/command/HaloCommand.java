package com.qdd.halo.command;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import com.mojang.brigadier.CommandDispatcher;
import com.qdd.halo.halo;

public class HaloCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("halo")
                        .requires(source -> source.hasPermission(0))
                            .executes(ctx -> {
                                if (ctx.getSource().getEntity() instanceof ServerPlayer  player) {
                                    player.setData(halo.haloopen, !player.getData(halo.haloopen));
                                }
                                return 1;
                            }));
    }
}
