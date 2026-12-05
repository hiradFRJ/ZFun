package io.github.zentrixfun.zfun.internal.xzavier.storage.common;

/**
 * {@link DataType} represents the category used by the ZentrixFun database controller
 * to distinguish between the different data storage types.
 */
public enum DataType {
    /**
     * Player profile data, typically including research progress, backpack contents,
     * and other player-related information.
     */
    PLAYER_PROFILE,

    /**
     * ZentrixFun block data
     */
    BLOCK_STORAGE
}
