package com.cwct.creativewireless;

import appeng.items.tools.powered.WirelessTerminalItem;
import appeng.menu.locator.MenuLocators;
import com.cwct.creativewireless.compat.CuriosIntegration;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

/**
 * Opens the creative wireless terminal from wherever it currently is: the player inventory first,
 * then the Curios slot.
 */
public final class TerminalOpener {
    private TerminalOpener() {
    }

    public static void openFor(ServerPlayer player) {
        var item = ModItems.CREATIVE_WIRELESS_CRAFTING_TERMINAL.get();
        var inventory = player.getInventory();

        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.is(item) && stack.getItem() instanceof WirelessTerminalItem terminal) {
                terminal.openFromInventory(player, MenuLocators.forInventorySlot(slot));
                return;
            }
        }

        // Curios is optional: only touch that class when the mod is present.
        if (ModList.get().isLoaded("curios") && CuriosIntegration.openFromCurio(player)) {
            return;
        }

        player.displayClientMessage(
                Component.translatable("message.creative_wireless_terminal.not_found")
                        .withStyle(ChatFormatting.GRAY),
                true);
    }
}
