package io.github.zentrixfun.zfun.core.handlers;

import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.weapons.ZentrixFunBow;
import java.util.Optional;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

/**
 * This {@link ItemHandler} is triggered when the {@link ZentrixFunItem} it was assigned to
 * is a {@link ZentrixFunBow} and an Arrow fired from this bow hit a {@link LivingEntity}.
 *
 * @author TheBusyBiscuit
 *
 * @see ItemHandler
 * @see ZentrixFunBow
 *
 */
@FunctionalInterface
public interface BowShootHandler extends ItemHandler {

    void onHit(EntityDamageByEntityEvent e, LivingEntity n);

    @Override
    default Optional<IncompatibleItemHandlerException> validate(ZentrixFunItem item) {
        if (item.getItem().getType() != Material.BOW) {
            return Optional.of(
                    new IncompatibleItemHandlerException("Only bows can have a BowShootHandler.", item, this));
        }

        return Optional.empty();
    }

    @Override
    default Class<? extends ItemHandler> getIdentifier() {
        return BowShootHandler.class;
    }
}
