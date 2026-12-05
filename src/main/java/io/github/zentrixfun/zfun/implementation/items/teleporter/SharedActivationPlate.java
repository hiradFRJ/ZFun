package io.github.zentrixfun.zfun.implementation.items.teleporter;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link SharedActivationPlate} is a teleporter activation plate
 * to which everyone has access.
 *
 * @author TheBusyBiscuit
 *
 * @see PersonalActivationPlate
 *
 */
public class SharedActivationPlate extends AbstractTeleporterPlate {

    @ParametersAreNonnullByDefault
    public SharedActivationPlate(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    @ParametersAreNonnullByDefault
    public boolean hasAccess(Player p, Block b) {
        // Shared - Everyone has access
        return true;
    }

    @Override
    public boolean loadDataByDefault() {
        return true;
    }
}
