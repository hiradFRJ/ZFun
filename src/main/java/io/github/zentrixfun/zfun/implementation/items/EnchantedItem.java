package io.github.zentrixfun.zfun.implementation.items;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link EnchantedItem} is an enchanted {@link ZentrixFunItem}.
 * By default, this class sets items to be not disenchantable.
 *
 * @author Fury_Phoenix
 *
 */
public class EnchantedItem extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public EnchantedItem(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
        disenchantable = false;
    }
}
