package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.multiblocks.OreWasher;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineRecipe;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;

/**
 * The {@link ElectricDustWasher} serves as an electrical {@link OreWasher}.
 *
 * @author TheBusyBiscuit
 *
 * @see OreWasher
 *
 */
public class ElectricDustWasher extends AContainer {

    private final OreWasher oreWasher = ZentrixFunItems.ORE_WASHER.getItem(OreWasher.class);
    private final boolean legacyMode;

    @ParametersAreNonnullByDefault
    public ElectricDustWasher(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        legacyMode = ZentrixFun.getCfg().getBoolean("options.legacy-dust-washer");
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.GOLDEN_SHOVEL);
    }

    @Override
    protected MachineRecipe findNextRecipe(BlockMenu menu) {
        for (int slot : getInputSlots()) {
            ItemStack input = menu.getItemInSlot(slot);
            MachineRecipe recipe = null;
            if (ZentrixFunUtils.isItemSimilar(input, ZentrixFunItems.SIFTED_ORE.item(), true, false)) {
                if (!legacyMode && !hasFreeSlot(menu)) {
                    return null;
                }

                recipe = new MachineRecipe(4 / getSpeed(), new ItemStack[] { ZentrixFunItems.SIFTED_ORE.item() }, new ItemStack[] { oreWasher.getRandomDust() });

                if (!legacyMode || menu.fits(recipe.getOutput()[0], getOutputSlots())) {
                    menu.consumeItem(slot);
                    return recipe;
                }
            } else if (ZentrixFunUtils.isItemSimilar(input, ZentrixFunItems.PULVERIZED_ORE.item(), true)) {
                recipe = new MachineRecipe(4 / getSpeed(), new ItemStack[] { ZentrixFunItems.PULVERIZED_ORE.item() }, new ItemStack[] { ZentrixFunItems.PURE_ORE_CLUSTER.item() });
            } else if (ZentrixFunUtils.isItemSimilar(input, new ItemStack(Material.SAND), true)) {
                recipe = new MachineRecipe(4 / getSpeed(), new ItemStack[] { new ItemStack(Material.SAND) }, new ItemStack[] { ZentrixFunItems.SALT.item() });
            }

            if (recipe != null && menu.fits(recipe.getOutput()[0], getOutputSlots())) {
                menu.consumeItem(slot);
                return recipe;
            }
        }

        return null;
    }

    private boolean hasFreeSlot(BlockMenu menu) {
        for (int slot : getOutputSlots()) {
            ItemStack item = menu.getItemInSlot(slot);

            if (item == null || item.getType() == Material.AIR) {
                return true;
            }
        }

        return false;
    }

    @Override
    public @Nonnull String getMachineIdentifier() {
        return "ELECTRIC_DUST_WASHER";
    }

}
