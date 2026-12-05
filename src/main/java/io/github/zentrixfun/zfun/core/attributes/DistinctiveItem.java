package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItemStack;
import io.github.zentrixfun.zfun.utils.ZentrixFunUtils;
import javax.annotation.Nonnull;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * Implement this interface for any {@link ZentrixFunItem} to prevent
 * cargo using only its ID when comparing. #canStack is used when
 * comparing stacks
 *
 * @author Sefiraat
 */
public interface DistinctiveItem extends ItemAttribute {

    /**
     * This method is called by {@link ZentrixFunUtils#isItemSimilar} when two {@link ZentrixFunItemStack}
     * IDs match on a DistinctiveItem and should return if the two items can stack
     * with one another.
     *
     * @param itemMetaOne
     *                    The {@link ItemMeta} of the first stack being compared.
     * @param itemMetaTwo
     *                    The {@link ItemMeta} of the second stack being compared.
     *
     * @return Whether the two {@link ItemMeta}s are stackable
     */
    boolean canStack(@Nonnull ItemMeta itemMetaOne, @Nonnull ItemMeta itemMetaTwo);
}
