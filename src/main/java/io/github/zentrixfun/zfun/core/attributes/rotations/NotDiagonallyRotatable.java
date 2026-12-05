package io.github.zentrixfun.zfun.core.attributes.rotations;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.ItemAttribute;
import org.bukkit.block.BlockFace;

/**
 * Implement this interface for any {@link ZentrixFunItem} to prevent
 * that {@link ZentrixFunItem} from being rotated to
 * {@link BlockFace}.NORTH_EAST
 * {@link BlockFace}.NORTH_WEST
 * {@link BlockFace}.SOUTH_EAST
 * {@link BlockFace}.SOUTH_WEST
 *
 * @author Ddggdd135
 *
 */
public interface NotDiagonallyRotatable extends ItemAttribute {
    default BlockFace getRotation(double angle) {
        if (-45 < angle && angle <= 45) return BlockFace.SOUTH;
        else if (45 < angle && angle <= 135) return BlockFace.WEST;
        else if (135 <= Math.abs(angle) && Math.abs(angle) <= 180) return BlockFace.NORTH;
        else if (-135 < angle && angle <= -45) return BlockFace.EAST;
        throw new IllegalArgumentException("angle must be number from -180 to 180");
    }
}
