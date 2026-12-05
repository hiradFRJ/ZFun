package io.github.zentrixfun.zfun.utils;

import java.util.Arrays;
import java.util.List;

import javax.annotation.Nonnull;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import io.github.bakedlibs.dough.common.ChatColors;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;

import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ClickAction;
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu;
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.ChestMenu.MenuClickHandler;

public final class ChestMenuUtils {

    private ChestMenuUtils() {}

    private static final ItemStack UI_BACKGROUND =
        new ZentrixFunItemStack("_UI_BACKGROUND", Material.GRAY_STAINED_GLASS_PANE, " ");
    private static final ItemStack INPUT_SLOT =
        new ZentrixFunItemStack("_UI_INPUT_SLOT", Material.CYAN_STAINED_GLASS_PANE, " ");
    private static final ItemStack OUTPUT_SLOT =
        new ZentrixFunItemStack("_UI_OUTPUT_SLOT", Material.ORANGE_STAINED_GLASS_PANE, " ");

    private static final ItemStack NO_PERMISSION =
        new ZentrixFunItemStack("_UI_NO_PERMISSION", Material.BARRIER, "No Permission");
    private static final ItemStack NOT_RESEARCHED =
        new ZentrixFunItemStack("_UI_NOT_RESEARCHED", Material.BARRIER, "Not researched");

    private static final ItemStack BACK_BUTTON = new ZentrixFunItemStack(
        "_UI_BACK", Material.ENCHANTED_BOOK, "&7\u21E6 Back", meta -> meta.addItemFlags(ItemFlag.HIDE_ENCHANTS));
    private static final ItemStack MENU_BUTTON = new ZentrixFunItemStack(
        "_UI_MENU", Material.COMPARATOR, "&eSettings / Info", "", "&7\u21E8 Click to see more");
    private static final ItemStack SEARCH_BUTTON = new ZentrixFunItemStack("_UI_SEARCH", Material.NAME_TAG, "&bSearch");
    private static final ItemStack WIKI_BUTTON =
        new ZentrixFunItemStack("_UI_WIKI", Material.KNOWLEDGE_BOOK, "&3ZentrixFun Wiki");

    private static final ItemStack PREV_BUTTON_ACTIVE =
        new ZentrixFunItemStack("_UI_PREVIOUS_ACTIVE", Material.LIME_STAINED_GLASS_PANE, "&r\u21E6 Previous Page");
    private static final ItemStack NEXT_BUTTON_ACTIVE =
        new ZentrixFunItemStack("_UI_NEXT_ACTIVE", Material.LIME_STAINED_GLASS_PANE, "&rNext Page \u21E8");
    private static final ItemStack PREV_BUTTON_INACTIVE =
        new ZentrixFunItemStack("_UI_PREVIOUS_INACTIVE", Material.BLACK_STAINED_GLASS_PANE, "&8\u21E6 Previous Page");
    private static final ItemStack NEXT_BUTTON_INACTIVE =
        new ZentrixFunItemStack("_UI_NEXT_INACTIVE", Material.BLACK_STAINED_GLASS_PANE, "&8Next Page \u21E8");

    private static final ChestMenu.AdvancedMenuClickHandler OUTPUT_HANDLER = new ChestMenu.AdvancedMenuClickHandler() {

        @Override
        public boolean onClick(Player p, int slot, ItemStack cursor, ClickAction action) {
            return false;
        }

        @Override
        public boolean onClick(InventoryClickEvent e, Player p, int slot, ItemStack cursor, ClickAction action) {
            return cursor == null || cursor.getType() == null || cursor.getType() == Material.AIR;
        }
    };

    private static final MenuClickHandler CLICK_HANDLER = (p, s, i, a) -> false;

    public static @Nonnull ItemStack getBackground() {
        return UI_BACKGROUND;
    }

    public static @Nonnull ItemStack getNoPermissionItem() {
        return NO_PERMISSION;
    }

    public static @Nonnull ItemStack getNotResearchedItem() {
        return NOT_RESEARCHED;
    }

    public static @Nonnull ItemStack getInputSlotTexture() {
        return INPUT_SLOT;
    }

    public static @Nonnull ItemStack getOutputSlotTexture() {
        return OUTPUT_SLOT;
    }

    public static @Nonnull MenuClickHandler getEmptyClickHandler() {
        return CLICK_HANDLER;
    }

    public static @Nonnull ChestMenu.AdvancedMenuClickHandler getDefaultOutputHandler() {
        return OUTPUT_HANDLER;
    }

    public static @Nonnull ItemStack getBackButton(@Nonnull Player p, String... lore) {
        return ItemStackFactory.create(
                BACK_BUTTON, "&7\u21E6 " + ZentrixFun.getLocalization().getMessage(p, "guide.back.title"), lore);
    }

    public static @Nonnull ItemStack getMenuButton(@Nonnull Player p) {
        return ItemStackFactory.create(
                MENU_BUTTON,
                ChatColor.YELLOW + ZentrixFun.getLocalization().getMessage(p, "guide.title.settings"),
                "",
                "&7\u21E8 " + ZentrixFun.getLocalization().getMessage(p, "guide.tooltips.open-itemgroup"));
    }

    public static @Nonnull ItemStack getSearchButton(@Nonnull Player p) {
        return ItemStackFactory.create(SEARCH_BUTTON, meta -> {
            meta.setDisplayName(ChatColors.color(ZentrixFun.getLocalization().getMessage(p, "guide.search.name")));

            List<String> lore = Arrays.asList(
                    "", ChatColor.GRAY + "\u21E8 " + ZentrixFun.getLocalization().getMessage(p, "guide.search.tooltip"));
            lore.replaceAll(ChatColors::color);
            meta.setLore(lore);
        });
    }

    public static @Nonnull ItemStack getWikiButton() {
        return WIKI_BUTTON;
    }

    public static @Nonnull ItemStack getPreviousButton(@Nonnull Player p, int page, int pages) {
        if (pages == 1 || page == 1) {
            return ItemStackFactory.create(PREV_BUTTON_INACTIVE, meta -> {
                meta.setDisplayName(ChatColor.DARK_GRAY
                        + "\u21E6 "
                        + ZentrixFun.getLocalization().getMessage(p, "guide.pages.previous"));
                meta.setLore(Arrays.asList("", ChatColor.GRAY + "(" + page + " / " + pages + ")"));
            });
        } else {
            return ItemStackFactory.create(PREV_BUTTON_ACTIVE, meta -> {
                meta.setDisplayName(
                        ChatColor.WHITE + "\u21E6 " + ZentrixFun.getLocalization().getMessage(p, "guide.pages.previous"));
                meta.setLore(Arrays.asList("", ChatColor.GRAY + "(" + page + " / " + pages + ")"));
            });
        }
    }

    public static @Nonnull ItemStack getNextButton(@Nonnull Player p, int page, int pages) {
        if (pages == 1 || page == pages) {
            return ItemStackFactory.create(NEXT_BUTTON_INACTIVE, meta -> {
                meta.setDisplayName(
                        ChatColor.DARK_GRAY + ZentrixFun.getLocalization().getMessage(p, "guide.pages.next") + " \u21E8");
                meta.setLore(Arrays.asList("", ChatColor.GRAY + "(" + page + " / " + pages + ")"));
            });
        } else {
            return ItemStackFactory.create(NEXT_BUTTON_ACTIVE, meta -> {
                meta.setDisplayName(
                        ChatColor.WHITE + ZentrixFun.getLocalization().getMessage(p, "guide.pages.next") + " \u21E8");
                meta.setLore(Arrays.asList("", ChatColor.GRAY + "(" + page + " / " + pages + ")"));
            });
        }
    }

    public static void drawBackground(@Nonnull ChestMenu menu, int... slots) {
        for (int slot : slots) {
            menu.addItem(slot, getBackground(), getEmptyClickHandler());
        }
    }

    public static void updateProgressbar(
            @Nonnull ChestMenu menu, int slot, int timeLeft, int time, @Nonnull ItemStack indicator) {
        Inventory inv = menu.toInventory();

        // We don't need to update the progress bar if noone is watching :o
        if (inv == null || inv.getViewers().isEmpty()) {
            return;
        }

        ItemStack item = indicator.clone();
        ItemMeta im = item.getItemMeta();
        im.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);

        if (im instanceof Damageable damageable) {
            damageable.setDamage(getDurability(item, timeLeft, time));
        }

        im.setDisplayName(" ");
        im.setLore(Arrays.asList(
                getProgressBar(timeLeft, time), "", ChatColor.GRAY + NumberUtils.getTimeLeft(timeLeft / 2)));
        item.setItemMeta(im);

        menu.replaceExistingItem(slot, item);
    }

    public static @Nonnull String getProgressBar(int time, int total) {
        StringBuilder builder = new StringBuilder();
        float percentage = Math.round(((((total - time) * 100.0F) / total) * 100.0F) / 100.0F);

        builder.append(NumberUtils.getColorFromPercentage(percentage));

        int rest = 20;
        for (int i = (int) percentage; i >= 5; i = i - 5) {
            builder.append(':');
            rest--;
        }

        builder.append("&7");

        for (int i = 0; i < rest; i++) {
            builder.append(':');
        }

        builder.append(" - ").append(percentage).append('%');
        return ChatColors.color(builder.toString());
    }

    private static short getDurability(@Nonnull ItemStack item, int timeLeft, int max) {
        return (short) ((item.getType().getMaxDurability() / max) * timeLeft);
    }
}
