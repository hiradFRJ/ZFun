package io.github.zentrixfun.zfun.implementation.items.multiblocks.miner;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem.abstractItems.MachineFuel;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link AdvancedIndustrialMiner} is a more advanced version of the {@link IndustrialMiner}.
 * It uses Silk Touch and has a bigger range.
 *
 * @author TheBusyBiscuit
 *
 * @see IndustrialMiner
 * @see MiningTask
 *
 */
public class AdvancedIndustrialMiner extends IndustrialMiner {

    @ParametersAreNonnullByDefault
    public AdvancedIndustrialMiner(ItemGroup itemGroup, ZentrixFunItemStack item) {
        super(itemGroup, item, Material.DIAMOND_BLOCK, true, 5);
    }

    @Override
    protected void registerDefaultFuelTypes() {
        fuelTypes.add(new MachineFuel(48, new ItemStack(Material.LAVA_BUCKET)));
        fuelTypes.add(new MachineFuel(64, ZentrixFunItems.OIL_BUCKET));
        fuelTypes.add(new MachineFuel(128, ZentrixFunItems.FUEL_BUCKET));
    }
}
