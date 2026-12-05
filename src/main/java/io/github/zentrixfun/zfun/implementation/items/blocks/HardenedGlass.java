package io.github.zentrixfun.zfun.implementation.items.blocks;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.WitherProof;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.inventory.ItemStack;

/**
 * {@link HardenedGlass} is a special kind of block which cannot be destroyed by explosions.
 * It is partially {@link WitherProof}, as it cannot be destroyed through explosions caused by
 * a {@link WitherSkull}. However the {@link Wither} is still able to destroy it directly.
 *
 * @author TheBusyBiscuit
 *
 * @see WitherProofBlock
 *
 */
public class HardenedGlass extends WitherProofBlock {
    @ParametersAreNonnullByDefault
    public HardenedGlass(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);
    }

    @Override
    public void onAttackEvent(EntityChangeBlockEvent event) {
        // the Hardened Glass does not proof wither , so event shouldn't be cancelled
    }
}
