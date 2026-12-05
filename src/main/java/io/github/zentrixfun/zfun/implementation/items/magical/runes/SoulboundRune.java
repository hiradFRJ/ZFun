package io.github.zentrixfun.zfun.implementation.items.magical.runes;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.attributes.Soulbound;
import io.github.zentrixfun.zfun.core.handlers.ItemDropHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.magical.SoulboundItem;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.Location;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * This {@link ZentrixFunItem} allows you to convert any {@link ItemStack} into a
 * {@link SoulboundItem}. It is also one of the very few utilisations of {@link ItemDropHandler}.
 *
 * @author Linox
 * @author Walshy
 * @author TheBusyBiscuit
 *
 * @see ItemDropHandler
 * @see Soulbound
 *
 */
public class SoulboundRune extends SimpleZentrixFunItem<ItemDropHandler> {

    private static final double RANGE = 1.5;

    @ParametersAreNonnullByDefault
    public SoulboundRune(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType type, ItemStack[] recipe) {
        super(itemGroup, item, type, recipe);
    }

    @Override
    public @Nonnull ItemDropHandler getItemHandler() {
        return (e, p, item) -> {
            if (isItem(item.getItemStack())) {

                if (!canUse(p, true)) {
                    return true;
                }

                ZentrixFun.runSync(() -> activate(p, item), 20L);

                return true;
            }
            return false;
        };
    }

    private void activate(@Nonnull Player p, @Nonnull Item rune) {
        // Being sure the entity is still valid and not picked up or whatsoever.
        if (!rune.isValid()) {
            return;
        }

        Location l = rune.getLocation();
        Collection<Entity> entites = l.getWorld().getNearbyEntities(l, RANGE, RANGE, RANGE, this::findCompatibleItem);
        Optional<Entity> optional = entites.stream().findFirst();

        if (optional.isPresent()) {
            Item item = (Item) optional.get();
            ItemStack itemStack = item.getItemStack();

            if (itemStack.getAmount() == 1) {
                // This lightning is just an effect, it deals no damage.
                l.getWorld().strikeLightningEffect(l);

                ZentrixFun.runSync(
                        () -> {
                            // Being sure entities are still valid and not picked up or whatsoever.
                            if (rune.isValid() && item.isValid() && itemStack.getAmount() == 1) {

                                l.getWorld().createExplosion(l, 0);
                                SoundEffect.SOULBOUND_RUNE_RITUAL_SOUND.playAt(l, SoundCategory.PLAYERS);

                                item.remove();
                                rune.remove();

                                ZentrixFunUtils.setSoulbound(itemStack, true);
                                l.getWorld().dropItemNaturally(l, itemStack);

                                ZentrixFun.getLocalization().sendMessage(p, "messages.soulbound-rune.success", true);
                            } else {
                                ZentrixFun.getLocalization().sendMessage(p, "messages.soulbound-rune.fail", true);
                            }
                        },
                        10L);
            } else {
                ZentrixFun.getLocalization().sendMessage(p, "messages.soulbound-rune.fail", true);
            }
        }
    }

    /**
     * This method checks whether a given {@link Entity} is an {@link Item} which can
     * be bound to a soul. We exclude the {@link SoulboundRune} itself and any already
     * {@link Soulbound} {@link Item}.
     *
     * @param entity
     *            The {@link Entity} to check
     *
     * @return Whether this {@link Entity} is compatible
     */
    private boolean findCompatibleItem(@Nonnull Entity entity) {
        if (entity instanceof Item item) {
            return item.getPickupDelay() <= 0
                    && !ZentrixFunUtils.isSoulbound(item.getItemStack())
                    && !isItem(item.getItemStack());
        }

        return false;
    }
}
