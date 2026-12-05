package io.github.zentrixfun.zfun.implementation.items.cargo;

import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.utils.ChestMenuUtils;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class CargoOutputNode extends AbstractCargoNode {

    private static final int[] BORDER = {
        0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26
    };

    @ParametersAreNonnullByDefault
    public CargoOutputNode(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);
    }

    @Override
    public boolean hasItemFilter() {
        return false;
    }

    @Override
    protected void onPlace(BlockPlaceEvent e) {
        // We only require the default values
    }

    @Override
    protected void createBorder(BlockMenuPreset preset) {
        for (int i : BORDER) {
            preset.addItem(
                    i,
                    ItemStackFactory.create(Material.CYAN_STAINED_GLASS_PANE, " "),
                    ChestMenuUtils.getEmptyClickHandler());
        }
    }

    @Override
    protected void updateBlockMenu(BlockMenu menu, Block b) {
        addChannelSelector(b, menu, 12, 13, 14);
    }

    @Override
    protected void markDirty(Location loc) {
        // No need to mark anything as dirty, there is no item filter.
    }
}
