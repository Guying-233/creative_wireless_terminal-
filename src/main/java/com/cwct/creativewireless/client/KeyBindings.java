package com.cwct.creativewireless.client;

import com.cwct.creativewireless.CreativeWirelessTerminalMod;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

/**
 * The "open creative wireless terminal" key. Unbound by default, so players bind it themselves in
 * Options - Controls - Key Binds.
 */
@EventBusSubscriber(modid = CreativeWirelessTerminalMod.MOD_ID, value = Dist.CLIENT,
        bus = EventBusSubscriber.Bus.MOD)
public final class KeyBindings {
    public static final String CATEGORY = "key.categories.creative_wireless_terminal";
    public static final String OPEN_TERMINAL_ID = "key.creative_wireless_terminal.open";

    public static final KeyMapping OPEN_TERMINAL = new KeyMapping(
            OPEN_TERMINAL_ID,
            InputConstants.UNKNOWN.getValue(),
            CATEGORY);

    private KeyBindings() {
    }

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(OPEN_TERMINAL);
    }
}
