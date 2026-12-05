package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import org.bukkit.event.Event;
import org.bukkit.event.Listener;

/**
 * A {@link GlobalItemHandler} is a special type of {@link ItemHandler}
 * which is not associated with one particular {@link ZentrixFunItem} but rather
 * exists seperate from them, similar to an {@link Event} {@link Listener}.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemDropHandler
 *
 */
public interface GlobalItemHandler extends ItemHandler {}
