package io.github.zentrixfun.zfun.core;

import io.github.bakedlibs.dough.collections.KeyMap;
import io.github.zentrixfun.zfun.api.geo.GEOResource;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.api.researches.Research;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuide;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideImplementation;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideMode;
import io.github.zentrixfun.zfun.core.multiblocks.MultiBlock;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.guide.CheatSheetZentrixFunGuide;
import io.github.zentrixfun.zfun.implementation.guide.SurvivalZentrixFunGuide;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.BlockInfoConfig;
import io.github.zentrixfun.zfun.internal.mrcookieslime.api.inventory.BlockMenuPreset;
import org.apache.commons.lang.Validate;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Piglin;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This class houses a lot of instances of {@link Map} and {@link List} that hold
 * various mappings and collections related to {@link ZentrixFunItem}.
 *
 * @author TheBusyBiscuit
 *
 */
public final class ZentrixFunRegistry {

    private final Map<String, ZentrixFunItem> zentrixfunIds = new HashMap<>();
    private final List<ZentrixFunItem> zentrixfunItems = new ArrayList<>();
    private final List<ZentrixFunItem> enabledItems = new ArrayList<>();

    private final List<ItemGroup> categories = new ArrayList<>();
    private final List<MultiBlock> multiblocks = new LinkedList<>();

    private final List<Research> researches = new LinkedList<>();
    private final List<String> researchRanks = new ArrayList<>();
    private final Set<UUID> researchingPlayers = Collections.synchronizedSet(new HashSet<>());

    private final Set<String> tickers = new HashSet<>();
    private final Set<ZentrixFunItem> radioactive = new HashSet<>();
    private final Set<ItemStack> barterDrops = new HashSet<>();

    private NamespacedKey soulboundKey;
    private NamespacedKey itemChargeKey;
    private NamespacedKey guideKey;

    private final KeyMap<GEOResource> geoResources = new KeyMap<>();

    private final Map<UUID, PlayerProfile> profiles = new ConcurrentHashMap<>();
    private final Map<String, BlockInfoConfig> chunks = new HashMap<>();
    private final Map<ZentrixFunGuideMode, ZentrixFunGuideImplementation> guides = new EnumMap<>(ZentrixFunGuideMode.class);
    private final Map<EntityType, Set<ItemStack>> mobDrops = new EnumMap<>(EntityType.class);

    private final Map<String, BlockMenuPreset> blockMenuPresets = new HashMap<>();

    private final Map<Class<? extends ItemHandler>, Set<ItemHandler>> globalItemHandlers = new HashMap<>();

    public void load(@Nonnull ZentrixFun plugin) {
        Validate.notNull(plugin, "The Plugin cannot be null!");

        soulboundKey = new NamespacedKey(plugin, "soulbound");
        itemChargeKey = new NamespacedKey(plugin, "item_charge");
        guideKey = new NamespacedKey(plugin, "zentrixfun_guide_mode");

        guides.put(ZentrixFunGuideMode.SURVIVAL_MODE, new SurvivalZentrixFunGuide());
        guides.put(ZentrixFunGuideMode.CHEAT_MODE, new CheatSheetZentrixFunGuide());

        var cfg = ZentrixFun.getConfigManager().getPluginConfig();
        researchRanks.addAll(cfg.getStringList("research-ranks"));
    }

    /**
     * This returns a {@link List} containing every enabled {@link ItemGroup}.
     *
     * @return {@link List} containing every enabled {@link ItemGroup}
     */
    @Nonnull
    public List<ItemGroup> getAllItemGroups() {
        return categories;
    }

    /**
     * This {@link List} contains every {@link ZentrixFunItem}, even disabled items.
     *
     * @return A {@link List} containing every {@link ZentrixFunItem}
     */
    public @Nonnull List<ZentrixFunItem> getAllZentrixFunItems() {
        return zentrixfunItems;
    }

    /**
     * This {@link List} contains every disabled {@link ZentrixFunItem}.
     *
     * @return A {@link List} containing every disabled{@link ZentrixFunItem}
     */
    public @Nonnull List<ZentrixFunItem> getDisabledZentrixFunItems() {
        List<ZentrixFunItem> allItems = new ArrayList<>(getAllZentrixFunItems());
        return new ArrayList<>(
                allItems.stream().filter(ZentrixFunItem::isDisabled).toList());
    }

    /**
     * This {@link List} contains every <strong>enabled</strong> {@link ZentrixFunItem}.
     *
     * @return A {@link List} containing every enabled {@link ZentrixFunItem}
     */
    @Nonnull
    public List<ZentrixFunItem> getEnabledZentrixFunItems() {
        return enabledItems;
    }

    /**
     * This returns a {@link List} containing every enabled {@link Research}.
     *
     * @return A {@link List} containing every enabled {@link Research}
     */
    @Nonnull
    public List<Research> getResearches() {
        return researches;
    }

    /**
     * This method returns a {@link Set} containing the {@link UUID} of every
     * {@link Player} who is currently unlocking a {@link Research}.
     *
     * @return A {@link Set} holding the {@link UUID} from every {@link Player}
     *         who is currently unlocking a {@link Research}
     */
    @Nonnull
    public Set<UUID> getCurrentlyResearchingPlayers() {
        return researchingPlayers;
    }

    @Nonnull
    public List<String> getResearchRanks() {
        return researchRanks;
    }

    /**
     * This method returns a {@link List} of every enabled {@link MultiBlock}.
     *
     * @return A {@link List} containing every enabled {@link MultiBlock}
     */
    @Nonnull
    public List<MultiBlock> getMultiBlocks() {
        return multiblocks;
    }

    /**
     * This returns the corresponding {@link ZentrixFunGuideImplementation} for a certain
     * {@link ZentrixFunGuideMode}.
     * <p>
     * This mainly only exists for internal purposes, if you want to open a certain section
     * using the {@link ZentrixFunGuide}, then please use the static methods provided in the
     * {@link ZentrixFunGuide} class.
     *
     * @param mode
     *            The {@link ZentrixFunGuideMode}
     *
     * @return The corresponding {@link ZentrixFunGuideImplementation}
     */
    @Nonnull
    public ZentrixFunGuideImplementation getZentrixFunGuide(@Nonnull ZentrixFunGuideMode mode) {
        Validate.notNull(mode, "The Guide mode cannot be null");

        ZentrixFunGuideImplementation guide = guides.get(mode);

        if (guide == null) {
            throw new IllegalStateException("ZentrixFun Guide '" + mode + "' has no registered implementation.");
        }

        return guide;
    }

    /**
     * This returns a {@link Map} connecting the {@link EntityType} with a {@link Set}
     * of {@link ItemStack ItemStacks} which would be dropped when an {@link Entity} of that type was killed.
     *
     * @return The {@link Map} of custom mob drops
     */
    @Nonnull
    public Map<EntityType, Set<ItemStack>> getMobDrops() {
        return mobDrops;
    }

    /**
     * This returns a {@link Set} of {@link ItemStack ItemStacks} which can be obtained by bartering
     * with {@link Piglin Piglins}.
     *
     * @return A {@link Set} of bartering drops
     */
    @Nonnull
    public Set<ItemStack> getBarteringDrops() {
        return barterDrops;
    }

    @Nonnull
    public Set<ZentrixFunItem> getRadioactiveItems() {
        return radioactive;
    }

    @Nonnull
    public Set<String> getTickerBlocks() {
        return tickers;
    }

    @Nonnull
    public Map<String, ZentrixFunItem> getZentrixFunItemIds() {
        return zentrixfunIds;
    }

    @Nonnull
    public Map<String, BlockMenuPreset> getMenuPresets() {
        return blockMenuPresets;
    }

    @Nonnull
    public Map<UUID, PlayerProfile> getPlayerProfiles() {
        return profiles;
    }

    @Nonnull
    public Map<Class<? extends ItemHandler>, Set<ItemHandler>> getGlobalItemHandlers() {
        return globalItemHandlers;
    }

    @Nonnull
    public Set<ItemHandler> getGlobalItemHandlers(@Nonnull Class<? extends ItemHandler> identifier) {
        Validate.notNull(identifier, "The identifier for an ItemHandler cannot be null!");

        return globalItemHandlers.computeIfAbsent(identifier, c -> new HashSet<>());
    }

    @Nonnull
    public Map<String, BlockInfoConfig> getChunks() {
        return chunks;
    }

    @Nonnull
    public KeyMap<GEOResource> getGEOResources() {
        return geoResources;
    }

    @Nonnull
    public NamespacedKey getSoulboundDataKey() {
        return soulboundKey;
    }

    @Nonnull
    public NamespacedKey getItemChargeDataKey() {
        return itemChargeKey;
    }

    @Nonnull
    public NamespacedKey getGuideDataKey() {
        return guideKey;
    }

    @Deprecated
    public boolean isFreeCreativeResearchingEnabled() {
        return ZentrixFun.getConfigManager().isFreeCreativeResearchingEnabled();
    }
}
