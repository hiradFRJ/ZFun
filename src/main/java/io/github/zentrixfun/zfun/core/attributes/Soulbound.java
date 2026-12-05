package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.implementation.items.magical.SoulboundItem;

/**
 * This Interface, when attached to a class that inherits from {@link ZentrixFunItem}, marks
 * the Item as soulbound.
 * This Item will then not be dropped upon death.
 *
 * @author TheBusyBiscuit
 * @see SoulboundItem
 */
public interface Soulbound extends ItemAttribute {}
