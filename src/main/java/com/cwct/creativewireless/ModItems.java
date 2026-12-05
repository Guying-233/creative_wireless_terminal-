package com.cwct.creativewireless;

import com.cwct.creativewireless.item.CreativeWirelessCraftingTerminalItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(CreativeWirelessTerminalMod.MOD_ID);

    public static final DeferredItem<CreativeWirelessCraftingTerminalItem> CREATIVE_WIRELESS_CRAFTING_TERMINAL =
            ITEMS.registerItem("creative_wireless_crafting_terminal",
                    CreativeWirelessCraftingTerminalItem::new,
                    new Item.Properties().stacksTo(1));

    private ModItems() {
    }

    public static void register(IEventBus modBus) {
        ITEMS.register(modBus);
    }
}
