package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import org.bukkit.block.Block;
import org.bukkit.event.block.BlockPlaceEvent;

/**
 * Implement this interface for any {@link ZentrixFunItem} to prevent
 * that {@link ZentrixFunItem} from being placed.
 *
 * <b>Important</b>: This will not cancel any {@link BlockPlaceEvent}.
 * It will simply prevent ZentrixFun from ever registering this {@link ZentrixFunItem}
 * as a placed {@link Block}.
 *
 * @author TheBusyBiscuit
 *
 */
public interface NotPlaceable extends ItemAttribute {}
