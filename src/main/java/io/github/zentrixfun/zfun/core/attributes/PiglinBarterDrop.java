package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.listeners.entity.PiglinListener;
import org.bukkit.entity.Piglin;
import org.bukkit.event.entity.EntityDropItemEvent;

/**
 * This interface, when attached to a {@link ZentrixFunItem}, provides a variable (0-100%) chance for
 * a {@link ZentrixFunItem} to be dropped by a {@link Piglin} on {@link EntityDropItemEvent}.
 *
 * @author dNiym
 *
 * @see PiglinListener
 * @see RandomMobDrop
 *
 */
public interface PiglinBarterDrop extends ItemAttribute {

    /**
     * Implement this method to make this {@link ZentrixFunItem} have a variable chance
     * of being dropped by a {@link Piglin} when bartering with them. This interface
     * should be used with the {@link RecipeType#BARTER_DROP}.
     *
     * It is recommended that this chance is kept reasonably low to feel like
     * a vanilla drop as a 100% chance will completely override all {@link Piglin}
     * barter drops. (NOTE: this feature only exists in 1.16+)
     *
     * @return The integer chance (1-99%) this {@link ZentrixFunItem} has to drop.
     */
    int getBarteringLootChance();
}
