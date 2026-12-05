package io.github.zentrixfun.zfun.integrations;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import java.util.Iterator;
import javax.annotation.Nonnull;
import me.minebuilders.clearlag.Clearlag;
import me.minebuilders.clearlag.events.EntityRemoveEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * This handles all integrations with {@link Clearlag}.
 * We don't want it to clear our altar items.
 *
 * @author TheBusyBiscuit
 *
 */
class ClearLagIntegration implements Listener {

    private final ZentrixFun plugin;

    ClearLagIntegration(@Nonnull ZentrixFun plugin) {
        this.plugin = plugin;
    }

    public void register() {
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onEntityRemove(EntityRemoveEvent e) {
        Iterator<Entity> iterator = e.getEntityList().iterator();

        while (iterator.hasNext()) {
            Entity n = iterator.next();

            if (n instanceof Item item && ZentrixFunUtils.hasNoPickupFlag(item)) {
                iterator.remove();
            }
        }
    }
}
