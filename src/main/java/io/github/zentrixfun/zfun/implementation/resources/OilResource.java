package io.github.zentrixfun.zfun.implementation.resources;

import io.github.zentrixfun.zfun.api.MinecraftVersion;
import io.github.zentrixfun.zfun.api.geo.GEOResource;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.geo.GEOMiner;
import io.github.zentrixfun.zfun.implementation.items.geo.OilPump;
import io.github.zentrixfun.zfun.utils.biomes.BiomeMap;
import org.bukkit.World.Environment;
import org.bukkit.block.Biome;

/**
 * A {@link GEOResource} which consists of buckets of Oil.
 * It cannot be obtained via a {@link GEOMiner} but instead requires
 * and {@link OilPump}.
 *
 * @author TheBusyBiscuit
 *
 * @see OilPump
 *
 */
class OilResource extends AbstractResource {

    private static final int DEFAULT_OVERWORLD_VALUE = 10;

    private final BiomeMap<Integer> biomes;

    OilResource() {
        super("oil", "Oil", ZentrixFunItems.OIL_BUCKET.item(), 8, false);

        MinecraftVersion version = ZentrixFun.getMinecraftVersion();

        if (version.isAtLeast(MinecraftVersion.MINECRAFT_1_18)) {
            // 1.18+ renamed most biomes
            biomes = getBiomeMap(this, "/biome-maps/oil_v1.18.json");
        } else {
            biomes = getBiomeMap(this, "/biome-maps/oil_v1.16.json");
        }
    }

    @Override
    public int getDefaultSupply(Environment environment, Biome biome) {
        if (environment != Environment.NORMAL) {
            return 0;
        } else {
            return biomes.getOrDefault(biome, DEFAULT_OVERWORLD_VALUE);
        }
    }
}
