package io.github.zentrixfun.zfun.implementation.items.cargo;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.StorageCacheUtils;
import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.HologramOwner;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotRotatable;
import io.github.zentrixfun.zfun.core.handlers.BlockBreakHandler;
import io.github.zentrixfun.zfun.core.handlers.BlockUseHandler;
import io.github.zentrixfun.zfun.core.networks.cargo.CargoNet;
import io.github.zentrixfun.zfun.implementation.handlers.SimpleBlockBreakHandler;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.handlers.BlockTicker;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class CargoManager extends ZentrixFunItem implements HologramOwner, NotRotatable {

    @ParametersAreNonnullByDefault
    public CargoManager(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        addItemHandler(onBreak());
    }

    @Nonnull
    private BlockBreakHandler onBreak() {
        return new SimpleBlockBreakHandler() {

            @Override
            public void onBlockBreak(@Nonnull Block b) {
                removeHologram(b);
            }
        };
    }

    @Override
    public void preRegister() {
        addItemHandler(
                new BlockTicker() {

                    @Override
                    public void tick(Block b, ZentrixFunItem item, ZentrixFunBlockData data) {
                        CargoNet.getNetworkFromLocationOrCreate(b.getLocation()).tick(b, data);
                    }

                    @Override
                    public boolean isSynchronized() {
                        return false;
                    }
                },
                new BlockUseHandler() {

                    @Override
                    public void onRightClick(PlayerRightClickEvent e) {
                        Optional<Block> block = e.getClickedBlock();

                        if (block.isPresent()) {
                            Player p = e.getPlayer();
                            Block b = block.get();

                            var blockData = StorageCacheUtils.getBlock(b.getLocation());
                            if (blockData.getData("visualizer") == null) {
                                blockData.setData("visualizer", "disabled");
                                p.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cCargo Net Visualizer: " + "&4\u2718"));
                            } else {
                                blockData.removeData("visualizer");
                                p.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cCargo Net Visualizer: " + "&2\u2714"));
                            }
                        }
                    }
                });
    }
}
