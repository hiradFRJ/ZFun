package io.github.zentrixfun.zfun.implementation.items.cargo;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.rotations.NotRotatable;
import io.github.zentrixfun.zfun.core.handlers.BlockUseHandler;
import io.github.zentrixfun.zfun.core.networks.cargo.CargoNet;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link CargoConnectorNode} connects a {@link CargoNode} with a {@link CargoNet}.
 * It has no further functionality.
 *
 * @author TheBusyBiscuit
 *
 * @see CargoNode
 * @see CargoNet
 *
 */
public class CargoConnectorNode extends SimpleZentrixFunItem<BlockUseHandler> implements NotRotatable {

    @ParametersAreNonnullByDefault
    public CargoConnectorNode(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);
    }

    @Override
    public @Nonnull BlockUseHandler getItemHandler() {
        return e -> {
            if (!e.getClickedBlock().isPresent()) {
                return;
            }

            Player p = e.getPlayer();
            Block b = e.getClickedBlock().get();

            if (CargoNet.getNetworkFromLocation(b.getLocation()) != null) {
                ZentrixFun.getLocalization().sendActionbarMessage(p, "machines.CARGO_NODES.connected", false);
            } else {
                ZentrixFun.getLocalization().sendActionbarMessage(p, "machines.CARGO_NODES.not-connected", false);
            }
        };
    }
}
