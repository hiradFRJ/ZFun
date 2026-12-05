package io.github.zentrixfun.zfun.internal.xzavier.storage.controller.attributes;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;

/**
 * Marker interface indicating that a {@link ZentrixFunItem} uses {@link ZentrixFunUniversalData}.
 * <p>When the item is a machine, its block material must support storing data via Persistent Data
 * Containers (PDC) to track UUIDs. Otherwise, the item or machine cannot be linked to universal
 * data.</p>
 *
 * <p>See the Paper documentation for supported PDC materials:
 * <a href="https://jd.papermc.io/paper/1.21/org/bukkit/block/TileState.html">Paper Doc</a></p>
 *
 * @author NoRainCity
 *
 * @see ZentrixFunUniversalData
 * @see ZentrixFunUniversalBlockData
 */
public interface UniversalBlock {}
