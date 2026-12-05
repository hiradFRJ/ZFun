package io.github.zentrixfun.zfun.internal.xzavier.storage.controller;

import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataScope;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.ScopeKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.util.LocationUtils;
import org.bukkit.Location;

public class LocationKey extends ScopeKey {
    private final Location location;

    public LocationKey(DataScope scope, Location location) {
        super(scope);
        this.location = location;
    }

    @Override
    protected String getKeyStr() {
        return scope + "/" + LocationUtils.getLocKey(location);
    }

    @Override
    public boolean equals(Object obj) {
        return obj == this
                || (obj instanceof LocationKey other
                        && scope == other.scope
                        && location.getWorld()
                                .getName()
                                .equals(other.location.getWorld().getName())
                        && location.getBlockX() == other.location.getBlockX()
                        && location.getBlockY() == other.location.getBlockY()
                        && location.getBlockZ() == other.location.getBlockZ());
    }
}
