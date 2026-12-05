package io.github.zentrixfun.zfun.internal.xzavier.storage.controller;

import lombok.Getter;
import lombok.Setter;

/**
 * Abstract data container for ZentrixFun-specific data.
 * <p>This class stores metadata unique to ZentrixFun, including the ZentrixFun ID and a pending removal flag.</p>
 *
 * @author NoRainCity
 *
 * @see ADataController
 */
public abstract class AZentrixFunDataContainer extends ADataContainer {
    @Getter
    private final String sfId;

    @Setter
    @Getter
    private volatile boolean pendingRemove = false;

    public AZentrixFunDataContainer(String key, String sfId) {
        super(key);
        this.sfId = sfId;
    }

    public AZentrixFunDataContainer(String key, ADataContainer other, String sfId) {
        super(key, other);
        this.sfId = sfId;
    }
}
