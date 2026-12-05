package io.github.zentrixfun.zfun.implementation.items.electric.machines;

import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.RecipeDisplayItem;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotDiagonallyRotatable;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.AContainer;

/**
 * The {@link ElectricPress} is a pretty simple electrical machine.
 * It allows you to compact items into their block variant, e.g. 9 diamonds into a diamond block.
 *
 * @author TheBusyBiscuit
 *
 */
public class ElectricPress extends AContainer implements RecipeDisplayItem, NotDiagonallyRotatable {

    @ParametersAreNonnullByDefault
    public ElectricPress(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    protected void registerDefaultRecipes() {
        addRecipe(4, new ZentrixFunItemStack(ZentrixFunItems.STONE_CHUNK, 3).item(), new ItemStack(Material.COBBLESTONE));
        addRecipe(4, new ItemStack(Material.FLINT, 6), new ItemStack(Material.COBBLESTONE));
        addRecipe(5, new ItemStack(Material.GLASS), new ItemStack(Material.GLASS_PANE, 3));
        addRecipe(4, new ItemStack(Material.SNOWBALL, 4), new ItemStack(Material.SNOW_BLOCK));
        addRecipe(4, new ItemStack(Material.MAGMA_CREAM, 4), new ItemStack(Material.MAGMA_BLOCK));
        addRecipe(4, new ItemStack(Material.SLIME_BALL, 9), new ItemStack(Material.SLIME_BLOCK));

        addRecipe(3, new ItemStack(Material.DRIED_KELP, 9), new ItemStack(Material.DRIED_KELP_BLOCK));
        addRecipe(3, new ItemStack(Material.BONE_MEAL, 9), new ItemStack(Material.BONE_BLOCK));
        addRecipe(3, new ItemStack(Material.CLAY_BALL, 4), new ItemStack(Material.CLAY));
        addRecipe(3, new ItemStack(Material.BRICK, 4), new ItemStack(Material.BRICKS));

        addRecipe(6, ZentrixFunItems.COPPER_INGOT.item(), ItemStackFactory.create(ZentrixFunItems.COPPER_WIRE.item(), 3));
        addRecipe(16, new ZentrixFunItemStack(ZentrixFunItems.STEEL_INGOT, 8), ZentrixFunItems.STEEL_PLATE);
        addRecipe(18, new ZentrixFunItemStack(ZentrixFunItems.REINFORCED_ALLOY_INGOT, 8), ZentrixFunItems.REINFORCED_PLATE);

        addRecipe(8, new ItemStack(Material.NETHER_WART), ItemStackFactory.create(ZentrixFunItems.MAGIC_LUMP_1.item(), 2));
        addRecipe(10, new ZentrixFunItemStack(ZentrixFunItems.MAGIC_LUMP_1, 4), ZentrixFunItems.MAGIC_LUMP_2);
        addRecipe(12, new ZentrixFunItemStack(ZentrixFunItems.MAGIC_LUMP_2, 4), ZentrixFunItems.MAGIC_LUMP_3);

        addRecipe(10, new ItemStack(Material.ENDER_EYE), ItemStackFactory.create(ZentrixFunItems.ENDER_LUMP_1.item(), 2));
        addRecipe(12, new ZentrixFunItemStack(ZentrixFunItems.ENDER_LUMP_1, 4), ZentrixFunItems.ENDER_LUMP_2);
        addRecipe(14, new ZentrixFunItemStack(ZentrixFunItems.ENDER_LUMP_2, 4), ZentrixFunItems.ENDER_LUMP_3);

        addRecipe(18, new ZentrixFunItemStack(ZentrixFunItems.TINY_URANIUM, 9), ZentrixFunItems.SMALL_URANIUM);
        addRecipe(24, new ZentrixFunItemStack(ZentrixFunItems.SMALL_URANIUM, 4), ZentrixFunItems.URANIUM);

        addRecipe(4, new ItemStack(Material.QUARTZ, 4), new ItemStack(Material.QUARTZ_BLOCK));
        addRecipe(4, new ItemStack(Material.IRON_NUGGET, 9), new ItemStack(Material.IRON_INGOT));
        addRecipe(4, new ItemStack(Material.GOLD_NUGGET, 9), new ItemStack(Material.GOLD_INGOT));
        addRecipe(4, new ItemStack(Material.COAL, 9), new ItemStack(Material.COAL_BLOCK));
        addRecipe(4, new ItemStack(Material.SAND, 4), new ItemStack(Material.SANDSTONE));
        addRecipe(4, new ItemStack(Material.RED_SAND, 4), new ItemStack(Material.RED_SANDSTONE));

        addRecipe(5, new ItemStack(Material.IRON_INGOT, 9), new ItemStack(Material.IRON_BLOCK));
        addRecipe(5, new ItemStack(Material.GOLD_INGOT, 9), new ItemStack(Material.GOLD_BLOCK));

        addRecipe(6, new ItemStack(Material.REDSTONE, 9), new ItemStack(Material.REDSTONE_BLOCK));
        addRecipe(6, new ItemStack(Material.LAPIS_LAZULI, 9), new ItemStack(Material.LAPIS_BLOCK));

        addRecipe(8, new ItemStack(Material.EMERALD, 9), new ItemStack(Material.EMERALD_BLOCK));
        addRecipe(8, new ItemStack(Material.DIAMOND, 9), new ItemStack(Material.DIAMOND_BLOCK));

        addRecipe(16, new ItemStack(Material.NETHERITE_INGOT, 9), new ItemStack(Material.NETHERITE_BLOCK));

        if (ZentrixFun.getMinecraftVersion().isAtLeast(MinecraftVersion.MINECRAFT_1_17)) {
            addRecipe(4, new ItemStack(Material.AMETHYST_SHARD, 4), new ItemStack(Material.AMETHYST_BLOCK));

            addRecipe(5, new ItemStack(Material.COPPER_INGOT, 9), new ItemStack(Material.COPPER_BLOCK));
            addRecipe(5, new ItemStack(Material.RAW_IRON, 9), new ItemStack(Material.RAW_IRON_BLOCK));
            addRecipe(5, new ItemStack(Material.RAW_GOLD, 9), new ItemStack(Material.RAW_GOLD_BLOCK));
            addRecipe(5, new ItemStack(Material.RAW_COPPER, 9), new ItemStack(Material.RAW_COPPER_BLOCK));
        }
    }

    @ParametersAreNonnullByDefault
    private void addRecipe(int seconds, ItemStack input, ItemStack output) {
        registerRecipe(seconds, new ItemStack[] { input }, new ItemStack[] { output });
    }

    @ParametersAreNonnullByDefault
    private void addRecipe(int seconds, ZentrixFunItemStack sfItem1, ZentrixFunItemStack sfItem2) {
        registerRecipe(seconds, sfItem1.item(), sfItem2.item());
    }

    @Override
    public ItemStack getProgressBar() {
        return new ItemStack(Material.IRON_HOE);
    }

    @Override
    public String getMachineIdentifier() {
        return "ELECTRIC_PRESS";
    }
}
