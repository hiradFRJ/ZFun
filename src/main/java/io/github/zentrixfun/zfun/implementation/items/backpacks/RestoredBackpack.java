package io.github.zentrixfun.zfun.implementation.items.backpacks;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.player.PlayerBackpack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

/**
 * This class represents a {@link ZentrixFunBackpack} that has been restored via /zf backpack for retrieving items if the
 * original has been lost.
 * This backpack cannot be crafted nor crafted into other items. Its purpose is exclusively that of restoring
 * the lost inventory and shouldn't be used as a backpack replacement.
 * Right-Clicking will open the {@link Inventory} of the restored Backpack.
 *
 * @author Sfiguz7
 *
 * @see ZentrixFunBackpack
 * @see PlayerBackpack
 */
public class RestoredBackpack extends ZentrixFunBackpack {

    /**
     * This will create a new {@link ZentrixFunBackpack} with the given arguments.
     *
     * @param itemGroup
     *            the {@link ItemGroup} to bind this {@link ZentrixFunBackpack} to
     */
    @ParametersAreNonnullByDefault
    public RestoredBackpack(@Nonnull ItemGroup itemGroup) {
        super(54, itemGroup, ZentrixFunItems.RESTORED_BACKPACK, RecipeType.NULL, new ItemStack[9]);

        this.hidden = true;
    }
}
