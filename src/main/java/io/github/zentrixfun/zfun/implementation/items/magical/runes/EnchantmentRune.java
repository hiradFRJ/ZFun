package io.github.zentrixfun.zfun.implementation.items.magical.runes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.SoundCategory;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemDropHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import io.github.zentrixfun.zfun.utils.compatibility.VersionedParticle;

/**
 * This {@link ZentrixFunItem} allows you to enchant any enchantable {@link ItemStack} with a random
 * {@link Enchantment}. It is also one of the very few utilisations of {@link ItemDropHandler}.
 *
 * @author Linox
 *
 * @see ItemDropHandler
 *
 */
public class EnchantmentRune extends SimpleZentrixFunItem<ItemDropHandler> {

    private static final double RANGE = 1.5;
    private final Map<Material, List<Enchantment>> applicableEnchantments = new HashMap<>();

    @ParametersAreNonnullByDefault
    public EnchantmentRune(ItemGroup itemGroup, ZentrixFunItemStack item, RecipeType recipeType, ItemStack[] recipe) {
        super(itemGroup, item, recipeType, recipe);

        ZentrixFun.runSync(() -> {
            // Fix: Resolves race condition with third-party enchantment plugins that register custom enchantments
            // asynchronously during server startup.
            // By running this code synchronously after server startup, we ensure all enchantments (including those from
            // other plugins) are registered before populating applicableEnchantments.
            // This prevents missing enchantments due to late registration by other plugins.
            for (Material mat : Material.values()) {
                if (mat.isLegacy() || !mat.isItem()) continue;

                List<Enchantment> enchantments = new ArrayList<>();

                for (Enchantment enchantment : Enchantment.values()) {

                    if (enchantment.equals(Enchantment.BINDING_CURSE)
                            || enchantment.equals(Enchantment.VANISHING_CURSE)) {
                        continue;
                    }

                    if (enchantment.canEnchantItem(new ItemStack(mat))) {
                        enchantments.add(enchantment);
                    }
                }

                applicableEnchantments.put(mat, enchantments);
            }
        });
    }

    @Override
    public ItemDropHandler getItemHandler() {
        return (e, p, item) -> {
            if (isItem(item.getItemStack())) {
                if (canUse(p, true)) {
                    ZentrixFun.runSync(
                            () -> {
                                try {
                                    addRandomEnchantment(p, item);
                                } catch (Exception x) {
                                    error("An Exception occurred while trying to apply an Enchantment Rune", x);
                                }
                            },
                            20L);
                }

                return true;
            }

            return false;
        };
    }

    private void addRandomEnchantment(@Nonnull Player p, @Nonnull Item rune) {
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
            ItemStack runeStack = rune.getItemStack();

            List<Enchantment> potentialEnchantments = applicableEnchantments.get(itemStack.getType());

            if (potentialEnchantments == null) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.enchantment-rune.fail", true);
                return;
            } else {
                potentialEnchantments = new ArrayList<>(potentialEnchantments);
            }

            ZentrixFunItem zentrixfunItem = ZentrixFunItem.getByItem(itemStack);

            // Fixes #2878 - Respect enchatability config setting.
            if (zentrixfunItem != null && !zentrixfunItem.isEnchantable()) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.enchantment-rune.fail", true);
                return;
            }

            /*
             * Removing the enchantments that the item already has from enchantmentSet.
             * This also removes any conflicting enchantments
             */
            removeIllegalEnchantments(itemStack, potentialEnchantments);

            if (potentialEnchantments.isEmpty()) {
                ZentrixFun.getLocalization().sendMessage(p, "messages.enchantment-rune.no-enchantment", true);
                return;
            }

            Enchantment enchantment =
                    potentialEnchantments.get(ThreadLocalRandom.current().nextInt(potentialEnchantments.size()));
            int level = getRandomlevel(enchantment);

            if (itemStack.getAmount() == 1) {
                // This lightning is just an effect, it deals no damage.
                l.getWorld().strikeLightningEffect(l);

                ZentrixFun.runSync(
                        () -> {
                            // Being sure entities are still valid and not picked up or whatsoever.
                            if (rune.isValid() && item.isValid() && itemStack.getAmount() == 1) {

                                l.getWorld().spawnParticle(VersionedParticle.ENCHANTED_HIT, l, 1);
                                SoundEffect.ENCHANTMENT_RUNE_ADD_ENCHANT_SOUND.playAt(l, SoundCategory.PLAYERS);

                                item.remove();

                                // When multiple runes have been merged, reduce one rune.
                                if (rune.getItemStack().getAmount() > 1) {
                                    runeStack.setAmount(runeStack.getAmount() - 1);
                                    rune.setItemStack(runeStack);
                                } else {
                                    rune.remove();
                                }

                                if (enchantment.canEnchantItem(itemStack)) {
                                    itemStack.addEnchantment(enchantment, level);
                                    ZentrixFun.getLocalization()
                                            .sendMessage(p, "messages.enchantment-rune.success", true);
                                } else {
                                    l.getWorld().dropItemNaturally(l, runeStack);
                                    ZentrixFun.getLocalization().sendMessage(p, "messages.enchantment-rune.fail", true);
                                }

                                l.getWorld().dropItemNaturally(l, itemStack);
                            }
                        },
                        10L);
            } else {
                ZentrixFun.getLocalization().sendMessage(p, "messages.enchantment-rune.fail", true);
            }
        }
    }

    private int getRandomlevel(@Nonnull Enchantment enchantment) {
        int level = 1;

        if (enchantment.getMaxLevel() != 1) {
            level = ThreadLocalRandom.current().nextInt(enchantment.getMaxLevel()) + 1;
        }

        return level;
    }

    private void removeIllegalEnchantments(
            @Nonnull ItemStack target, @Nonnull List<Enchantment> potentialEnchantments) {
        for (Enchantment enchantment : target.getEnchantments().keySet()) {
            Iterator<Enchantment> iterator = potentialEnchantments.iterator();

            while (iterator.hasNext()) {
                Enchantment possibleEnchantment = iterator.next();

                // Duplicate or conflict
                if (possibleEnchantment.equals(enchantment) || possibleEnchantment.conflictsWith(enchantment)) {
                    iterator.remove();
                }
            }
        }
    }

    private boolean findCompatibleItem(@Nonnull Entity n) {
        if (n instanceof Item item) {
            return !isItem(item.getItemStack());
        }

        return false;
    }
}
