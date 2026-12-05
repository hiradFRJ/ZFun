package io.github.zentrixfun.zfun.implementation.items.electric.machines.accelerators;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.bakedlibs.dough.items.ItemStackFactory;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNetComponentType;
import io.github.zentrixfun.zfun.implementation.handlers.SimpleBlockBreakHandler;
import io.github.zentrixfun.zfun.utils.ChestMenuUtils;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.interfaces.InventoryBlock;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.handlers.BlockTicker;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenu;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

/**
 * Abstract base class for growth accelerators.
 */
public abstract class AbstractGrowthAccelerator extends ZentrixFunItem implements InventoryBlock, EnergyNetComponent {

    /**
     * The border slots for the menu layout.
     */
    private static final int[] BORDER = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26};

    /**
     * Constructs a new AbstractGrowthAccelerator.
     *
     * @param itemGroup   The item group this item belongs to
     * @param item        The item stack for this growth accelerator
     * @param recipeType  The recipe type used to craft this item
     * @param recipe      The recipe to craft this item
     */
    @ParametersAreNonnullByDefault
    protected AbstractGrowthAccelerator(
            ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemHandler(onBreak());
        createPreset(this, this::constructMenu);
    }

    @Nonnull
    private BlockBreakHandler onBreak() {
        return new SimpleBlockBreakHandler() {

            @Override
            public void onBlockBreak(Block b) {
                BlockMenu inv = StorageCacheUtils.getMenu(b.getLocation());

                if (inv != null) {
                    inv.dropItems(b.getLocation(), getInputSlots());
                }
            }
        };
    }

    private void constructMenu(BlockMenuPreset preset) {
        for (int i : BORDER) {
            preset.addItem(
                    i,
                    ItemStackFactory.create(Material.CYAN_STAINED_GLASS_PANE, " "),
                    ChestMenuUtils.getEmptyClickHandler());
        }
    }

    @Override
    public EnergyNetComponentType getEnergyComponentType() {
        return EnergyNetComponentType.CONSUMER;
    }

    @Override
    public int[] getInputSlots() {
        return new int[] {10, 11, 12, 13, 14, 15, 16};
    }

    @Override
    public int[] getOutputSlots() {
        return new int[0];
    }

    @Override
    public void preRegister() {
        super.preRegister();
        addItemHandler(new BlockTicker() {

            @Override
            public void tick(Block b, ZentrixFunItem zf, ZentrixFunBlockData data) {
                AbstractGrowthAccelerator.this.tick(b);
            }

            @Override
            public boolean isSynchronized() {
                return true;
            }
        });
    }

    protected abstract void tick(Block b);
}
