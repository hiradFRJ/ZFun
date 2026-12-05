package io.github.zentrixfun.zfun.implementation.listeners.crafting;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.implementation.items.VanillaItem;
import javax.annotation.Nullable;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;

interface ZentrixFunCraftingListener extends Listener {

    default boolean hasUnallowedItems(@Nullable ItemStack item1, @Nullable ItemStack item2) {
        if (ZentrixFunGuide.isGuideItem(item1) || ZentrixFunGuide.isGuideItem(item2)) {
            return true;
        } else {
            ZentrixFunItem sfItem1 = ZentrixFunItem.getByItem(item1);
            ZentrixFunItem sfItem2 = ZentrixFunItem.getByItem(item2);
            return isUnallowed(sfItem1) || isUnallowed(sfItem2);
        }
    }

    default boolean isUnallowed(@Nullable ItemStack item) {
        if (item == null) {
            return false;
        }

        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);
        return isUnallowed(sfItem);
    }

    default boolean isUnallowed(@Nullable ZentrixFunItem item) {
        return item != null && !(item instanceof VanillaItem) && !item.isDisabled();
    }

    default boolean isCraftingUnallowed(@Nullable ItemStack item) {
        if (item == null) {
            return false;
        }

        ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);
        return isCraftingUnallowed(sfItem);
    }

    default boolean isCraftingUnallowed(@Nullable ZentrixFunItem item) {
        return item != null && !item.isUseableInWorkbench();
    }
}
