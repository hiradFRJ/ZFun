package io.github.zentrixfun.zfun.implementation.items.magical;

import io.github.bakedlibs.dough.items.ItemUtils;
import io.github.zentrixfun.zfun.api.items.ItemGroup;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.api.recipes.RecipeType;
import io.github.zentrixfun.zfun.core.handlers.ItemUseHandler;
import io.github.zentrixfun.zfun.core.services.sounds.SoundEffect;
import io.github.zentrixfun.zfun.implementation.ZentrixFunItems;
import io.github.zentrixfun.zfun.implementation.items.SimpleZentrixFunItem;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The {@link KnowledgeFlask} is a magical {@link ZentrixFunItem} which allows you to store
 * experience levels in a bottle when you right click.
 *
 * @author TheBusyBiscuit
 *
 */
public class KnowledgeFlask extends SimpleZentrixFunItem<ItemUseHandler> {

    @ParametersAreNonnullByDefault
    public KnowledgeFlask(
            ItemGroup itemGroup,
            ZentrixFunItemStack item,
            RecipeType recipeType,
            ItemStack[] recipe,
            ItemStack recipeOutput) {
        super(itemGroup, item, recipeType, recipe, recipeOutput);
    }

    @Override
    public @Nonnull ItemUseHandler getItemHandler() {
        return e -> {
            e.cancel();
            Player p = e.getPlayer();

            if (p.getLevel() >= 1
                    && (e.getClickedBlock().isEmpty()
                            || !(e.getClickedBlock().get().getType().isInteractable()))) {
                p.setLevel(p.getLevel() - 1);

                ItemStack item = ZentrixFunItems.FILLED_FLASK_OF_KNOWLEDGE.item();

                if (!p.getInventory().addItem(item).isEmpty()) {
                    // The Item could not be added, let's drop it to the ground (fixes #2728)
                    p.getWorld().dropItemNaturally(p.getLocation(), item);
                }

                SoundEffect.FLASK_OF_KNOWLEDGE_FILLUP_SOUND.playFor(p);
                ItemUtils.consumeItem(e.getItem(), false);
            }
        };
    }
}
