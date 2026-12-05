package io.github.zentrixfun.zfun.implementation.resources;

import io.github.zentrixfun.zfun.api.geo.GEOResource;

/**
 * This static setup class is used to register all default instances of
 * {@link GEOResource} that ZentrixFun includes out of the box.
 *
 * @author TheBusyBiscuit
 */
public final class GEOResourcesSetup {

    private GEOResourcesSetup() {}

    public static void setup() {
        new OilResource().register();
        new NetherIceResource().register();
        new UraniumResource().register();
        new SaltResource().register();
    }
}
