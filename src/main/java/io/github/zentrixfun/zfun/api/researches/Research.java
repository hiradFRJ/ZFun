package io.github.zentrixfun.zfun.api.researches;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import org.apache.commons.lang.Validate;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.internal.norain.VaultIntegration;

import io.github.zentrixfun.zfun.api.events.PlayerPreResearchEvent;
import io.github.zentrixfun.zfun.api.events.ResearchUnlockEvent;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ItemState;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.guide.ZentrixFunGuideImplementation;
import io.github.zentrixfun.zfun.core.services.localization.Language;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.setup.ResearchSetup;

/**
 * Represents a research, which is bound to one
 * {@link ZentrixFunItem} or more and requires XP levels/In-game economy to unlock said item(s).
 *
 * @author TheBusyBiscuit
 * @see ResearchSetup
 * @see ResearchUnlockEvent
 */
public class Research implements Keyed {

    private final NamespacedKey key;
    private final int id;
    private final String name;
    private boolean enabled = true;
    private int levelCost;
    private double currencyCost;

    private final List<ZentrixFunItem> items = new LinkedList<>();

    /**
     * The constructor for a {@link Research}.
     *
     * Create a new research, then bind this research to the ZentrixFun items you want by calling
     * {@link #addItems(ZentrixFunItem...)}. Once you're finished, call {@link #register()}
     * to register it.
     *
     * @param key
     *            A unique identifier for this {@link Research}
     * @param id
     *            old way of identifying researches
     * @param defaultName
     *            The displayed name of this {@link Research}
     * @param levelCost
     *            The Cost in XP levels to unlock this {@link Research}
     * @param currencyCost
     *            The Cost in economy to unlock this {@link Research}
     *
     */
    public Research(
            @Nonnull NamespacedKey key, int id, @Nonnull String defaultName, int levelCost, double currencyCost) {
        Validate.notNull(key, "A NamespacedKey must be provided");
        Validate.notNull(defaultName, "A default name must be specified");

        this.key = key;
        this.id = id;
        this.name = defaultName;
        this.levelCost = levelCost;
        this.currencyCost = currencyCost;
    }

    /**
     * The constructor for a {@link Research}.
     *
     * Create a new research, then bind this research to the ZentrixFun items you want by calling
     * {@link #addItems(ZentrixFunItem...)}. Once you're finished, call {@link #register()}
     * to register it.
     *
     * @param key
     *            A unique identifier for this {@link Research}
     * @param id
     *            old way of identifying researches
     * @param defaultName
     *            The displayed name of this {@link Research}
     * @param defaultCost
     *            The Cost in XP levels to unlock this {@link Research}
     *
     */
    public Research(@Nonnull NamespacedKey key, int id, @Nonnull String defaultName, int defaultCost) {
        Validate.notNull(key, "A NamespacedKey must be provided");
        Validate.notNull(defaultName, "A default name must be specified");

        this.key = key;
        this.id = id;
        this.name = defaultName;
        this.levelCost = defaultCost;
        // By default, we use a fixed rate to convert currency cost from level directly
        this.currencyCost = defaultCost * ZentrixFun.getConfigManager().getResearchCurrencyCostConvertRate();
    }

    @Override
    public @Nonnull NamespacedKey getKey() {
        return key;
    }

    /**
     * This method returns whether this {@link Research} is enabled.
     * {@code false} can mean that this particular {@link Research} was disabled or that
     * researches altogether have been disabled.
     *
     * @return Whether this {@link Research} is enabled or not
     */
    public boolean isEnabled() {
        return ZentrixFun.getConfigManager().isResearchingEnabled() && enabled;
    }

    /**
     * Gets the ID of this {@link Research}.
     * This is the old way of identifying Researches, use a {@link NamespacedKey} in the future.
     *
     * @deprecated Numeric Ids for Researches are deprecated, use {@link #getKey()} for identification instead.
     *
     * @return The ID of this {@link Research}
     */
    @Deprecated
    public int getID() {
        return id;
    }

    /**
     * This method gives you a localized name for this {@link Research}.
     * The name is automatically taken from the currently selected {@link Language} of
     * the specified {@link Player}.
     *
     * @param p
     *            The {@link Player} to translate this name for.
     *
     * @return The localized Name of this {@link Research}.
     */
    public @Nonnull String getName(@Nonnull Player p) {
        String localized = ZentrixFun.getLocalization().getResearchName(p, key);
        return localized != null ? localized : name;
    }

    /**
     * Retrieve the name of this {@link Research} without any localization nor coloring.
     *
     * @return The unlocalized, decolorized name for this {@link Research}
     */
    public @Nonnull String getUnlocalizedName() {
        return ChatColor.stripColor(name);
    }

    /**
     * Gets the cost in XP levels to unlock this {@link Research}.
     * Deprecated, use {@link Research#getLevelCost} instead.
     *
     * @return The cost in XP levels for this {@link Research}
     */
    @Deprecated
    public int getCost() {
        return levelCost;
    }

    /**
     * Gets the cost in XP levels to unlock this {@link Research}.
     *
     * @return The cost in XP levels for this {@link Research}
     */
    public int getLevelCost() {
        return levelCost;
    }

    /**
     * Sets the cost in XP levels to unlock this {@link Research}.
     * Deprecated, use {@link Research#setLevelCost(int)} instead.
     *
     * @param cost The cost in XP levels
     */
    @Deprecated
    public void setCost(int cost) {
        if (levelCost < 0) {
            throw new IllegalArgumentException("Research cost must be zero or greater!");
        }

        levelCost = cost;
    }

    /**
     * Sets the cost in XP levels to unlock this {@link Research}.
     *
     * @param levelCost The cost in XP levels
     */
    public void setLevelCost(int levelCost) {
        if (levelCost < 0) {
            throw new IllegalArgumentException("Research cost must be zero or greater!");
        }

        this.levelCost = levelCost;
    }

    /**
     * Bind the specified {@link ZentrixFunItem ZentrixFunItems} to this {@link Research}.
     *
     * @param items
     *            Instances of {@link ZentrixFunItem} to bind to this {@link Research}
     */
    public void addItems(ZentrixFunItem... items) {
        for (ZentrixFunItem item : items) {
            if (item != null) {
                item.setResearch(this);
            }
        }
    }

    /**
     * Bind the specified ItemStacks to this {@link Research}.
     *
     * @param items
     *            Instances of {@link ItemStack} to bind to this {@link Research}
     *
     * @return The current instance of {@link Research}
     */
    @Nonnull
    public Research addItems(ItemStack... items) {
        for (ItemStack item : items) {
            ZentrixFunItem sfItem = ZentrixFunItem.getByItem(item);

            if (sfItem != null) {
                sfItem.setResearch(this);
            }
        }

        return this;
    }

    /**
     * Lists every {@link ZentrixFunItem} that is bound to this {@link Research}.
     *
     * @return The ZentrixFun items bound to this {@link Research}.
     */
    @Nonnull
    public List<ZentrixFunItem> getAffectedItems() {
        return items;
    }

    /**
     * This method checks whether there is at least one enabled {@link ZentrixFunItem}
     * included in this {@link Research}.
     *
     * @return whether there is at least one enabled {@link ZentrixFunItem}
     * included in this {@link Research}.
     */
    public boolean hasEnabledItems() {
        for (ZentrixFunItem item : items) {
            if (item.getState() == ItemState.ENABLED) {
                return true;
            }
        }
        return false;
    }

    /**
     * Handle what to do when a {@link Player} clicks on an un-researched item in
     * a {@link ZentrixFunGuideImplementation}.
     *
     * @param guide
     *            The {@link ZentrixFunGuideImplementation} used.
     * @param player
     *            The {@link Player} who clicked on the item.
     * @param profile
     *            The {@link PlayerProfile} of that {@link Player}.
     * @param sfItem
     *            The {@link ZentrixFunItem} on which the {@link Player} clicked.
     * @param itemGroup
     *            The {@link ItemGroup} where the {@link Player} was.
     * @param page
     *            The page number of where the {@link Player} was in the {@link ItemGroup};
     *
     */
    @ParametersAreNonnullByDefault
    public void unlockFromGuide(
            ZentrixFunGuideImplementation guide,
            Player player,
            PlayerProfile profile,
            ZentrixFunItem sfItem,
            ItemGroup itemGroup,
            int page) {
        if (!ZentrixFun.getRegistry().getCurrentlyResearchingPlayers().contains(player.getUniqueId())) {
            if (profile.hasUnlocked(this)) {
                guide.openItemGroup(profile, itemGroup, page);
            } else {
                PlayerPreResearchEvent event = new PlayerPreResearchEvent(player, this, sfItem);
                Bukkit.getPluginManager().callEvent(event);

                if (!event.isCancelled()) {
                    if (this.canUnlock(player)) {
                        guide.unlockItem(player, sfItem, pl -> guide.openItemGroup(profile, itemGroup, page));
                    } else {
                        ZentrixFun.getLocalization().sendMessage(player, "messages.not-enough-xp", true);
                    }
                }
            }
        }
    }

    /**
     * Checks if the {@link Player} can unlock this {@link Research}.
    * <p>
    * Customized to support Vault integration.
     *
     * @param p The {@link Player} to check
     * @return Whether that {@link Player} can unlock this {@link Research}
     */
    public boolean canUnlock(@Nonnull Player p) {
        if (!isEnabled()) {
            return true;
        }

        boolean canUnlock;

        if (VaultIntegration.isEnabled()) {
            canUnlock = VaultIntegration.getPlayerBalance(p) >= currencyCost;
        } else {
            canUnlock = p.getLevel() >= levelCost;
        }

        boolean creativeResearch = p.getGameMode() == GameMode.CREATIVE
                && ZentrixFun.getConfigManager().isFreeCreativeResearchingEnabled();

        return creativeResearch || canUnlock;
    }

    /**
     * This unlocks this {@link Research} for the given {@link Player} without any form of callback.
     *
     * @param p
     *            The {@link Player} who should unlock this {@link Research}
     * @param instant
     *            Whether to unlock it instantly
     */
    public void unlock(@Nonnull Player p, boolean instant) {
        unlock(p, instant, null);
    }

    /**
     * Unlocks this {@link Research} for the specified {@link Player}.
     *
     * @param p
     *            The {@link Player} for which to unlock this {@link Research}
     * @param isInstant
     *            Whether to unlock this {@link Research} instantly
     * @param callback
     *            A callback which will be run when the {@link Research} animation completed
     */
    public void unlock(@Nonnull Player p, boolean isInstant, @Nullable Consumer<Player> callback) {
        PlayerProfile.get(p, new PlayerResearchTask(this, isInstant, callback));
    }

    /**
     * This unlocks this {@link Research} for the given {@link Player} without any form of callback.
     *
     * @param p
     *            The {@link Player} who should unlock this {@link Research}
     * @param instant
     *            Whether to unlock it instantly
     * @param launchFireworks
     *            Whether fireworks should be launched or not
     * @param notifyUnlocked
     *            Whether notify the player about unlocking the {@link Research}
     */
    public void unlock(@Nonnull Player p, boolean instant, boolean launchFireworks, boolean notifyUnlocked) {
        unlock(p, instant, null, launchFireworks, notifyUnlocked);
    }

    /**
     * Unlocks this {@link Research} for the specified {@link Player}.
     *
     * @param p
     *            The {@link Player} for which to unlock this {@link Research}
     * @param isInstant
     *            Whether to unlock this {@link Research} instantly
     * @param callback
     *            A callback which will be run when the {@link Research} animation completed
     * @param launchFireworks
     *            Whether fireworks should be launched or not
     * @param notifyUnlocked
     *            Whether notify the player about unlocking the {@link Research}
     */
    public void unlock(
        @Nonnull Player p,
        boolean isInstant,
        @Nullable Consumer<Player> callback,
        boolean launchFireworks,
        boolean notifyUnlocked
    ) {
        PlayerProfile.get(p, new PlayerResearchTask(this, isInstant, callback, launchFireworks, notifyUnlocked));
    }

    /**
     * Registers this {@link Research}.
     */
    public void register() {
        ZentrixFun.getResearchCfg().setDefaultValue("enable-researching", true);
        String path = key.getNamespace() + '.' + key.getKey();

        if (ZentrixFun.getResearchCfg().contains(path + ".enabled")
                && !ZentrixFun.getResearchCfg().getBoolean(path + ".enabled")) {
            for (ZentrixFunItem item : new ArrayList<>(items)) {
                if (item != null) {
                    item.setResearch(null);
                }
            }

            enabled = false;
            return;
        }

        ZentrixFun.getResearchCfg().setDefaultValue(path + ".cost", getLevelCost());
        ZentrixFun.getResearchCfg().setDefaultValue(path + ".currency-cost", getCurrencyCost());
        ZentrixFun.getResearchCfg().setDefaultValue(path + ".enabled", true);

        setLevelCost(ZentrixFun.getResearchCfg().getInt(path + ".cost"));

        if (ZentrixFun.getConfigManager().isResearchAutoConvert()) {
            setCurrencyCost(getLevelCost() * ZentrixFun.getConfigManager().getResearchCurrencyCostConvertRate());
        } else {
            setCurrencyCost(ZentrixFun.getResearchCfg().getInt(path + ".currency-cost"));
        }
        enabled = true;

        ZentrixFun.getRegistry().getResearches().add(this);
    }

    /**
     * Unregisters this {@link Research}.
     */
    public void disable() {
        enabled = false;
        for (ZentrixFunItem item : new ArrayList<>(items)) {
            if (item != null) {
                item.setResearch(null);
            }
        }
        ZentrixFun.getRegistry().getResearches().remove(this);
    }

    /**
     * Attempts to get a {@link Research} with the given {@link NamespacedKey}.
     *
     * @param key the {@link NamespacedKey} of the {@link Research} you are looking for
     * @return An {@link Optional} with or without the found {@link Research}
     */
    @Nonnull
    public static Optional<Research> getResearch(@Nullable NamespacedKey key) {
        if (key == null) {
            return Optional.empty();
        }

        for (Research research : ZentrixFun.getRegistry().getResearches()) {
            if (research.getKey().equals(key)) {
                return Optional.of(research);
            }
        }

        return Optional.empty();
    }

    @Deprecated
    public static Optional<Research> getResearchByID(@Nonnull Integer oldID) {
        if (oldID == null) {
            return Optional.empty();
        }

        return ZentrixFun.getRegistry().getResearches().parallelStream()
                .filter(r -> r.id == oldID)
                .findFirst();
    }

    @Override
    public String toString() {
        return "Research (" + getKey() + ')';
    }

    public double getCurrencyCost() {
        return currencyCost;
    }

    public void setCurrencyCost(double currencyCost) {
        this.currencyCost = currencyCost;
    }
}
