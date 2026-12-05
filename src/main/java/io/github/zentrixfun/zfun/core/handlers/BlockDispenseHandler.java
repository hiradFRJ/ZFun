package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.implementation.items.blocks.BlockPlacer;
import java.util.Optional;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Dispenser;
import org.bukkit.event.block.BlockDispenseEvent;

/**
 * This {@link ItemHandler} is triggered when the {@link ZentrixFunItem} it was assigned to
 * is a {@link Dispenser} and was triggered.
 *
 * This {@link ItemHandler} is used for the {@link BlockPlacer}.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see BlockPlacer
 *
 */
@FunctionalInterface
public interface BlockDispenseHandler extends ItemHandler {

    @Override
    default Optional<IncompatibleItemHandlerException> validate(ZentrixFunItem item) {
        if (item instanceof NotPlaceable || item.getItem().getType() != Material.DISPENSER) {
            return Optional.of(new IncompatibleItemHandlerException(
                    "Only dispensers that are not marked as 'NotPlaceable' can have a" + " BlockDispenseHandler.",
                    item,
                    this));
        }

        return Optional.empty();
    }

    void onBlockDispense(BlockDispenseEvent e, Dispenser dispenser, Block facedBlock, ZentrixFunItem machine);

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return BlockDispenseHandler.class;
    }
}
