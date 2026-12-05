package com.cwct.creativewireless.item;

import appeng.api.config.AccessRestriction;
import appeng.api.config.Actionable;
import appeng.core.localization.GuiText;
import appeng.core.localization.Tooltips;
import appeng.items.tools.powered.WirelessCraftingTerminalItem;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/**
 * A Wireless Crafting Terminal that behaves like a creative item: it has no usable energy buffer at
 * all, drawing power never drains it, and nothing can charge it.
 * <p>
 * This follows how Refined Storage's creative wireless grid works -- the item is simply not an
 * energy container: it stores no power in its components, has nowhere to put charge, and does not
 * advertise a stored amount in its tooltip.
 * <p>
 * The power methods still report a full buffer because that is the cheapest way to satisfy every
 * internal AE2 check ({@code current >= required} for opening the terminal, the menu's charge bar,
 * ...) without patching the terminal machinery itself.
 */
public class CreativeWirelessCraftingTerminalItem extends WirelessCraftingTerminalItem {
    private static final double CAPACITY = 2_000_000.0;

    public CreativeWirelessCraftingTerminalItem(Item.Properties properties) {
        super(() -> CAPACITY, properties);
    }

    @Override
    public double getAEMaxPower(ItemStack stack) {
        return CAPACITY;
    }

    @Override
    public double getAECurrentPower(ItemStack stack) {
        return CAPACITY;
    }

    @Override
    public double extractAEPower(ItemStack stack, double amount, Actionable mode) {
        return amount;
    }

    @Override
    public double injectAEPower(ItemStack stack, double amount, Actionable mode) {
        return 0;
    }

    @Override
    public AccessRestriction getPowerFlow(ItemStack stack) {
        return AccessRestriction.READ;
    }

    /**
     * Nothing can charge this item, not even in part.
     */
    @Override
    public double getChargeRate(ItemStack stack) {
        return 0;
    }

    /**
     * The durability-style power bar would always be full anyway; hide it.
     */
    @Override
    public boolean isBarVisible(ItemStack stack) {
        return false;
    }

    /**
     * AE2's {@code AEBasePoweredItem#appendHoverText} always adds a "stored power" line, which is
     * meaningless for a creative item. So instead of delegating to {@code super}, only the
     * "Linked / Unlinked" line that {@code WirelessTerminalItem} adds is reproduced here.
     */
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip,
            TooltipFlag flag) {
        if (getLinkedPosition(stack) == null) {
            tooltip.add(Tooltips.of(GuiText.Unlinked, Tooltips.RED));
        } else {
            tooltip.add(Tooltips.of(GuiText.Linked, Tooltips.GREEN));
        }

        tooltip.add(Component.translatable("tooltip.creative_wireless_terminal.infinite_power")
                .withStyle(ChatFormatting.GOLD));
    }
}
