package com.cwct.creativewireless.network;

import com.cwct.creativewireless.CreativeWirelessTerminalMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

/**
 * Sent when the player presses the "open creative wireless terminal" key.
 */
public record OpenTerminalPayload() implements CustomPacketPayload {
    public static final Type<OpenTerminalPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(CreativeWirelessTerminalMod.MOD_ID, "open_terminal"));

    public static final StreamCodec<RegistryFriendlyByteBuf, OpenTerminalPayload> STREAM_CODEC =
            StreamCodec.unit(new OpenTerminalPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
