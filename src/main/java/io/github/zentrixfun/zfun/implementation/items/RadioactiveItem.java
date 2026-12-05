package io.github.zentrixfun.zfun.implementation.items;

import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.attributes.Radioactive;
import io.github.zentrixfun.zfun.core.attributes.Radioactivity;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * A quick and easy implementation of {@link ZentrixFunItem} that also implements the
 * interface {@link Radioactive}.
 * This implementation is {@link NotPlaceable}!
 *
 * Simply specify a level of {@link Radioactivity} in the constructor.
 *
 * @author TheBusyBiscuit
 *
 * @see Radioactive
 * @see Radioactivity
 *
 */
public class RadioactiveItem extends ZentrixFunItem implements Radioactive, NotPlaceable {

    /**
     * This is the level of {@link Radioactivity} for this {@link ZentrixFunItem}
     */
    private final Radioactivity radioactivity;

    /**
     * This will create a new {@link RadioactiveItem} with the given level of {@link Radioactivity}
     *
     * @param itemGroup
     *            The {@link ItemGroup} of this {@link ZentrixFunItem}
     * @param radioactivity
     *            the level of {@link Radioactivity}
     * @param item
     *            the {@link ZentrixFunItemStack} this {@link ZentrixFunItem} represents
     * @param recipeType
     *            The {@link RecipeType} for this item
     * @param recipe
     *            The recipe of how to craft this {@link ZentrixFunItem}
     */
    @ParametersAreNonnullByDefault
    public RadioactiveItem(
            ItemGroup itemGroup,
            Radioactivity radioactivity,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe) {
        this(itemGroup, radioactivity, item, recipeType, recipe, null);
    }

    /**
     * This will create a new {@link RadioactiveItem} with the given level of {@link Radioactivity}
     *
     * @param itemGroup
     *            The {@link ItemGroup} of this {@link ZentrixFunItem}
     * @param radioactivity
     *            the level of {@link Radioactivity}
     * @param item
     *            the {@link ZentrixFunItemStack} this {@link ZentrixFunItem} represents
     * @param recipeType
     *            The {@link RecipeType} for this item
     * @param recipe
     *            The recipe of how to craft this {@link ZentrixFunItem}
     * @param recipeOutput
     *            The recipe output
     */
    @ParametersAreNonnullByDefault
    public RadioactiveItem(
            ItemGroup itemGroup,
            Radioactivity radioactivity,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            @Nullable ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);

        this.radioactivity = radioactivity;
        addItemHandler(onRightClick());
    }

    @Nonnull
    private ItemUseHandler onRightClick() {
        return PlayerRightClickEvent::cancel;
    }

    @Override
    @Nonnull
    public Radioactivity getRadioactivity() {
        return radioactivity;
    }
}
