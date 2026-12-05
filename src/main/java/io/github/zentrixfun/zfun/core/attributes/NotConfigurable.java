package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;

/**
 * Implement this interface for any {@link ZentrixFunItem} to prevent
 * that {@link ZentrixFunItem} from showing up in the {@code Items.yml} config file.
 *
 * @author TheBusyBiscuit
 */
public interface NotConfigurable extends ItemAttribute {}
