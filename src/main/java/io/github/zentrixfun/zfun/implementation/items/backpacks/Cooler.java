package io.github.zentrixfun.zfun.implementation.items.backpacks;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.food.Juice;
import io.github.zentrixfun.zfun.implementation.listeners.CoolerListener;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link Cooler} is a special variant of the {@link ZentrixFunBackpack}.
 * It can only hold {@link Juice Juices} and auto-consumes those when a {@link Player}
 * loses hunger while carrying a {@link Cooler} filled with {@link Juice}.
 *
 * @author TheBusyBiscuit
 *
 * @see Juice
 * @see CoolerListener
 *
 */
public class Cooler extends ZentrixFunBackpack {

    @ParametersAreNonnullByDefault
    public Cooler(int size, ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(size, itemGroup, item, recipeType, recipe);
    }

    @Override
    public boolean isItemAllowed(ItemStack item, ZentrixFunItem itemAsZentrixFunItem) {
        // A Cooler only allows Juices
        return itemAsZentrixFunItem instanceof Juice;
    }
}
