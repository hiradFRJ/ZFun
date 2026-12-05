package io.github.zentrixfun.zfun.core.networks.cargo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

import javax.annotation.Nonnull;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.internal.xzavier.storage.callback.IAsyncReadCallback;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.AZentrixFunDataContainer;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.debug.Debug;
import io.github.zentrixfun.zfun.core.debug.TestCase;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.cargo.CargoNode;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import io.github.zentrixfun.zfun.utils.itemstack.ItemStackWrapper;

/**
 * The {@link ItemFilter} is a performance-optimization for our {@link CargoNet}.
 * It is a snapshot of a cargo node's configuration.
 *
 * @author TheBusyBiscuit
 * @author StarWishsama
 * @author Xzavier0722
 *
 * @see CargoNet
 * @see CargoNetworkTask
 *
 */
class ItemFilter implements Predicate<ItemStack> {

    /**
     * Our {@link List} of items to check against, might be empty.
     * This has a maximum capacity of 9.
     */
    private final List<ItemStackWrapper> items = new ArrayList<>(9);

    /**
     * Our default value for this {@link ItemFilter}.
     * A default value of {@literal true} will mean that it returns true if no
     * match was found. It will deny any items that match.
     * A default value of {@literal false} means that it will return false if no
     * match was found. Only items that match will make it past this {@link ItemFilter}.
     */
    private boolean rejectOnMatch;

    /**
     * Whether we should also compare the lore.
     */
    private boolean checkLore;

    /**
     * If an {@link ItemFilter} is marked as dirty / outdated, then it will be updated
     * on the next tick.
     */
    private volatile boolean dirty = true;

    private volatile boolean isLoading = false;

    /**
     * This creates a new {@link ItemFilter} for the given {@link Block}.
     * This will copy all settings from that {@link Block} to this filter.
     *
     * @param b
     *            The {@link Block}
     */
    public ItemFilter(@Nonnull Block b) {
        update(b);
    }

    /**
     * This updates or refreshes the {@link ItemFilter} to copy the settings
     * from the given {@link Block}. It takes a new snapshot.
     *
     * @param b
     *            The {@link Block}
     */
    public void update(@Nonnull Block b) {
        if (!isDirty() || isLoading) {
            return;
        }

        var blockData = StorageCacheUtils.getDataContainer(b.getLocation());
        if (blockData.isDataLoaded()) {
            update(blockData);
        } else {
            isLoading = true;
            ZentrixFun.getDatabaseManager().getBlockDataController().loadDataAsync(blockData, new IAsyncReadCallback<>() {
                @Override
                public void onResult(AZentrixFunDataContainer result) {
                    update(blockData);
                    isLoading = false;
                }
            });
        }
    }

    private void update(AZentrixFunDataContainer data) {
        if (!isDirty()) {
            return;
        }

        ZentrixFunItem item = ZentrixFunItem.getById(data.getSfId());
        var menu =
                data instanceof ZentrixFunBlockData sbd ? sbd.getBlockMenu() : ((ZentrixFunUniversalData) data).getMenu();

        if (!(item instanceof CargoNode) || menu == null) {
            // Don't filter for a non-existing item (safety check)
            clear(false);
        } else {
            try {
                CargoNode node = (CargoNode) item;

                if (!node.hasItemFilter()) {
                    // Node does not have a filter, allow everything
                    clear(true);
                } else {
                    int[] slots = CargoUtils.getFilteringSlots();
                    int inventorySize = menu.toInventory().getSize();

                    if (inventorySize < slots[slots.length - 1]) {
                        /*
                         * Related to #2876
                         * The reason was a missing negation int he filtering statement above.
                         * However if that ever happens again, we will know the reason and be able
                         * to send a warning in response to it.
                         */
                        item.warn("Cargo Node was marked as a 'filtering' node but has an insufficient inventory size"
                                + " ("
                                + inventorySize
                                + ")");
                        return;
                    }

                    this.items.clear();
                    // TODO: Merge it with the code below
                    /*
                    this.checkLore = Boolean.parseBoolean(blockData.getString("filter-lore"));
                    this.rejectOnMatch = !"whitelist".equalsIgnoreCase(blockData.getString("filter-type"));
                     */
                    this.checkLore = Objects.equals(data.getData("filter-lore"), "true");
                    this.rejectOnMatch = !Objects.equals(data.getData("filter-type"), "whitelist");

                    for (int slot : slots) {
                        ItemStack stack = menu.getItemInSlot(slot);

                        if (stack != null && stack.getType() != Material.AIR) {
                            this.items.add(ItemStackWrapper.wrap(stack));
                        }
                    }
                }
            } catch (Exception | LinkageError x) {
                item.error("Something went wrong while updating the ItemFilter for this cargo node.", x);
            }
        }

        this.dirty = false;
    }

    /**
     * This will clear the {@link ItemFilter} and reject <strong>any</strong>
     * {@link ItemStack}.
     *
     * @param rejectOnMatch
     *            Whether the item should be rejected on matches
     */
    private void clear(boolean rejectOnMatch) {
        this.items.clear();
        this.checkLore = false;
        this.rejectOnMatch = rejectOnMatch;
    }

    /**
     * Whether this {@link ItemFilter} is outdated and needs to be refreshed.
     *
     * @return Whether the filter is outdated.
     */
    public boolean isDirty() {
        return this.dirty;
    }

    /**
     * This marks this {@link ItemFilter} as dirty / outdated.
     */
    public void markDirty() {
        this.dirty = true;
    }

    @Override
    public boolean test(@Nonnull ItemStack item) {
        if (isDirty()) {
            return false;
        }

        Debug.log(TestCase.CARGO_INPUT_TESTING, "ItemFilter#test({})", item);
        /*
         * An empty Filter does not need to be iterated over.
         * We can just return our default value in this scenario.
         */
        if (items.isEmpty()) {
            return rejectOnMatch;
        }

        // The amount of potential matches with that item.
        final Material itemType = item.getType();
        int potentialMatches = 0;
        ItemStackWrapper singleCandidate = null;

        for (ItemStackWrapper stack : items) {
            if (stack.getType() == itemType) {
                if (++potentialMatches == 1) {
                    singleCandidate = stack;
                } else {
                    break;
                }
            }
        }

        if (potentialMatches == 0) {
            return rejectOnMatch;
        }

        if (potentialMatches == 1) {
            return ZentrixFunUtils.isItemSimilar(item, singleCandidate, checkLore, false) ? !rejectOnMatch : rejectOnMatch;
        }

        final ItemStack subject = ItemStackWrapper.wrap(item);
        for (ItemStackWrapper stack : items) {
            if (stack.getType() == itemType && ZentrixFunUtils.isItemSimilar(subject, stack, checkLore, false)) {
                return !rejectOnMatch;
            }
        }
        return rejectOnMatch;
    }
}
