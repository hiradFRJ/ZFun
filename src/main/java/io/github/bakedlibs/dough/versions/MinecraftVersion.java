package io.github.bakedlibs.dough.versions;

import javax.annotation.Nonnull;

import org.apache.commons.lang3.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Server;

/**
 * Paper-aware Minecraft version representation.
 *
 * <p>The upstream Dough parser reads {@link Server#getBukkitVersion()}, which
 * includes Paper build metadata on calendar-versioned servers (for example
 * {@code 26.3.build.273-stable}). This implementation reads the canonical
 * Minecraft version instead so Dough consumers such as custom player heads
 * work on both traditional and calendar-versioned Paper releases.
 *
 * @author TheBusyBiscuit
 */
public class MinecraftVersion extends SemanticVersion {

    /**
     * Creates a Minecraft version from its semantic components.
     *
     * @param major major version
     * @param minor minor version
     * @param patch patch version
     */
    public MinecraftVersion(int major, int minor, int patch) {
        super(major, minor, patch);
    }

    private MinecraftVersion(@Nonnull SemanticVersion version) {
        this(version.getMajorVersion(), version.getMinorVersion(), version.getPatchVersion());
    }

    /**
     * Reads the canonical Minecraft version from the given server.
     *
     * @param server server to inspect
     * @return parsed Minecraft version
     * @throws UnknownServerVersionException if the version cannot be parsed
     */
    public static @Nonnull MinecraftVersion of(@Nonnull Server server) throws UnknownServerVersionException {
        Validate.notNull(server, "Server should not be null!");
        String version = server.getMinecraftVersion();

        try {
            return new MinecraftVersion(SemanticVersion.parse(version));
        } catch (Exception exception) {
            throw new UnknownServerVersionException(version, exception);
        }
    }

    /**
     * Reads the canonical Minecraft version from the active Bukkit server.
     *
     * @return active Minecraft version
     * @throws UnknownServerVersionException if the version cannot be parsed
     */
    public static @Nonnull MinecraftVersion get() throws UnknownServerVersionException {
        return of(Bukkit.getServer());
    }

    /**
     * Checks whether a server implementation is MockBukkit.
     *
     * @param server server to inspect
     * @return whether the server is mocked
     */
    public static boolean isMocked(@Nonnull Server server) {
        Class<?> type = server.getClass();
        while (type != null) {
            if (type.getName().endsWith("mockbukkit.ServerMock")) {
                return true;
            }
            type = type.getSuperclass();
        }
        return false;
    }

    /**
     * Checks whether the active server implementation is MockBukkit.
     *
     * @return whether the server is mocked
     */
    public static boolean isMocked() {
        return isMocked(Bukkit.getServer());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public @Nonnull String getAsString() {
        return "Minecraft " + super.getAsString();
    }
}
