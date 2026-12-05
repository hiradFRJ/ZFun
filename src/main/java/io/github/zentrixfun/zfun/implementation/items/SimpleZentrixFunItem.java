package io.github.zentrixfun.zfun.implementation.items;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * This is basically a quickstart class for your very first {@link ZentrixFunItem}.
 * This class easily allows you to add one {@link ItemHandler} to your {@link ZentrixFunItem}.
 *
 * You could use an {@link ItemUseHandler} for example to give your {@link ZentrixFunItem}
 * very basic right-click functionalities.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see ItemUseHandler
 * @see ZentrixFunItem
 *
 * @param <T>
 *            The Type of {@link ItemHandler} to add to this {@link ZentrixFunItem}
 */
public abstract class SimpleZentrixFunItem<T extends ItemHandler> extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    protected SimpleZentrixFunItem(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @ParametersAreNonnullByDefault
    protected SimpleZentrixFunItem(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            @Nullable ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);
    }

    @Override
    public void preRegister() {
        addItemHandler(getItemHandler());
    }

    /**
     * This returns the {@link ItemHandler} that will be added to this {@link ZentrixFunItem}.
     *
     * @return The {@link ItemHandler} that should be added to this {@link ZentrixFunItem}
     */
    public abstract @Nonnull T getItemHandler();
}
