package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.misc.BasicCircuitBoard;
import io.github.zentrixfun.zfun.implementation.listeners.entity.MobDropListener;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDeathEvent;

/**
 * This interface, when attached to a {@link ZentrixFunItem}, provides an easy method for adding
 * a % chance to drop for an {@link ZentrixFunItem} on {@link EntityDeathEvent}, this chance is 0-100
 * and used in conjunction with the {@link RecipeType#MOB_DROP}.
 *
 * @author dNiym
 *
 * @see BasicCircuitBoard
 * @see MobDropListener
 * @see PiglinBarterDrop
 *
 */
public interface RandomMobDrop extends ItemAttribute {

    /**
     * Implement this method to make the object have a variable chance of being
     * added to the dropList when {@link EntityType} specified in
     * the {@link RecipeType#MOB_DROP} is killed by the {@link Player}.
     *
     * @return The integer chance (0-100%) {@link ZentrixFunItem} has to drop.
     */
    int getMobDropChance();
}
