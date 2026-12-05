package io.github.zentrixfun.zfun.implementation.items.backpacks;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Soulbound;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

/**
 * This implementation of {@link ZentrixFunBackpack} is also {@link Soulbound}.
 *
 * @author TheBusyBiscuit
 *
 */
public class SoulboundBackpack extends ZentrixFunBackpack implements Soulbound {

    @ParametersAreNonnullByDefault
    public SoulboundBackpack(
            int size, ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(size, itemGroup, item, recipeType, recipe);
    }
}
