package com.cwct.creativewireless.compat;

import appeng.items.tools.powered.WirelessCraftingTerminalItem;
import appeng.menu.MenuOpener;
import appeng.menu.locator.MenuLocators;
import com.cwct.creativewireless.ModItems;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

/**
 * Optional Curios integration.
 * <p>
 * The accessory slot itself is declared as data pack files
 * ({@code data/creative_wireless_terminal/curios/slots} + {@code curios/entities}), with AE2's
 * wireless terminal texture as its icon. This class teaches Curios that the creative terminal is a
 * curio, and lets the "open terminal" key open it straight out of the curio slot (AE2 19.x has a
 * built-in {@code MenuLocators.forCurioSlot} for that).
 * <p>
 * It is the only place that touches Curios classes, and it is only loaded when Curios is present.
 */
public final class CuriosIntegration {
    public static final String CURIOS_MOD_ID = "curios";
    /** Identifier of the accessory slot we add (see the data pack files). */
    public static final String SLOT_ID = "creative_wireless_terminal";

    private CuriosIntegration() {
    }

    public static boolean isLoaded() {
        return ModList.get().isLoaded(CURIOS_MOD_ID);
    }

    /**
     * Makes the creative terminal a curio that is only accepted by our own slot.
     */
    public static void registerCurio() {
        if (!isLoaded()) {
            return;
        }

        var item = ModItems.CREATIVE_WIRELESS_CRAFTING_TERMINAL.get();
        CuriosApi.registerCurio(item, new ICurioItem() {
            @Override
            public boolean canEquip(SlotContext context, ItemStack stack) {
                return SLOT_ID.equals(context.identifier());
            }
        });

        com.cwct.creativewireless.CreativeWirelessTerminalMod.LOGGER.info(
                "Registered {} as a Curios item for slot '{}'", item, SLOT_ID);
    }

    /**
     * Opens the terminal straight from the accessory slot.
     *
     * @return true when the terminal was found in a curio slot and the menu was opened
     */
    public static boolean openFromCurio(ServerPlayer player) {
        if (!isLoaded()) {
            return false;
        }

        var item = ModItems.CREATIVE_WIRELESS_CRAFTING_TERMINAL.get();
        var handler = CuriosApi.getCuriosInventory(player).orElse(null);
        if (handler == null) {
            return false;
        }

        var result = handler.findFirstCurio(item).orElse(null);
        if (result == null) {
            return false;
        }

        var menuType = ((WirelessCraftingTerminalItem) item).getMenuType();
        return MenuOpener.open(menuType, player, MenuLocators.forCurioSlot(result.slotContext().index()));
    }
}
