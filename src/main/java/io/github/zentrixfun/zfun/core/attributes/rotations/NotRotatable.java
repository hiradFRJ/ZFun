package io.github.zentrixfun.zfun.core.attributes.rotations;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.ItemAttribute;
import org.bukkit.block.BlockFace;

/**
 * Implement this interface for any {@link ZentrixFunItem} to prevent
 * that {@link ZentrixFunItem} from being rotated.
 *
 * @author Ddggdd135
 *
 */
public interface NotRotatable extends ItemAttribute {
    default BlockFace getRotation() {
        return BlockFace.NORTH;
    }
}
