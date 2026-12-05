package io.github.zentrixfun.zfun.implementation.items.armor;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.electric.gadgets.Jetpack;
import io.github.zentrixfun.zfun.implementation.tasks.player.ParachuteTask;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link Parachute} is a {@link ZentrixFunItem} that can be equipped as a chestplate.
 * It allows you slowly glide to the ground while holding shift.
 *
 * This class does not contain much code to see, check our the {@link ParachuteTask} class
 * for the actual logic behind this.
 *
 * @author TheBusyBiscuit
 *
 * @see ParachuteTask
 * @see Jetpack
 *
 */
public class Parachute extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public Parachute(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }
}
