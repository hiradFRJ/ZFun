package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.multiblocks.MultiBlock;
import io.github.zentrixfun.zfun.core.multiblocks.MultiBlockMachine;
import java.util.Optional;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

/**
 * This {@link ItemHandler} is called whenever a {@link Player} interacts with
 * this {@link MultiBlock}.
 * Note that this {@link MultiBlockInteractionHandler} should be assigned to
 * a class that inherits from {@link MultiBlockMachine}.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see MultiBlock
 * @see MultiBlockMachine
 *
 */
@FunctionalInterface
public interface MultiBlockInteractionHandler extends ItemHandler {

    boolean onInteract(Player p, MultiBlock mb, Block b);

    @Override
    default Optional<IncompatibleItemHandlerException> validate(ZentrixFunItem item) {
        if (!(item instanceof MultiBlockMachine)) {
            return Optional.of(new IncompatibleItemHandlerException(
                    "Only classes inheriting 'MultiBlockMachine' can have a MultiBlockInteractionHandler", item, this));
        }

        return Optional.empty();
    }

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return MultiBlockInteractionHandler.class;
    }
}
