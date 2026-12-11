package com.cwct.creativewireless.client;

import com.cwct.creativewireless.CreativeWirelessTerminalMod;
import com.cwct.creativewireless.network.OpenTerminalPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = CreativeWirelessTerminalMod.MOD_ID, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (KeyBindings.OPEN_TERMINAL.consumeClick()) {
            PacketDistributor.sendToServer(new OpenTerminalPayload());
        }
    }
}
