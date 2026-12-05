package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;

/**
 * This {@link ItemHandler} is triggered when the {@link ZentrixFunItem} it was assigned to
 * is right-clicked.
 *
 * @author TheBusyBiscuit
 * @see ItemHandler
 * @see SimpleZentrixFunItem
 */
@FunctionalInterface
public interface ItemUseHandler extends ItemHandler {

    void onRightClick(PlayerRightClickEvent e);

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return ItemUseHandler.class;
    }
}
