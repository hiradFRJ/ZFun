package io.github.zentrixfun.zfun.implementation.items;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotConfigurable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link HiddenItem} is a {@link NotConfigurable} {@link ZentrixFunItem}
 * that is hidden from the ZentrixFun guide.
 *
 * @author char321
 *
 */
public class HiddenItem extends ZentrixFunItem implements NotConfigurable {

    @ParametersAreNonnullByDefault
    public HiddenItem(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
        this.setHidden(true);
    }
}
