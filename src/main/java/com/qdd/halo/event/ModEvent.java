package com.qdd.halo.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import com.qdd.halo.NetWork.ModNetWork;
import com.qdd.halo.NetWork.haloPack;
import com.qdd.halo.cap.HaloCapProvider;
import com.qdd.halo.command.HaloCommand;
import com.qdd.halo.halo;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor;

@Mod.EventBusSubscriber
public class ModEvent {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        HaloCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public void registerCaps(RegisterCapabilitiesEvent event) {
        event.register(HaloCapProvider.class);
    }
    @SubscribeEvent
    public static void entityAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof Player) {
            event.addCapability(ResourceLocation.fromNamespaceAndPath(halo.MODID,"halo"),new HaloCapProvider());
        }
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        if (event.isWasDeath()) {
            // 玩家死亡时保留数据
            event.getOriginal().getCapability(HaloCapProvider.PLAYER_DATA).ifPresent(oldData -> {
                event.getEntity().getCapability(HaloCapProvider.PLAYER_DATA).ifPresent(newData -> {
                    newData.deserializeNBT(oldData.serializeNBT());
                });
            });
        }
    }
}
