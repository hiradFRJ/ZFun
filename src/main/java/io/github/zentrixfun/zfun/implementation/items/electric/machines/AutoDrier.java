package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotHopperable;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link AutoDrier} is an implementation of {@link AContainer} that features recipes
 * related to "drying out" items.
 * It also allows you to convert Rotten Flesh into Leather.
 *
 * @author Linox
 *
 */
public class AutoDrier extends AContainer implements RecipeDisplayItem, NotHopperable {

    private List<ItemStack> recipeList;

    @ParametersAreNonnullByDefault
    public AutoDrier(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        recipeList = new ArrayList<>();
        recipeList.add(new ItemStack(Material.ROTTEN_FLESH));
        recipeList.add(new ItemStack(Material.LEATHER));

        recipeList.add(new ItemStack(Material.WET_SPONGE));
        recipeList.add(new ItemStack(Material.SPONGE));

        recipeList.add(new ItemStack(Material.KELP));
        recipeList.add(new ItemStack(Material.DRIED_KELP));

        recipeList.add(new ItemStack(Material.POTION));
        recipeList.add(new ItemStack(Material.GLASS_BOTTLE));

        recipeList.add(new ItemStack(Material.SPLASH_POTION));
        recipeList.add(new ItemStack(Material.GLASS_BOTTLE));

        recipeList.add(new ItemStack(Material.LINGERING_POTION));
        recipeList.add(new ItemStack(Material.GLASS_BOTTLE));

        recipeList.add(new ItemStack(Material.WATER_BUCKET));
        recipeList.add(new ItemStack(Material.BUCKET));

        recipeList.add(new ItemStack(Material.COOKED_BEEF));
        recipeList.add(ZentrixFunItems.BEEF_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_PORKCHOP));
        recipeList.add(ZentrixFunItems.PORK_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_CHICKEN));
        recipeList.add(ZentrixFunItems.CHICKEN_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_MUTTON));
        recipeList.add(ZentrixFunItems.MUTTON_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_RABBIT));
        recipeList.add(ZentrixFunItems.RABBIT_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_COD));
        recipeList.add(ZentrixFunItems.FISH_JERKY.item());

        recipeList.add(new ItemStack(Material.COOKED_SALMON));
        recipeList.add(ZentrixFunItems.FISH_JERKY.item());

        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_19)) {
            recipeList.add(new ItemStack(Material.MUD));
            recipeList.add(new ItemStack(Material.CLAY));
        }

        for (Material sapling : Tag.SAPLINGS.getValues()) {
            recipeList.add(new ItemStack(sapling));
            recipeList.add(new ItemStack(Material.STICK, 2));
        }

        for (Material leaves : Tag.LEAVES.getValues()) {
            recipeList.add(new ItemStack(leaves));
            recipeList.add(new ItemStack(Material.STICK));
        }

        // Now convert them to machine recipes
        for (int i = 0; i < recipeList.size(); i += 2) {
            registerRecipe(6, recipeList.get(i), recipeList.get(i + 1));
        }
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.FLINT_AND_STEEL);
    }

    @Override
    public List<ItemStack> getDisplayRecipes() {
        return recipeList;
    }

    @Override
    public String getMachineIdentifier() {
        return "AUTO_DRIER";
    }
}
