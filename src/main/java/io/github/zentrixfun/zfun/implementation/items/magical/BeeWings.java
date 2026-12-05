package io.github.zentrixfun.zfun.implementation.items.magical;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.listeners.BeeWingsListener;
import io.github.zentrixfun.zfun.implementation.tasks.player.BeeWingsTask;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link BeeWings} are a special form of the elytra which gives you a slow falling effect
 * when you approach the ground.
 *
 * @author beSnow
 * @author TheBusyBiscuit
 *
 * @see BeeWingsListener
 * @see BeeWingsTask
 *
 */
public class BeeWings extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public BeeWings(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }
}
