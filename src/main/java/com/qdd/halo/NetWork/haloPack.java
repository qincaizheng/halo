package com.qdd.halo.NetWork;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import com.qdd.halo.cap.HaloCapProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class haloPack {
    public haloPack(FriendlyByteBuf buf) {

    }

    public haloPack(){

    }

    public haloPack(String message) {

    }

    public void toBytes(FriendlyByteBuf buf) {

    }
    @OnlyIn(Dist.CLIENT)
    public void handler(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            if (Minecraft.getInstance().player != null) {
                Minecraft.getInstance().player.getCapability(HaloCapProvider.PLAYER_DATA).ifPresent(data -> {
                    data.sethaloopen(!data.haloopen());
                });
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
