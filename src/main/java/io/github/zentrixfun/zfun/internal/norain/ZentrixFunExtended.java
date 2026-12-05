package io.github.zentrixfun.zfun.internal.norain;

import io.github.zentrixfun.zfun.internal.norain.compatibillty.VersionedEvent;
import io.github.zentrixfun.zfun.internal.norain.listener.ZentrixFunMigrateListener;
import io.github.zentrixfun.zfun.internal.norain.utils.EnvUtil;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.pool.HikariPool;
import io.github.bakedlibs.dough.versions.MinecraftVersion;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.logging.Level;
import javax.annotation.Nonnull;
import lombok.Getter;
import org.apache.logging.log4j.core.config.Configurator;

public final class ZentrixFunExtended {
    private static ZentrixFunMigrateListener migrateListener = new ZentrixFunMigrateListener();

    @Getter
    private static boolean databaseDebugMode = false;

    @Getter
    private static MinecraftVersion minecraftVersion;

    private static void checkDebug() {
        if ("true".equals(System.getProperty("zentrixfun.database.debug"))) {
            databaseDebugMode = true;

            ZentrixFun.getSQLProfiler().start();
            ZentrixFun.logger().log(Level.INFO, "Database debug mode enabled");
        } else {
            Configurator.setLevel(HikariConfig.class.getName(), org.apache.logging.log4j.Level.OFF);
            Configurator.setLevel(HikariDataSource.class.getName(), org.apache.logging.log4j.Level.OFF);
            Configurator.setLevel(HikariPool.class.getName(), org.apache.logging.log4j.Level.OFF);
        }
    }

    public static boolean checkEnvironment(@Nonnull ZentrixFun zf) {
        try {
            // Paper's calendar-versioned builds expose Bukkit versions such as
            // "26.3.build.273-stable". Dough's legacy parser expects strict
            // semantic versions, so use the canonical Minecraft version instead
            // (for example "26.3" or "1.21.8").
            String[] versionParts = zf.getServer().getMinecraftVersion().split("\\.");
            if (versionParts.length < 2 || versionParts.length > 3) {
                throw new IllegalArgumentException("Unrecognised Minecraft version format");
            }

            int major = Integer.parseInt(versionParts[0]);
            int minor = Integer.parseInt(versionParts[1]);
            int patch = versionParts.length == 3 ? Integer.parseInt(versionParts[2]) : 0;
            minecraftVersion = new MinecraftVersion(major, minor, patch);
        } catch (RuntimeException e) {
            zf.getLogger().log(Level.WARNING, "Unable to recognize your server version :(", e);
            return false;
        }

        if (EnvironmentChecker.checkHybridServer()) {
            zf.getLogger().log(Level.WARNING, "#######################################################");
            zf.getLogger().log(Level.WARNING, "");
            zf.getLogger().log(Level.WARNING, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            zf.getLogger().log(Level.WARNING, "Hybrid server detected, ZentrixFun will be disabled!");
            zf.getLogger().log(Level.WARNING, "Hybrid servers have been reported to have issues by multiple users.");
            zf.getLogger().log(Level.WARNING, "Forced environment check bypass will not receive support.");
            zf.getLogger().log(Level.WARNING, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            zf.getLogger().log(Level.WARNING, "");
            zf.getLogger().log(Level.WARNING, "#######################################################");
            return false;
        }

        if (ZentrixFun.getConfigManager().isBypassEnvironmentCheck()) {
            zf.getLogger().log(Level.WARNING, "#######################################################");
            zf.getLogger().log(Level.WARNING, "");
            zf.getLogger().log(Level.WARNING, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            zf.getLogger().log(Level.WARNING, "Environment compatibility check disabled detected!");
            zf.getLogger().log(Level.WARNING, "Failing compatibility checks will not receive support.");
            zf.getLogger().log(Level.WARNING, "!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            zf.getLogger().log(Level.WARNING, "");
            zf.getLogger().log(Level.WARNING, "#######################################################");
            return true;
        } else {
            return !EnvironmentChecker.checkIncompatiblePlugins(zf.getLogger());
        }
    }

    public static void init(@Nonnull ZentrixFun zf) {
        EnvironmentChecker.scheduleSlimeGlueCheck(zf);

        EnvUtil.init();

        checkDebug();

        VaultIntegration.register(zf);

        migrateListener.register(zf);

        VersionedEvent.init();
    }

    public static void shutdown() {
        migrateListener = null;

        VaultIntegration.cleanup();

        databaseDebugMode = false;
    }
}
