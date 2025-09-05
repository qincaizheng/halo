package com.qdd.halo.command;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import com.mojang.brigadier.CommandDispatcher;
import com.qdd.halo.NetWork.ModNetWork;
import com.qdd.halo.NetWork.haloPack;
import com.qdd.halo.cap.HaloCapProvider;
import net.minecraftforge.network.PacketDistributor;

public class HaloCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("halo")
                        .requires(source -> source.hasPermission(0)) // 需要OP权限
                        .executes(ctx -> {
                            if (ctx.getSource().getEntity() instanceof ServerPlayer player) {
                                player.getCapability(HaloCapProvider.PLAYER_DATA).ifPresent(data -> {
                                    data.sethaloopen(!data.haloopen());
                                    ModNetWork.INSTANCE.send(PacketDistributor.PLAYER.with(
                                            () -> player
                                    ),new haloPack());
                                });
                            }
                            return 1;
                        }));
    }
}
