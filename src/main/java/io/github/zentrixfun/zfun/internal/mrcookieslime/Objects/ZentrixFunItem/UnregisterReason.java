package io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunItem;

import io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunBlockHandler;

/**
 * Defines how a block handled by ZentrixFun is being unregistered.
 * <p>
 * It is notably used by
 * {@link io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.ZentrixFunBlockHandler#onBreak(org.bukkit.entity.Player, org.bukkit.block.Block, ZentrixFunItem, UnregisterReason)}.
 *
 * @author TheBusyBiscuit
 *
 * @deprecated This enum is no longer needed
 *
 * @see ZentrixFunBlockHandler
 */
@Deprecated
public enum UnregisterReason {

    /**
     * An explosion destroys the block.
     */
    EXPLODE,

    /**
     * A player breaks the block.
     */
    PLAYER_BREAK,

    /**
     * An android miner breaks the block.
     */
    ANDROID_DIG
}
