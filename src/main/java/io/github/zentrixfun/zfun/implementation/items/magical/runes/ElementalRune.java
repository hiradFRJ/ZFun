package io.github.zentrixfun.zfun.implementation.items.magical.runes;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.items.altar.AncientAltar;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * An {@link ElementalRune} is a very simple and basic crafting component
 * used to craft various magical gadgets.
 * <p>
 * These runes are crafted using an {@link AncientAltar}.
 *
 * @author TheBusyBiscuit
 *
 */
public class ElementalRune extends ZentrixFunItem {

    @ParametersAreNonnullByDefault
    public ElementalRune(ItemGroup itemGroup, ZentrixFunItemStack item, ItemStack[] recipe) {
        this(itemGroup, item, recipe, null);
    }

    @ParametersAreNonnullByDefault
    public ElementalRune(
            ItemGroup itemGroup, ZentrixFunItemStack item, ItemStack[] recipe, @Nullable ItemStack recipeResult) {
        super(itemGroup, item, RecipeType.ANCIENT_ALTAR, recipe, recipeResult);
    }
}
