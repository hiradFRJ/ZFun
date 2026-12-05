package io.github.zentrixfun.zfun.api.items;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.api.items.groups.LockedItemGroup;
import io.github.zentrixfun.zfun.api.items.groups.SeasonalItemGroup;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.compatibility.VersionedItemFlag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.apache.commons.lang.Validate;
import org.bukkit.ChatColor;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Represents an item group, which structure
 * multiple {@link ZentrixFunItem} in the {@link ZentrixFunGuide}.
 *
 * @author TheBusyBiscuit
 *
 * @see LockedItemGroup
 * @see SeasonalItemGroup
 *
 */
public class ItemGroup implements Keyed {

    private ZentrixFunAddon addon;

    protected final List<ZentrixFunItem> items = new ArrayList<>();
    protected final NamespacedKey key;
    protected final ItemStack item;
    protected int tier;
    protected boolean crossAddonItemGroup = false;

    /**
     * Constructs a new {@link ItemGroup} with the given {@link NamespacedKey} as an identifier
     * and the given {@link ItemStack} as its display item.
     * The tier is set to a default value of {@code 3}.
     *
     * @param key
     *            The {@link NamespacedKey} that is used to identify this {@link ItemGroup}
     * @param item
     *            The {@link ItemStack} that is used to display this {@link ItemGroup}
     */
    @ParametersAreNonnullByDefault
    public ItemGroup(NamespacedKey key, ItemStack item) {
        this(key, item, 3);
    }

    /**
     * Constructs a new {@link ItemGroup} with the given {@link NamespacedKey} as an identifier
     * and the given {@link ItemStack} as its display item.
     *
     * @param key
     *            The {@link NamespacedKey} that is used to identify this {@link ItemGroup}
     * @param item
     *            The {@link ItemStack} that is used to display this {@link ItemGroup}
     * @param tier
     *            The tier of this {@link ItemGroup}, higher tiers will make this {@link ItemGroup} appear further down
     *            in
     *            the {@link ZentrixFunGuide}
     */
    @ParametersAreNonnullByDefault
    public ItemGroup(NamespacedKey key, ItemStack item, int tier) {
        Validate.notNull(key, "An item group's NamespacedKey must not be null!");
        Validate.notNull(item, "An item group's ItemStack must not be null!");

        this.item = item;
        this.key = key;

        ItemMeta meta = item.getItemMeta();
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        meta.addItemFlags(VersionedItemFlag.HIDE_ADDITIONAL_TOOLTIP);
        this.item.setItemMeta(meta);
        this.tier = tier;
    }

    @Override
    public final @Nonnull NamespacedKey getKey() {
        return key;
    }

    /**
     * Registers this {@link ItemGroup}.
     * <p>
     * By default, an {@link ItemGroup} is automatically registered when
     * a {@link ZentrixFunItem} was added to it.
     *
     * @param addon
     *            The {@link ZentrixFunAddon} that wants to register this {@link ItemGroup}
     */
    public void register(@Nonnull ZentrixFunAddon addon) {
        Validate.notNull(addon, "The Addon cannot be null");

        if (isRegistered()) {
            throw new UnsupportedOperationException("This ItemGroup has already been registered!");
        }

        this.addon = addon;

        ZentrixFun.getRegistry().getAllItemGroups().add(this);
        sortCategoriesByTier();
    }

    /**
     * This method returns whether this {@link ItemGroup} has been registered yet.
     * More specifically: Whether {@link #register(ZentrixFunAddon)} was called or not.
     *
     * @return Whether this {@link ItemGroup} has been registered
     */
    public boolean isRegistered() {
        return this.addon != null && ZentrixFun.getRegistry().getAllItemGroups().contains(this);
    }

    /**
     * Returns the tier of this {@link ItemGroup}.
     * The tier determines the position of this {@link ItemGroup} in the {@link ZentrixFunGuide}.
     *
     * @return the tier of this {@link ItemGroup}
     */
    public int getTier() {
        return tier;
    }

    /**
     * This sets the tier of this {@link ItemGroup}.
     * The tier determines the position of this {@link ItemGroup} in the {@link ZentrixFunGuide}.
     *
     * @param tier
     *            The tier for this {@link ItemGroup}
     */
    public void setTier(int tier) {
        this.tier = tier;

        // Refresh ItemGroup order if already registered.
        if (isRegistered()) {
            sortCategoriesByTier();
        }
    }

    /**
     * This refreshes the {@link ItemGroup} order.
     */
    private void sortCategoriesByTier() {
        List<ItemGroup> categories = ZentrixFun.getRegistry().getAllItemGroups();
        Collections.sort(categories, Comparator.comparingInt(ItemGroup::getTier));
    }

    /**
     * This returns the {@link ZentrixFunAddon} which has registered this {@link ItemGroup}.
     * Or null if it has not been registered yet.
     *
     * @return The {@link ZentrixFunAddon} or null if unregistered
     */
    public final @Nullable ZentrixFunAddon getAddon() {
        return addon;
    }

    /**
     * Adds the given {@link ZentrixFunItem} to this {@link ItemGroup}.
     *
     * @param item
     *            the {@link ZentrixFunItem} that should be added to this {@link ItemGroup}
     */
    public void add(@Nonnull ZentrixFunItem item) {
        Validate.notNull(item, "Cannot add null Items to an ItemGroup!");

        if (items.contains(item)) {
            // Ignore duplicate entries
            return;
        }

        if (isRegistered()
                && !isCrossAddonItemGroup()
                && !item.getAddon().getName().equals(this.addon.getName())) {
            item.warn("This item does not belong into ItemGroup " + this + " as that group belongs to "
                    + this.addon.getName());
        }

        items.add(item);
    }

    /**
     * Removes the given {@link ZentrixFunItem} from this {@link ItemGroup}.
     *
     * @param item
     *            the {@link ZentrixFunItem} that should be removed from this {@link ItemGroup}
     */
    public void remove(@Nonnull ZentrixFunItem item) {
        Validate.notNull(item, "Cannot remove null from an ItemGroup!");
        items.remove(item);
    }

    /**
     * This method returns a localized display item of this {@link ItemGroup}
     * for the specified {@link Player}.
     *
     * @param p
     *            The Player to create this {@link ItemStack} for
     *
     * @return A localized display item for this {@link ItemGroup}
     */
    public @Nonnull ItemStack getItem(@Nonnull Player p) {
        return ItemStackFactory.create(item, meta -> {
            String name = ZentrixFun.getLocalization().getItemGroupName(p, getKey());

            if (name == null) {
                name = item.getItemMeta().getDisplayName();
            }

            if (this instanceof SeasonalItemGroup) {
                meta.setDisplayName(ChatColor.GOLD + name);
            } else {
                meta.setDisplayName(ChatColor.YELLOW + name);
            }

            meta.setLore(Arrays.asList(
                    "",
                    ChatColor.GRAY + "\u21E8 " + ChatColor.GREEN
                            + ZentrixFun.getLocalization().getMessage(p, "guide.tooltips.open-itemgroup")));
        });
    }

    /**
     * This method makes Walshy happy.
     * It adds a way to get the name of a {@link ItemGroup} without localization nor coloring.
     *
     * @return The unlocalized name of this {@link ItemGroup}
     */
    public @Nonnull String getUnlocalizedName() {
        return ChatColor.stripColor(item.getItemMeta().getDisplayName());
    }

    /**
     * This returns the localized display name of this {@link ItemGroup} for the given {@link Player}.
     * The method will fall back to {@link #getUnlocalizedName()} if no translation was found.
     *
     * @param p
     *            The {@link Player} who to translate the name for
     *
     * @return The localized name of this {@link ItemGroup}
     */
    public @Nonnull String getDisplayName(@Nonnull Player p) {
        String localized = ZentrixFun.getLocalization().getItemGroupName(p, getKey());

        if (localized != null) {
            return localized;
        } else {
            return getUnlocalizedName();
        }
    }

    /**
     * Returns all instances of {@link ZentrixFunItem} bound to this {@link ItemGroup}.
     *
     * @return the list of ZentrixFunItems bound to this {@link ItemGroup}
     */
    public @Nonnull List<ZentrixFunItem> getItems() {
        return items;
    }

    /**
     * This method returns whether a given {@link ZentrixFunItem} exists in this {@link ItemGroup}.
     *
     * @param item
     *            The {@link ZentrixFunItem} to find
     *
     * @return Whether the given {@link ZentrixFunItem} was found in this {@link ItemGroup}
     */
    public boolean contains(@Nullable ZentrixFunItem item) {
        return item != null && items.contains(item);
    }

    /**
     * This method returns whether this {@link ItemGroup} can be accessed
     * by the given {@link Player}. If an {@link ItemGroup} is not accessible,
     * it will not show up in the {@link ZentrixFunGuide} nor will items from this
     * {@link ItemGroup} show up in the guide search.
     *
     * @param p
     *            The {@link Player} to check for
     *
     * @return Whether this {@link ItemGroup} is accessible by the given {@link Player}
     */
    public boolean isAccessible(@Nonnull Player p) {
        return true;
    }

    /**
     * This method returns whether this {@link ItemGroup} can be viewed
     * by the given {@link Player}. Empty {@link ItemGroup ItemGroups} will not
     * be visible. This includes {@link ItemGroup ItemGroups} where every {@link ZentrixFunItem}
     * is disabled. If an {@link ItemGroup} is not accessible by the {@link Player},
     * see {@link #isAccessible(Player)}, this method will also return false.
     *
     * @param p
     *            The {@link Player} to check for
     *
     * @return Whether this {@link ItemGroup} is visible to the given {@link Player}
     */
    public boolean isVisible(@Nonnull Player p) {
        if (items.isEmpty() || !isAccessible(p)) {
            return false;
        }

        for (ZentrixFunItem zentrixfunItem : getItems()) {
            /*
             * If any item for this item group is visible,
             * the item group itself is also visible.
             * Empty item groups are not displayed.
             */
            if (!zentrixfunItem.isHidden() && !zentrixfunItem.isDisabledIn(p.getWorld())) {
                return true;
            }
        }

        return false;
    }

    /**
     * Returns if items from other addons are allowed to be
     * added to this {@link ItemGroup}.
     *
     * @return true if items from other addons are allowed to be added to this {@link ItemGroup}.
     */
    public boolean isCrossAddonItemGroup() {
        return crossAddonItemGroup;
    }

    /**
     * This method will set if this {@link ItemGroup} will
     * allow {@link ZentrixFunItem}s from other addons to
     * be added, without a warning, into the group. False by default.
     * If set to true, ZentrixFun will not warn about items being added.
     *
     * @param crossAddonItemGroup
     *                          Whether items from another addon are allowable
     */
    public void setCrossAddonItemGroup(boolean crossAddonItemGroup) {
        this.crossAddonItemGroup = crossAddonItemGroup;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj instanceof ItemGroup group) {
            return group.getKey().equals(this.getKey());
        } else {
            return false;
        }
    }

    @Override
    public final int hashCode() {
        return key.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {" + key + ",tier=" + tier + "}";
    }

    /**
     * This method checks whether this {@link ItemGroup} will be hidden for the specified
     * {@link Player}.
     *
     * Categories are hidden if all of their items have been disabled.
     *
     * @param p
     *            The {@link Player} to check for
     *
     * @return Whether this {@link ItemGroup} will be hidden to the given {@link Player}
     */
    @Deprecated
    public boolean isHidden(@Nonnull Player p) {
        return !isVisible(p);
    }
}
