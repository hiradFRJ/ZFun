package io.github.zentrixfun.zfun.implementation.items.misc;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.Smeltery;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * An {@link AlloyIngot} is a blend of different metals and resources.
 * These ingots can be crafted using a {@link Smeltery}.
 *
 * @author TheBusyBiscuit
 *
 * @see Smeltery
 *
 */
public class AlloyIngot extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public AlloyIngot(ItemGroup itemGroup, ZentrixFunItemStack item, ItemStack[] recipe) {
        super(itemGroup, item, RecipeType.SMELTERY, recipe);
    }
}
