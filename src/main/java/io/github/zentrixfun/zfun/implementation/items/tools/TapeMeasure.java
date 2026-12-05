package io.github.zentrixfun.zfun.implementation.items.tools;

import com.google.gson.JsonObject;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.utils.JsonUtils;
import java.text.DecimalFormat;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

/**
 * The {@link TapeMeasure} is used to measure the distance between two {@link Block Blocks}.
 *
 * @author TheBusyBiscuit
 *
 */
public class TapeMeasure extends SimpleZentrixFunItem<ItemUseHandler> implements NotPlaceable {

    private final NamespacedKey key = new NamespacedKey(ZentrixFun.instance(), "anchor");
    private final DecimalFormat format = new DecimalFormat("##.###");

    @ParametersAreNonnullByDefault
    public TapeMeasure(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);
    }

    @Override
    public @Nonnull ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();

            if (e.getClickedBlock().isPresent()) {
                Block block = e.getClickedBlock().get();

                if (e.getPlayer().isSneaking()) {
                    setAnchor(e.getPlayer(), e.getItem(), block);
                } else {
                    measure(e.getPlayer(), e.getItem(), block);
                }
            }
        };
    }

    @ParametersAreNonnullByDefault
    private void setAnchor(Player p, ItemStack item, Block block) {
        ItemMeta meta = item.getItemMeta();

        JsonObject json = new JsonObject();
        json.addProperty("world", block.getWorld().getUID().toString());
        json.addProperty("x", block.getX());
        json.addProperty("y", block.getY());
        json.addProperty("z", block.getZ());

        meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, json.toString());

        String anchor = block.getX() + " | " + block.getY() + " | " + block.getZ();
        ZentrixFun.getLocalization()
                .sendMessage(p, "messages.tape-measure.anchor-set", msg -> msg.replace("%anchor%", anchor));

        item.setItemMeta(meta);
    }

    @ParametersAreNonnullByDefault
    private void measure(Player p, ItemStack item, Block block) {
        OptionalDouble distance = getDistance(p, item, block);

        if (distance.isPresent()) {
            SoundEffect.TAPE_MEASURE_MEASURE_SOUND.playAt(block);
            String label = format.format(distance.getAsDouble());
            ZentrixFun.getLocalization()
                    .sendMessage(p, "messages.tape-measure.distance", msg -> msg.replace("%distance%", label));
        }
    }

    @ParametersAreNonnullByDefault
    public @Nonnull Optional<Location> getAnchor(Player p, ItemStack item) {
        ItemMeta meta = item.getItemMeta();

        String data = meta.getPersistentDataContainer().get(key, PersistentDataType.STRING);

        if (data != null) {
            JsonObject json = JsonUtils.parseString(data).getAsJsonObject();
            UUID uuid = UUID.fromString(json.get("world").getAsString());

            if (p.getWorld().getUID().equals(uuid)) {
                int x = json.get("x").getAsInt();
                int y = json.get("y").getAsInt();
                int z = json.get("z").getAsInt();
                Location loc = new Location(p.getWorld(), x, y, z);
                return Optional.of(loc);
            } else {
                ZentrixFun.getLocalization().sendMessage(p, "messages.tape-measure.wrong-world");
                return Optional.empty();
            }
        } else {
            ZentrixFun.getLocalization().sendMessage(p, "messages.tape-measure.no-anchor");
            return Optional.empty();
        }
    }

    @ParametersAreNonnullByDefault
    public @Nonnull OptionalDouble getDistance(Player p, ItemStack item, Block block) {
        Optional<Location> anchor = getAnchor(p, item);

        if (anchor.isPresent()) {
            Location loc = anchor.get();
            return OptionalDouble.of(loc.distance(block.getLocation()));
        } else {
            return OptionalDouble.empty();
        }
    }
}
