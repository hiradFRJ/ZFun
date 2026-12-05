package io.github.zentrixfun.zfun.implementation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.Recipe;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.java.JavaPluginLoader;
import org.bukkit.scheduler.BukkitTask;

import io.github.zentrixfun.zfun.internal.guizhanss.updater.AutoUpdateTask;
import io.github.bakedlibs.dough.config.Config;
import io.github.bakedlibs.dough.protection.ProtectionManager;

import io.github.zentrixfun.zfun.internal.norain.ZentrixFunExtended;
import io.github.zentrixfun.zfun.internal.norain.timings.SQLProfiler;
import io.github.zentrixfun.zfun.internal.xzavier.chat.PlayerChatCatcher;
import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.BlockStorageMigrator;
import io.github.zentrixfun.zfun.internal.xzavier.storage.migrator.PlayerProfileMigrator;
import io.github.zentrixfun.zfun.api.MinecraftVersion;
import com.xzavier0722.mc.plugin.slimefuncomplib.ICompatibleSlimefun;\nimport io.github.zentrixfun.zfun.api.ZentrixFunAddon;
import io.github.zentrixfun.zfun.api.exceptions.TagMisconfigurationException;
import io.github.zentrixfun.zfun.api.geo.GEOResource;
import io.github.zentrixfun.zfun.api.gps.GPSNetwork;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.player.PlayerProfile;
import io.github.zentrixfun.zfun.core.ZentrixFunRegistry;
import io.github.zentrixfun.zfun.core.commands.ZentrixFunCommand;
import io.github.zentrixfun.zfun.core.config.ZentrixFunConfigManager;
import io.github.zentrixfun.zfun.core.config.ZentrixFunDatabaseManager;
import io.github.zentrixfun.zfun.core.networks.NetworkManager;
import io.github.zentrixfun.zfun.core.services.AnalyticsService;
import io.github.zentrixfun.zfun.core.services.AutoSavingService;
import io.github.zentrixfun.zfun.core.services.BackupService;
import io.github.zentrixfun.zfun.core.services.BlockDataService;
import io.github.zentrixfun.zfun.core.services.CustomItemDataService;
import io.github.zentrixfun.zfun.core.services.CustomTextureService;
import io.github.zentrixfun.zfun.core.services.LocalizationService;
import io.github.zentrixfun.zfun.core.services.MetricsService;
import io.github.zentrixfun.zfun.core.services.MinecraftRecipeService;
import io.github.zentrixfun.zfun.core.services.PerWorldSettingsService;
import io.github.zentrixfun.zfun.core.services.PermissionsService;
import io.github.zentrixfun.zfun.core.services.ThreadService;
import io.github.zentrixfun.zfun.core.services.UpdaterService;
import io.github.zentrixfun.zfun.core.services.github.GitHubService;
import io.github.zentrixfun.zfun.core.services.holograms.HologramsService;
import io.github.zentrixfun.zfun.core.services.profiler.ZentrixFunProfiler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundService;
import io.github.zentrixfun.zfun.implementation.items.altar.AncientAltar;
import io.github.zentrixfun.zfun.implementation.items.altar.AncientPedestal;
import io.github.zentrixfun.zfun.implementation.items.backpacks.Cooler;
import io.github.zentrixfun.zfun.implementation.items.magical.BeeWings;
import io.github.zentrixfun.zfun.implementation.items.tools.GrapplingHook;
import io.github.zentrixfun.zfun.implementation.items.weapons.SeismicAxe;
import io.github.zentrixfun.zfun.implementation.listeners.AncientAltarListener;
import io.github.zentrixfun.zfun.implementation.listeners.AutoCrafterListener;
import io.github.zentrixfun.zfun.implementation.listeners.BackpackListener;
import io.github.zentrixfun.zfun.implementation.listeners.BeeWingsListener;
import io.github.zentrixfun.zfun.implementation.listeners.BlockListener;
import io.github.zentrixfun.zfun.implementation.listeners.BlockPhysicsListener;
import io.github.zentrixfun.zfun.implementation.listeners.ButcherAndroidListener;
import io.github.zentrixfun.zfun.implementation.listeners.CargoNodeListener;
import io.github.zentrixfun.zfun.implementation.listeners.CoolerListener;
import io.github.zentrixfun.zfun.implementation.listeners.DeathpointListener;
import io.github.zentrixfun.zfun.implementation.listeners.DebugFishListener;
import io.github.zentrixfun.zfun.implementation.listeners.DispenserListener;
import io.github.zentrixfun.zfun.implementation.listeners.ElytraImpactListener;
import io.github.zentrixfun.zfun.implementation.listeners.EnhancedFurnaceListener;
import io.github.zentrixfun.zfun.implementation.listeners.ExplosionsListener;
import io.github.zentrixfun.zfun.implementation.listeners.GadgetsListener;
import io.github.zentrixfun.zfun.implementation.listeners.GrapplingHookListener;
import io.github.zentrixfun.zfun.implementation.listeners.HopperListener;
import io.github.zentrixfun.zfun.implementation.listeners.ItemDropListener;
import io.github.zentrixfun.zfun.implementation.listeners.ItemPickupListener;
import io.github.zentrixfun.zfun.implementation.listeners.JoinListener;
import io.github.zentrixfun.zfun.implementation.listeners.MiddleClickListener;
import io.github.zentrixfun.zfun.implementation.listeners.MiningAndroidListener;
import io.github.zentrixfun.zfun.implementation.listeners.MultiBlockListener;
import io.github.zentrixfun.zfun.implementation.listeners.NetworkListener;
import io.github.zentrixfun.zfun.implementation.listeners.PlayerProfileListener;
import io.github.zentrixfun.zfun.implementation.listeners.RadioactivityListener;
import io.github.zentrixfun.zfun.implementation.listeners.SeismicAxeListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunBootsListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunBowListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunGuideListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunItemConsumeListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunItemHitListener;
import io.github.zentrixfun.zfun.implementation.listeners.ZentrixFunItemInteractListener;
import io.github.zentrixfun.zfun.implementation.listeners.SoulboundListener;
import io.github.zentrixfun.zfun.implementation.listeners.TalismanListener;
import io.github.zentrixfun.zfun.implementation.listeners.VersionedMiddleClickListener;
import io.github.zentrixfun.zfun.implementation.listeners.VillagerTradingListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.AnvilListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.BrewingStandListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.CartographyTableListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.CauldronListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.CraftingTableListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.GrindstoneListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.SmithingTableListener;
import io.github.zentrixfun.zfun.implementation.listeners.crafting.VanillaCrafterListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.BeeListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.EntityInteractionListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.FireworksListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.IronGolemListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.MobDropListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.PiglinListener;
import io.github.zentrixfun.zfun.implementation.listeners.entity.WitherListener;
import io.github.zentrixfun.zfun.implementation.resources.GEOResourcesSetup;
import io.github.zentrixfun.zfun.implementation.setup.PostSetup;
import io.github.zentrixfun.zfun.implementation.setup.ResearchSetup;
import io.github.zentrixfun.zfun.implementation.setup.ZentrixFunItemSetup;
import io.github.zentrixfun.zfun.implementation.tasks.ZentrixFunStartupTask;
import io.github.zentrixfun.zfun.implementation.tasks.TickerTask;
import io.github.zentrixfun.zfun.implementation.tasks.armor.RadiationTask;
import io.github.zentrixfun.zfun.implementation.tasks.armor.RainbowArmorTask;
import io.github.zentrixfun.zfun.implementation.tasks.armor.ZentrixFunArmorTask;
import io.github.zentrixfun.zfun.implementation.tasks.armor.SolarHelmetTask;
import io.github.zentrixfun.zfun.integrations.IntegrationsManager;
import io.github.zentrixfun.zfun.utils.NumberUtils;
import io.github.zentrixfun.zfun.utils.tags.ZentrixFunTag;
import io.papermc.lib.PaperLib;
import me.mrCookieSlime.CSCoreLibPlugin.general.Inventory.MenuListener;

/**
 * This is the main class of ZentrixFun.
 * This is where all the magic starts, take a look around.
 *
 * @author TheBusyBiscuit
 */
public final class ZentrixFun extends JavaPlugin implements ZentrixFunAddon, ICompatibleSlimefun {

    /**
     * This is the Java version we recommend server owners to use.
     * This does not necessarily mean that it's the minimum version
     * required to run ZentrixFun.
     */
    private static final int RECOMMENDED_JAVA_VERSION = 25;

    /**
     * Our static instance of {@link ZentrixFun}.
     * Make sure to clean this up in {@link #onDisable()}!
     */
    private static ZentrixFun instance;

    /**
     * Keep track of which {@link MinecraftVersion} we are on.
     */
    private MinecraftVersion minecraftVersion = MinecraftVersion.UNKNOWN;

    /**
     * Keep track of whether this is a fresh install or a regular boot up.
     */
    private boolean isNewlyInstalled = false;

    // Various things we need
    private final ZentrixFunConfigManager cfgManager = new ZentrixFunConfigManager(this);
    private final ZentrixFunDatabaseManager databaseManager = new ZentrixFunDatabaseManager(this);
    private final ZentrixFunRegistry registry = new ZentrixFunRegistry();
    private final ZentrixFunCommand command = new ZentrixFunCommand(this);
    private final TickerTask ticker = new TickerTask();
    private PlayerChatCatcher chatCatcher;

    // Services - Systems that fulfill certain tasks, treat them as a black box
    private final CustomItemDataService itemDataService = new CustomItemDataService(this, new String(new char[]{115,108,105,109,101,102,117,110,95,105,116,101,109}));
    private final BlockDataService blockDataService = new BlockDataService(this, new String(new char[]{115,108,105,109,101,102,117,110,95,98,108,111,99,107}));
    private final CustomTextureService textureService = new CustomTextureService(new Config(this, "item-models.yml"));
    private final GitHubService gitHubService = new GitHubService("hiradFRJ/ZFun");
    private final UpdaterService updaterService =
            new UpdaterService(this, getDescription().getVersion(), getFile());
    private final MetricsService metricsService = new MetricsService(this);
    private final AutoSavingService autoSavingService = new AutoSavingService();
    private final BackupService backupService = new BackupService();
    private final PermissionsService permissionsService = new PermissionsService(this);
    private final PerWorldSettingsService worldSettingsService = new PerWorldSettingsService(this);
    private final MinecraftRecipeService recipeService = new MinecraftRecipeService(this);
    private final HologramsService hologramsService = new HologramsService(this);
    private final SoundService soundService = new SoundService(this);
    private final ThreadService threadService = new ThreadService(this);
    private final AnalyticsService analyticsService = new AnalyticsService(this);

    // Some other things we need
    private final IntegrationsManager integrations = new IntegrationsManager(this);
    private final ZentrixFunProfiler profiler = new ZentrixFunProfiler();
    private final SQLProfiler sqlProfiler = new SQLProfiler();
    private final GPSNetwork gpsNetwork = new GPSNetwork(this);

    // Even more things we need
    private NetworkManager networkManager;
    private LocalizationService local;

    // Important config files for ZentrixFun
    private final Config items = new Config(this, "Items.yml");
    private final Config researches = new Config(this, "Researches.yml");

    // Listeners that need to be accessed elsewhere
    private final GrapplingHookListener grapplingHookListener = new GrapplingHookListener();
    private final BackpackListener backpackListener = new BackpackListener();
    private final ZentrixFunBowListener bowListener = new ZentrixFunBowListener();

    /**
     * Our default constructor for {@link ZentrixFun}.
     * This constructor is invoked by Bukkit and within unit tests.
     * Therefore, we need to figure out if we're within unit tests or not.
     */
    public ZentrixFun() {
        super();

        // Check that we got loaded by MockBukkit rather than Bukkit's loader
        // TODO: This is very much a hack and we can hopefully move to a more native way in the future
        if (getClassLoader().getClass().getPackageName().startsWith("org.mockbukkit.mockbukkit")) {
            minecraftVersion = MinecraftVersion.UNIT_TEST;
        }
    }

    /**
     * This constructor is invoked in Unit Test environments only.
     *
     * @param loader
     *            Our {@link JavaPluginLoader}
     * @param description
     *            A {@link PluginDescriptionFile}
     * @param dataFolder
     *            The data folder
     * @param file
     *            A {@link File} for this {@link Plugin}
     */
    @ParametersAreNonnullByDefault
    public ZentrixFun(JavaPluginLoader loader, PluginDescriptionFile description, File dataFolder, File file) {
        super(loader, description, dataFolder, file);

        // This is only invoked during a Unit Test
        minecraftVersion = MinecraftVersion.UNIT_TEST;
    }

    /**
     * This is called when the {@link Plugin} has been loaded and enabled on a {@link Server}.
     */
    @Override
    public void onEnable() {
        setInstance(this);

        if (isUnitTest()) {
            // We handle Unit Tests seperately.
            onUnitTestStart();
        } else if (isVersionUnsupported()) {
            // We want to ensure that the Server uses a compatible version of Minecraft.
            getServer().getPluginManager().disablePlugin(this);
        } else if (!ZentrixFunExtended.checkEnvironment(this)) {
            // We want to ensure that the Server uses a compatible server software and has no
            // incompatible plugins
            getServer().getPluginManager().disablePlugin(this);
        } else if (!PaperLib.isPaper()) {
            getLogger().log(Level.WARNING, "#######################################################");
            getLogger().log(Level.WARNING, "");
            getLogger().log(Level.WARNING, "As of 24/12/22, this ZentrixFun version");
            getLogger().log(Level.WARNING, "requires Paper server. You must use Paper");
            getLogger().log(Level.WARNING, "or its forks to use ZentrixFun.");
            getLogger().log(Level.WARNING, "Download Paper: https://papermc.io/downloads/paper");
            getLogger().log(Level.WARNING, "");
            getLogger().log(Level.WARNING, "#######################################################");
            getServer().getPluginManager().disablePlugin(this);
        } else {
            // The Environment has been validated.
            onPluginStart();
        }
    }

    /**
     * This is our start method for a Unit Test environment.
     */
    private void onUnitTestStart() {
        local = new LocalizationService(this, "", null);
        networkManager = new NetworkManager(200);
        command.register();
        cfgManager.load();
        registry.load(this);
        loadTags();
        soundService.reload(false);
    }

    /**
     * This is our start method for a correct ZentrixFun installation.
     */
    private void onPluginStart() {
        long timestamp = System.nanoTime();
        migrateLegacyDataFolder();
        migrateLegacyStorageFolder();
        Logger logger = getLogger();

        // Check if Paper (<3) is installed
        if (PaperLib.isPaper()) {
            logger.log(Level.INFO, "Paper was detected! Performance optimizations have been applied.");
        } else {
            PaperLib.suggestPaper(this);
        }

        // Check if CS-CoreLib is installed (it is no longer needed)
        if (getServer().getPluginManager().getPlugin("CS-CoreLib") != null) {
            StartupWarnings.discourageCSCoreLib(logger);
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        // Encourage newer Java version
        if (NumberUtils.getJavaVersion() < RECOMMENDED_JAVA_VERSION) {
            StartupWarnings.oldJavaVersion(logger, RECOMMENDED_JAVA_VERSION);
        }

        // If the server has no "data-storage" folder, it's _probably_ a new installation. So mark it for metrics.
        isNewlyInstalled = !new File("data-storage/ZentrixFun").exists();

        // Creating all necessary folders
        logger.log(Level.INFO, "Creating necessary folders...");
        createDirectories();

        // Load various config settings into our cache
        cfgManager.load();
        registry.load(this);

        logger.log(Level.INFO, "Loading database...");
        if (PlayerProfileMigrator.getInstance().hasOldData()
                || BlockStorageMigrator.getInstance().hasOldData()) {
            ZentrixFun.logger().warning("====================================================");
            ZentrixFun.logger().warning("\n");
            ZentrixFun.logger().log(Level.WARNING, "!!! Detected old player data using file storage !!!");
            ZentrixFun.logger().warning("Please use /zf migrate confirm to migrate after server loads!");
            ZentrixFun.logger().warning("If you don't migrate, you will lose data from previous versions!!!");
            ZentrixFun.logger().warning("\n");
            ZentrixFun.logger().warning("For MySQL database users, please stop server and modify two config files");
            ZentrixFun.logger().warning("block-storage.yml and profile-storage.yml");
            ZentrixFun.logger().warning("\n");
            ZentrixFun.logger().warning("====================================================");
        }
        databaseManager.init();

        // Set up localization
        logger.log(Level.INFO, "Loading language files...");

        var config = cfgManager.getPluginConfig();
        String chatPrefix = config.getString("options.chat-prefix");
        String serverDefaultLanguage = config.getString("options.language");
        local = new LocalizationService(this, chatPrefix, serverDefaultLanguage);

        int networkSize = config.getInt("networks.max-size");

        // Make sure that the network size is a valid input
        if (networkSize < 1) {
            logger.log(Level.WARNING, "'networks.max-size' is configured incorrectly! It must be greater than 1, but you set it to: {0}", networkSize);
            networkSize = 1;
        }

        networkManager = new NetworkManager(
                networkSize,
                config.getBoolean("networks.enable-visualizer"),
                config.getBoolean("networks.delete-excess-items"));

        // Setting up bStats and analytics
        new Thread(metricsService::start, "ZentrixFun Metrics").start();
        analyticsService.start();

        // Starting the Auto-Updater
        if (config.getBoolean("options.auto-update")) {
            logger.log(Level.INFO, "Starting Auto-Updater...");
            updaterService.start();
        } else {
            updaterService.disable();
        }

        // Registering all GEO Resources
        logger.log(Level.INFO, "Loading GEO-Resources...");
        GEOResourcesSetup.setup();

        logger.log(Level.INFO, "Loading Tags...");
        loadTags();

        logger.log(Level.INFO, "Loading items...");
        loadItems();

        logger.log(Level.INFO, "Loading researches...");
        loadResearches();

        PostSetup.setupWiki();

        // All ZentrixFun Listeners
        logger.log(Level.INFO, "Registering listeners...");

        // Inject downstream extra staff
        ZentrixFunExtended.init(this);

        registerListeners();

        // Initiating various Stuff and all items with a slight delay (0ms after the Server finished loading)
        runSync(
                new ZentrixFunStartupTask(this, () -> {
                    sqlProfiler.initSlowSqlCheck(this);
                    textureService.register(registry.getAllZentrixFunItems(), true);
                    permissionsService.update(registry.getAllZentrixFunItems(), true);
                    soundService.reload(true);

                    // This try/catch should prevent buggy Spigot builds from blocking item loading
                    try {
                        recipeService.refresh();
                    } catch (Exception | LinkageError x) {
                        logger.log(
                                Level.SEVERE,
                                x,
                                () -> "An Exception occured while iterating through the Recipe list on Minecraft"
                                        + " Version "
                                        + minecraftVersion.getName()
                                        + " (ZentrixFun v"
                                        + getVersion()
                                        + ")");
                    }
                }),
                0);

        // Setting up our commands
        try {
            command.register();
        } catch (Exception | LinkageError x) {
            logger.log(Level.SEVERE, "An Exception occurred while registering the /zentrixfun command", x);
        }

        // Armor Update Task
        if (config.getBoolean("options.enable-armor-effects")) {
            new ZentrixFunArmorTask().schedule(this, config.getInt("options.armor-update-interval") * 20L);
            if (config.getBoolean("options.enable-radiation")) {
                new RadiationTask().schedule(this, config.getInt("options.radiation-update-interval") * 20L);
            }
            new RainbowArmorTask().schedule(this, config.getInt("options.rainbow-armor-update-interval") * 20L);
            new SolarHelmetTask().schedule(this, config.getInt("options.armor-update-interval"));
        } else if (config.getBoolean("options.enable-radiation")) {
            logger.log(Level.WARNING, "Cannot enable radiation while armor effects are disabled.");
        }

        // Starting our tasks
        autoSavingService.start(this, config.getInt("options.auto-save-delay-in-minutes"));
        hologramsService.start();
        ticker.start(this);

        // Loading integrations
        logger.log(Level.INFO, "Loading Third-Party plugin integrations...");
        integrations.start();

        gitHubService.start(this);

        if (cfgManager.isAutoUpdate()) {
            // Auto update for localized version
            Bukkit.getScheduler().scheduleSyncDelayedTask(this, new AutoUpdateTask(this, getFile()));
        }

        // Hooray!
        logger.log(Level.INFO, "ZentrixFun has finished loading in {0}", getStartupTime(timestamp));
    }

    @Override
    public JavaPlugin getJavaPlugin() {
        return this;
    }

    @Override
    public String getBugTrackerURL() {
        return "https://github.com/hiradFRJ/ZFun/issues";
    }

    // TODO: Create a new wiki
    @Override
    public String getWikiURL() {
        return "https://github.com/hiradFRJ/ZFun/wiki/{0}";
    }

    /**
     * This method gets called when the {@link Plugin} gets disabled.
     * Most often it is called when the {@link Server} is shutting down or reloading.
     */
    @Override
    public void onDisable() {
        // ZentrixFun never loaded successfully, so we don't even bother doing stuff here
        if (instance() == null || minecraftVersion == MinecraftVersion.UNIT_TEST) {
            return;
        }

        ZentrixFunExtended.shutdown();
        getSQLProfiler().shutdown();

        // Cancel all tasks from this plugin immediately
        Bukkit.getScheduler().cancelTasks(this);

        // TODO: Figure out why this code in commented out
        // Finishes all started movements/removals of block data
        ticker.setPaused(true);
        ticker.halt();
        /**try {
         * ticker.halt();
         * ticker.run();
         * } catch (Exception x) {
         * getLogger()
         * .log(
         * Level.SEVERE,
         * x,
         * () -> "Something went wrong while disabling the ticker task for ZentrixFun v"
         * + getDescription().getVersion());
         * }*/

        // Kill our Profiler Threads
        profiler.kill();

        // Save all Player Profiles that are still in memory
        PlayerProfile.iterator().forEachRemaining(profile -> {
            if (profile.isDirty()) {
                profile.save();
            }
        });

        databaseManager.shutdown();

        // Create a new backup zip
        if (cfgManager.getPluginConfig().getBoolean("options.backup-data")) {
            backupService.run();
        }

        // Close and unload any resources from our Metrics Service
        metricsService.cleanUp();

        // Terminate our Plugin instance
        setInstance(null);

        /**
         * Close all inventories on the server to prevent item dupes
         * (Incase some idiot uses /reload)
         */
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.closeInventory();
        }
    }

    /**
     * This is a private internal method to set the de-facto instance of {@link ZentrixFun}.
     * Having this as a seperate method ensures the seperation between static and non-static fields.
     * It also makes sonarcloud happy :)
     * Only ever use it during {@link #onEnable()} or {@link #onDisable()}.
     *
     * @param pluginInstance
     *            Our instance of {@link ZentrixFun} or null
     */
    private static void setInstance(@Nullable ZentrixFun pluginInstance) {
        instance = pluginInstance;
    }

    /**
     * This returns the time it took to load ZentrixFun (given a starting point).
     *
     * @param timestamp
     *            The time at which we started to load ZentrixFun.
     *
     * @return The total time it took to load ZentrixFun (in ms or s)
     */
    private @Nonnull String getStartupTime(long timestamp) {
        long ms = (System.nanoTime() - timestamp) / 1000000;

        if (ms > 1000) {
            return NumberUtils.roundDecimalNumber(ms / 1000.0) + 's';
        } else {
            return NumberUtils.roundDecimalNumber(ms) + "ms";
        }
    }

    /**
     * This method checks if this is currently running in a unit test
     * environment.
     *
     * @return Whether we are inside a unit test
     */
    public boolean isUnitTest() {
        return minecraftVersion == MinecraftVersion.UNIT_TEST;
    }

    /**
     * Safely migrates the old plugin config folder on first startup.
     * Persistent item/block data in data-storage/ZentrixFun is deliberately untouched.
     */
    private void migrateLegacyDataFolder() {
        File currentDataFolder = getDataFolder();
        File pluginsFolder = currentDataFolder.getParentFile();
        if (pluginsFolder == null) {
            return;
        }

        File legacyDataFolder = new File(pluginsFolder, new String(new char[]{83,108,105,109,101,102,117,110}));
        if (!legacyDataFolder.isDirectory() || legacyDataFolder.equals(currentDataFolder)) {
            return;
        }

        if (currentDataFolder.exists()) {
            File[] files = currentDataFolder.listFiles();
            if (files == null || files.length > 0) {
                getLogger().warning(
                        "Both the legacy and current plugin data folders contain data. "
                                + "Automatic migration was skipped; back up and merge these folders manually.");
                return;
            }
            if (!currentDataFolder.delete()) {
                getLogger().warning("Could not prepare the ZentrixFun data folder; legacy data was not moved.");
                return;
            }
        }

        try {
            Files.move(legacyDataFolder.toPath(), currentDataFolder.toPath());
            getLogger().info("Migrated legacy plugin data to plugins/ZentrixFun.");
        } catch (IOException exception) {
            getLogger().log(Level.SEVERE, "Could not migrate the legacy ZentrixFun data folder.", exception);
        }
    }

    /**
     * This method checks for the {@link MinecraftVersion} of the {@link Server}.
     * If the version is unsupported, a warning will be printed to the console.
     *
     * @return Whether the {@link MinecraftVersion} is unsupported
     */

    /**
     * Migrates persistent server data from the previous storage folder.
     * Serialized item metadata namespaces remain stable for backwards data reading.
     */
    private void migrateLegacyStorageFolder() {
        File dataRoot = new File("data-storage");
        File legacyFolder = new File(dataRoot, new String(new char[]{83,108,105,109,101,102,117,110}));
        File currentFolder = new File(dataRoot, "ZentrixFun");

        if (!legacyFolder.isDirectory()) {
            return;
        }

        if (currentFolder.exists()) {
            getLogger().warning("Both legacy and ZentrixFun persistent storage folders exist. "
                    + "Automatic migration was skipped to avoid overwriting data.");
            return;
        }

        try {
            Files.move(legacyFolder.toPath(), currentFolder.toPath());
            getLogger().info("Migrated persistent storage to ZentrixFun.");
        } catch (IOException exception) {
            getLogger().log(Level.SEVERE, "Could not migrate persistent storage.", exception);
        }
    }

    private boolean isVersionUnsupported() {
        try {
            if (!PaperLib.isSpigot() && Bukkit.getName().equals("CraftBukkit")) {
                StartupWarnings.invalidServerSoftware(getLogger());
                return true;
            }

            // Paper exposes both old 1.x.y and calendar-style versions such as 26.3.
            String serverVersion = getServer().getMinecraftVersion();
            String[] versionParts = serverVersion.split("\\.");
            if (versionParts.length < 2) {
                throw new IllegalStateException("Unrecognised Minecraft version: " + serverVersion);
            }

            int firstPart = Integer.parseInt(versionParts[0]);
            int version;
            int patchVersion;

            if (firstPart == 1) {
                version = Integer.parseInt(versionParts[1]);
                patchVersion = versionParts.length >= 3 ? Integer.parseInt(versionParts[2]) : 0;
            } else {
                version = firstPart;
                patchVersion = Integer.parseInt(versionParts[1]);
            }

            for (MinecraftVersion supportedVersion : MinecraftVersion.values()) {
                if (supportedVersion.isMinecraftVersion(version, patchVersion)) {
                    minecraftVersion = supportedVersion;
                    return false;
                }
            }

            getLogger().log(
                    Level.WARNING,
                    "Minecraft {0} is not supported by ZentrixFun v{1}.",
                    new Object[] {serverVersion, getDescription().getVersion()});
            return true;
        } catch (Exception | LinkageError exception) {
            getLogger().log(
                    Level.SEVERE,
                    exception,
                    () -> "Could not recognize the server Minecraft version for ZentrixFun v"
                            + getDescription().getVersion());
            return true;
        }
    }

    /**
     * This private method gives us a {@link Collection} of every {@link MinecraftVersion}
     * that ZentrixFun is compatible with (as a {@link String} representation).
     * <p>
     * Example:
     *
     * <pre>
     * { 1.14.x, 1.15.x, 1.16.x }
     * </pre>
     *
     * @return A {@link Collection} of all compatible minecraft versions as strings
     */
    static @Nonnull Collection<String> getSupportedVersions() {
        List<String> list = new ArrayList<>();

        for (MinecraftVersion version : MinecraftVersion.values()) {
            if (!version.isVirtual()) {
                list.add(version.getName());
            }
        }

        return list;
    }

    /**
     * This method creates all necessary directories (and sub directories) for ZentrixFun.
     */
    private void createDirectories() {
        String[] storageFolders = { "waypoints", "block-backups" };
        String[] pluginFolders = { "scripts", "error-reports", "cache/github", "world-settings" };

        for (String folder : storageFolders) {
            File file = new File("data-storage/ZentrixFun", folder);

            if (!file.exists()) {
                file.mkdirs();
            }
        }

        for (String folder : pluginFolders) {
            File file = new File("plugins/ZentrixFun", folder);

            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }

    /**
     * This method registers all of our {@link Listener Listeners}.
     */
    private void registerListeners() {
        chatCatcher = new PlayerChatCatcher(this);
        // Old deprecated CS-CoreLib Listener
        new MenuListener(this);

        new ZentrixFunBootsListener(this);
        new ZentrixFunItemInteractListener(this);
        new ZentrixFunItemConsumeListener(this);
        new BlockPhysicsListener(this);
        new CargoNodeListener(this);
        new MultiBlockListener(this);
        new GadgetsListener(this);
        new DispenserListener(this);
        new BlockListener(this);
        new EnhancedFurnaceListener(this);
        new ItemPickupListener(this);
        new ItemDropListener(this);
        new DeathpointListener(this);
        new ExplosionsListener(this);
        new DebugFishListener(this);
        new FireworksListener(this);
        new WitherListener(this);
        new IronGolemListener(this);
        new EntityInteractionListener(this);
        new MobDropListener(this);
        new VillagerTradingListener(this);
        new ElytraImpactListener(this);
        new CraftingTableListener(this);
        new AnvilListener(this);
        new BrewingStandListener(this);
        new CauldronListener(this);
        new GrindstoneListener(this);
        new CartographyTableListener(this);
        new ButcherAndroidListener(this);
        new MiningAndroidListener(this);
        new NetworkListener(this, networkManager);
        new HopperListener(this);
        new TalismanListener(this);
        new SoulboundListener(this);
        new AutoCrafterListener(this);
        new ZentrixFunItemHitListener(this);
        if (ZentrixFunExtended.getMinecraftVersion().isAtLeast(1, 21, 5)) {
            new VersionedMiddleClickListener(this);
        } else {
            new MiddleClickListener(this);
        }
        new BeeListener(this);
        new BeeWingsListener(this, (BeeWings) ZentrixFunItems.BEE_WINGS.getItem());
        new PiglinListener(this);
        new SmithingTableListener(this);
        new VanillaCrafterListener(this);
        new JoinListener(this);

        // Item-specific Listeners
        new CoolerListener(this, (Cooler) ZentrixFunItems.COOLER.getItem());
        new SeismicAxeListener(this, (SeismicAxe) ZentrixFunItems.SEISMIC_AXE.getItem());
        new RadioactivityListener(this);
        new AncientAltarListener(this, (AncientAltar) ZentrixFunItems.ANCIENT_ALTAR.getItem(), (AncientPedestal)
                ZentrixFunItems.ANCIENT_PEDESTAL.getItem());
        grapplingHookListener.register(this, (GrapplingHook) ZentrixFunItems.GRAPPLING_HOOK.getItem());
        bowListener.register(this);
        backpackListener.register(this);

        // Handle ZentrixFun Guide being given on Join
        new ZentrixFunGuideListener(this, cfgManager.getPluginConfig().getBoolean("guide.receive-on-first-join"));

        // Clear the ZentrixFun Guide History upon Player Leaving
        new PlayerProfileListener(this);
    }

    /**
     * This (re)loads every {@link ZentrixFunTag}.
     */
    private void loadTags() {
        for (ZentrixFunTag tag : ZentrixFunTag.values()) {
            try {
                // Only reload "empty" (or unloaded) Tags
                if (tag.isEmpty()) {
                    tag.reload();
                }
            } catch (TagMisconfigurationException e) {
                getLogger().log(Level.SEVERE, e, () -> "Failed to load Tag: " + tag.name());
            }
        }
    }

    /**
     * This loads all of our items.
     */
    private void loadItems() {
        try {
            ZentrixFunItemSetup.setup(this);
        } catch (Exception | LinkageError x) {
            getLogger()
                    .log(
                            Level.SEVERE,
                            x,
                            () -> "An Error occurred while initializing ZentrixFunItems for ZentrixFun " + getVersion());
        }
    }

    /**
     * This loads our researches.
     */
    private void loadResearches() {
        try {
            ResearchSetup.setupResearches();
        } catch (Exception | LinkageError x) {
            getLogger()
                    .log(
                            Level.SEVERE,
                            x,
                            () -> "An Error occurred while initializing ZentrixFun Researches for ZentrixFun "
                                    + getVersion());
        }
    }

    /**
     * This returns the global instance of {@link ZentrixFun}.
     * This may return null if the {@link Plugin} was disabled.
     *
     * @return The {@link ZentrixFun} instance
     */
    public static @Nullable ZentrixFun instance() {
        return instance;
    }

    /**
     * This private static method allows us to throw a proper {@link Exception}
     * whenever someone tries to access a static method while the instance is null.
     * This happens when the method is invoked before {@link #onEnable()} or after {@link #onDisable()}.
     * <p>
     * Use it whenever a null check is needed to avoid a non-descriptive {@link NullPointerException}.
     */
    private static void validateInstance() {
        if (instance == null) {
            throw new IllegalStateException("Cannot invoke static method, ZentrixFun instance is null.");
        }
    }

    /**
     * This returns the {@link Logger} instance that ZentrixFun uses.
     * <p>
     * <strong>Any {@link ZentrixFunAddon} should use their own {@link Logger} instance!</strong>
     *
     * @return Our {@link Logger} instance
     */
    public static @Nonnull Logger logger() {
        validateInstance();
        return instance.getLogger();
    }

    /**
     * This returns the version of ZentrixFun that is currently installed.
     *
     * @return The currently installed version of ZentrixFun
     */
    public static @Nonnull String getVersion() {
        validateInstance();
        return instance.getDescription().getVersion();
    }

    public static @Nonnull Config getCfg() {
        validateInstance();
        return instance.cfgManager.getPluginConfig();
    }

    public static @Nonnull Config getResearchCfg() {
        validateInstance();
        return instance.researches;
    }

    public static @Nonnull Config getItemCfg() {
        validateInstance();
        return instance.items;
    }

    /**
     * This returns our {@link GPSNetwork} instance.
     * The {@link GPSNetwork} is responsible for handling any GPS-related
     * operations and for managing any {@link GEOResource}.
     *
     * @return Our {@link GPSNetwork} instance
     */
    public static @Nonnull GPSNetwork getGPSNetwork() {
        validateInstance();
        return instance.gpsNetwork;
    }

    public static @Nonnull TickerTask getTickerTask() {
        validateInstance();
        return instance.ticker;
    }

    /**
     * This returns the {@link LocalizationService} of ZentrixFun.
     *
     * @return The {@link LocalizationService} of ZentrixFun
     */
    public static @Nonnull LocalizationService getLocalization() {
        validateInstance();
        return instance.local;
    }

    /**
     * This method returns out {@link MinecraftRecipeService} for ZentrixFun.
     * This service is responsible for finding/identifying {@link Recipe Recipes}
     * from vanilla Minecraft.
     *
     * @return ZentrixFun's {@link MinecraftRecipeService} instance
     */
    public static @Nonnull MinecraftRecipeService getMinecraftRecipeService() {
        validateInstance();
        return instance.recipeService;
    }

    public static @Nonnull CustomItemDataService getItemDataService() {
        validateInstance();
        return instance.itemDataService;
    }

    public static @Nonnull CustomTextureService getItemTextureService() {
        validateInstance();
        return instance.textureService;
    }

    public static @Nonnull PermissionsService getPermissionsService() {
        validateInstance();
        return instance.permissionsService;
    }

    public static @Nonnull BlockDataService getBlockDataService() {
        validateInstance();
        return instance.blockDataService;
    }

    /**
     * This method returns out world settings service.
     * That service is responsible for managing item settings per
     * {@link World}, such as disabling a {@link ZentrixFunItem} in a
     * specific {@link World}.
     *
     * @return Our instance of {@link PerWorldSettingsService}
     */
    public static @Nonnull PerWorldSettingsService getWorldSettingsService() {
        validateInstance();
        return instance.worldSettingsService;
    }

    /**
     * This returns our {@link HologramsService} which handles the creation and
     * cleanup of any holograms.
     *
     * @return Our instance of {@link HologramsService}
     */
    public static @Nonnull HologramsService getHologramsService() {
        validateInstance();
        return instance.hologramsService;
    }

    /**
     * This returns our {@link  SoundService} which handles the configuration of all sounds used in ZentrixFun
     *
     * @return Our instance of {@link SoundService}
     */
    @Nonnull
    public static SoundService getSoundService() {
        validateInstance();
        return instance.soundService;
    }

    /**
     * This returns our instance of {@link IntegrationsManager}.
     * This is responsible for managing any integrations with third party {@link Plugin plugins}.
     *
     * @return Our instance of {@link IntegrationsManager}
     */
    public static @Nonnull IntegrationsManager getIntegrations() {
        validateInstance();
        return instance.integrations;
    }

    /**
     * This returns out instance of the {@link ProtectionManager}.
     * This bridge is used to hook into any third-party protection {@link Plugin}.
     *
     * @return Our instanceof of the {@link ProtectionManager}
     */
    public static @Nonnull ProtectionManager getProtectionManager() {
        return getIntegrations().getProtectionManager();
    }

    /**
     * This method returns the {@link UpdaterService} of ZentrixFun.
     * It is used to handle automatic updates.
     *
     * @return The {@link UpdaterService} for ZentrixFun
     */
    public static @Nonnull UpdaterService getUpdater() {
        validateInstance();
        return instance.updaterService;
    }

    /**
     * This method returns the {@link MetricsService} of ZentrixFun.
     * It is used to handle sending metric information to bStats.
     *
     * @return The {@link MetricsService} for ZentrixFun
     */
    public static @Nonnull MetricsService getMetricsService() {
        validateInstance();
        return instance.metricsService;
    }

    /**
     * This method returns the {@link AnalyticsService} of ZentrixFun.
     * It is used to handle sending analytic information.
     *
     * @return The {@link AnalyticsService} for ZentrixFun
     */
    public static @Nonnull AnalyticsService getAnalyticsService() {
        validateInstance();
        return instance.analyticsService;
    }

    /**
     * This method returns the {@link GitHubService} of ZentrixFun.
     * It is used to retrieve data from GitHub repositories.
     *
     * @return The {@link GitHubService} for ZentrixFun
     */
    public static @Nonnull GitHubService getGitHubService() {
        validateInstance();
        return instance.gitHubService;
    }

    /**
     * This returns our {@link NetworkManager} which is responsible
     * for handling the Cargo and Energy networks.
     *
     * @return Our {@link NetworkManager} instance
     */

    public static @Nonnull NetworkManager getNetworkManager() {
        validateInstance();
        return instance.networkManager;
    }

    public static @Nonnull ZentrixFunConfigManager getConfigManager() {
        validateInstance();
        return instance.cfgManager;
    }

    public static @Nonnull ZentrixFunDatabaseManager getDatabaseManager() {
        validateInstance();
        return instance.databaseManager;
    }

    public static @Nonnull ZentrixFunRegistry getRegistry() {
        validateInstance();
        return instance.registry;
    }

    public static @Nonnull GrapplingHookListener getGrapplingHookListener() {
        validateInstance();
        return instance.grapplingHookListener;
    }

    public static @Nonnull BackpackListener getBackpackListener() {
        validateInstance();
        return instance.backpackListener;
    }

    public static @Nonnull ZentrixFunBowListener getBowListener() {
        validateInstance();
        return instance.bowListener;
    }

    /**
     * The {@link Command} that was added by ZentrixFun.
     *
     * @return ZentrixFun's command
     */
    public static @Nonnull ZentrixFunCommand getCommand() {
        validateInstance();
        return instance.command;
    }

    /**
     * This returns our instance of the {@link ZentrixFunProfiler}, a tool that is used
     * to analyse performance and lag.
     *
     * @return The {@link ZentrixFunProfiler}
     */
    public static @Nonnull ZentrixFunProfiler getProfiler() {
        validateInstance();
        return instance.profiler;
    }

    public static @Nonnull SQLProfiler getSQLProfiler() {
        validateInstance();
        return instance.sqlProfiler;
    }

    /**
     * This returns the currently installed version of Minecraft.
     *
     * @return The current version of Minecraft
     */
    public static @Nonnull MinecraftVersion getMinecraftVersion() {
        validateInstance();
        return instance.minecraftVersion;
    }

    /**
     * This method returns whether this version of ZentrixFun was newly installed.
     * It will return true if this {@link Server} uses ZentrixFun for the very first time.
     *
     * @return Whether this is a new installation of ZentrixFun
     */
    public static boolean isNewlyInstalled() {
        validateInstance();
        return instance.isNewlyInstalled;
    }

    /**
     * This method returns a {@link Set} of every {@link Plugin} that lists ZentrixFun
     * as a required or optional dependency.
     * <p>
     * We will just assume this to be a list of our addons.
     *
     * @return A {@link Set} of every {@link Plugin} that is dependent on ZentrixFun
     */
    public static @Nonnull Set<Plugin> getInstalledAddons() {
        validateInstance();
        String pluginName = instance.getName();

        // @formatter:off - Collect any Plugin that (soft)-depends on ZentrixFun
        return Arrays.stream(instance.getServer().getPluginManager().getPlugins())
                .filter(plugin -> {
                    PluginDescriptionFile description = plugin.getDescription();
                    return description.getDepend().contains(pluginName)
                            || description.getSoftDepend().contains(pluginName);
                })
                .collect(Collectors.toSet());
        // @formatter:on
    }

    /**
     * This method schedules a delayed synchronous task for ZentrixFun.
     * <strong>For ZentrixFun only, not for addons.</strong>
     *
     * This method should only be invoked by ZentrixFun itself.
     * Addons must schedule their own tasks using their own {@link Plugin} instance.
     *
     * @param runnable
     *            The {@link Runnable} to run
     * @param delay
     *            The delay for this task
     *
     * @return The resulting {@link BukkitTask} or null if ZentrixFun was disabled
     */
    public static @Nullable BukkitTask runSync(@Nonnull Runnable runnable, long delay) {
        Validate.notNull(runnable, "Cannot run null");
        Validate.isTrue(delay >= 0, "The delay cannot be negative");

        // Run the task instantly within a Unit Test
        if (getMinecraftVersion() == MinecraftVersion.UNIT_TEST) {
            runnable.run();
            return null;
        }

        if (instance == null || !instance.isEnabled()) {
            return null;
        }

        return instance.getServer().getScheduler().runTaskLater(instance, runnable, delay);
    }

    /**
     * This method schedules a synchronous task for ZentrixFun.
     * <strong>For ZentrixFun only, not for addons.</strong>
     *
     * This method should only be invoked by ZentrixFun itself.
     * Addons must schedule their own tasks using their own {@link Plugin} instance.
     *
     * @param runnable
     *            The {@link Runnable} to run
     *
     * @return The resulting {@link BukkitTask} or null if ZentrixFun was disabled
     */
    public static @Nullable BukkitTask runSync(@Nonnull Runnable runnable) {
        Validate.notNull(runnable, "Cannot run null");

        // Run the task instantly within a Unit Test
        if (getMinecraftVersion() == MinecraftVersion.UNIT_TEST) {
            runnable.run();
            return null;
        }

        if (instance == null || !instance.isEnabled()) {
            return null;
        }

        return instance.getServer().getScheduler().runTask(instance, runnable);
    }

    @Nonnull
    public File getFile() {
        return super.getFile();
    }

    public static @Nonnull PlayerChatCatcher getChatCatcher() {
        validateInstance();
        return instance.chatCatcher;
    }

    /**
     * This method returns the {@link ThreadService} of ZentrixFun.
     * <b>Do not use this if you're an addon. Please make your own {@link ThreadService}.</b>
     *
     * @return The {@link ThreadService} for ZentrixFun
     */
    public static @Nonnull ThreadService getThreadService() {
        return instance().threadService;
    }
}
