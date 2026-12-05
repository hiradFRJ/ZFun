package io.github.zentrixfun.zfun.implementation.items.gps;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.EnergyNetComponent;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotDiagonallyRotatable;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.core.handlers.BlockPlaceHandler;
import io.github.zentrixfun.zfun.core.networks.energy.EnergyNetComponentType;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.handlers.BlockTicker;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public abstract class GPSTransmitter extends SimpleZentrixFunItem<BlockTicker>
        implements EnergyNetComponent, NotDiagonallyRotatable {

    private final int capacity;

    @ParametersAreNonnullByDefault
    protected GPSTransmitter(
            ItemGroup itemGroup, int tier, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
        this.capacity = 4 << (2 * tier);

        addItemHandler(onPlace(), onBreak());
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Nonnull
    private BlockPlaceHandler onPlace() {
        return new BlockPlaceHandler(false) {

            @Override
            public void onPlayerPlace(BlockPlaceEvent e) {
                StorageCacheUtils.setData(
                        e.getBlock().getLocation(),
                        "owner",
                        e.getPlayer().getUniqueId().toString());
            }
        };
    }

    @Nonnull
    private BlockBreakHandler onBreak() {
        return new BlockBreakHandler(false, false) {

            @Override
            public void onPlayerBreak(BlockBreakEvent e, ItemStack item, List<ItemStack> drops) {
                Location l = e.getBlock().getLocation();
                UUID owner = UUID.fromString(StorageCacheUtils.getData(l, "owner"));
                ZentrixFun.getGPSNetwork().updateTransmitter(l, owner, false);
            }
        };
    }

    public abstract int getMultiplier(int y);

    public abstract int getEnergyConsumption();

    @Override
    public BlockTicker getItemHandler() {
        return new BlockTicker() {

            @Override
            public void tick(Block b, ZentrixFunItem item, ZentrixFunBlockData data) {
                int charge = getCharge(b.getLocation(), data);
                UUID owner = UUID.fromString(data.getData("owner"));

                if (charge >= getEnergyConsumption()) {
                    ZentrixFun.getGPSNetwork().updateTransmitter(b.getLocation(), owner, true);
                    removeCharge(b.getLocation(), getEnergyConsumption());
                } else {
                    ZentrixFun.getGPSNetwork().updateTransmitter(b.getLocation(), owner, false);
                }
            }

            @Override
            public boolean isSynchronized() {
                return false;
            }
        };
    }

    @Override
    public EnergyNetComponentType getEnergyComponentType() {
        return EnergyNetComponentType.CONSUMER;
    }
}
