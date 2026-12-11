package com.cwct.creativewireless;

import appeng.api.features.GridLinkables;
import appeng.api.ids.AECreativeTabIds;
import appeng.items.tools.powered.WirelessTerminalItem;
import com.cwct.creativewireless.compat.CuriosIntegration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Adds a creative-only variant of AE2's Wireless Crafting Terminal that never runs out of power.
 */
@Mod(CreativeWirelessTerminalMod.MOD_ID)
public final class CreativeWirelessTerminalMod {
    public static final String MOD_ID = "creative_wireless_terminal";
    public static final Logger LOGGER = LoggerFactory.getLogger("CreativeWirelessTerminal");

    public CreativeWirelessTerminalMod(IEventBus modBus) {
        ModItems.register(modBus);
        modBus.addListener(CreativeWirelessTerminalMod::buildCreativeTabs);
        modBus.addListener(CreativeWirelessTerminalMod::commonSetup);
    }

    private static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        // Slot ourselves into AE2's own creative tab, next to the regular terminals.
        if (AECreativeTabIds.MAIN.equals(event.getTabKey())) {
            event.accept(ModItems.CREATIVE_WIRELESS_CRAFTING_TERMINAL.get());
        }
    }

    private static void commonSetup(FMLCommonSetupEvent event) {
        // AE2 keys linkable items by Item instance and only registers its own two terminals
        // (see appeng.init.internal.InitGridLinkables), so a subclass is NOT linkable to a
        // Wireless Access Point unless it is registered here as well.
        event.enqueueWork(() -> {
            var item = ModItems.CREATIVE_WIRELESS_CRAFTING_TERMINAL.get();
            GridLinkables.register(item, WirelessTerminalItem.LINKABLE_HANDLER);
            LOGGER.info("Registered {} as linkable to Wireless Access Points: {}",
                    item, GridLinkables.get(item) != null);

            // Curios is optional: only touch that class when the mod is present.
            if (ModList.get().isLoaded("curios")) {
                CuriosIntegration.registerCurio();
            }
        });
    }
}
