package io.github.zentrixfun.zfun.integrations;

import io.github.zentrixfun.zfun.api.events.BlockPlacerPlaceEvent;
import io.github.zentrixfun.zfun.api.events.ExplosiveToolBreakBlocksEvent;
import io.github.zentrixfun.zfun.api.events.PlayerRightClickEvent;
import io.github.zentrixfun.zfun.api.events.ReactorExplodeEvent;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.tools.GoldPan;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import net.imprex.orebfuscator.api.OrebfuscatorService;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

/**
 *
 * This handles block breaks with orebfuscator
 *
 * @author NgLoader
 *
 */
class OrebfuscatorIntegration implements Listener {

    private final ZentrixFun plugin;
    private OrebfuscatorService service;

    OrebfuscatorIntegration(@Nonnull ZentrixFun plugin) {
        this.plugin = plugin;
    }

    /**
     * Init orebfuscation service and register listener
     */
    public void register() {
        this.service = Bukkit.getServer()
                .getServicesManager()
                .getRegistration(OrebfuscatorService.class)
                .getProvider();

        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockPlacerPlace(BlockPlacerPlaceEvent event) {
        this.service.deobfuscate(Arrays.asList(event.getBlock(), event.getBlockPlacer()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onExplosiveToolBreakBlocks(ExplosiveToolBreakBlocksEvent event) {
        Set<Block> blocks = new HashSet<>(event.getAdditionalBlocks());
        blocks.add(event.getPrimaryBlock());
        this.service.deobfuscate(blocks);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onReactorExplode(ReactorExplodeEvent event) {
        this.service.deobfuscate(List.of(event.getLocation().getBlock()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onGoldPanUse(PlayerRightClickEvent event) {
        if (event.getZentrixFunItem().isPresent()
                && event.getClickedBlock().isPresent()
                && event.getZentrixFunItem().get() instanceof GoldPan) {
            this.service.deobfuscate(List.of(event.getClickedBlock().get()));
        }
    }
}
