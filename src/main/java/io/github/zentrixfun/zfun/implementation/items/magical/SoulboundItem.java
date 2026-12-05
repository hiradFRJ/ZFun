package io.github.zentrixfun.zfun.implementation.items.magical;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.attributes.Soulbound;
import io.github.zentrixfun.zfun.implementation.items.magical.runes.SoulboundRune;
import io.github.zentrixfun.zfun.implementation.listeners.SoulboundListener;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * Represents an Item that will not drop upon death.
 *
 * @author TheBusyBiscuit
 *
 * @see Soulbound
 * @see SoulboundRune
 * @see SoulboundListener
 *
 */
public class SoulboundItem extends ZentrixFunItem implements Soulbound, NotPlaceable {

    @ParametersAreNonnullByDefault
    public SoulboundItem(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType type, ItemStack[] recipe) {
        super(itemGroup, item, type, recipe);
    }
}
