package io.github.zentrixfun.zfun.core.attributes;

import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.machines.MachineOperation;
import io.github.zentrixfun.zfun.core.machines.MachineProcessor;
import javax.annotation.Nonnull;

/**
 * This {@link ItemAttribute} marks a {@link ZentrixFunItem} as a {@link MachineProcessHolder}.
 * A {@link MachineProcessHolder} can hold a {@link MachineProcessor} which is responsible for
 * handling any {@link MachineOperation}.
 *
 * @author TheBusyBiscuit
 *
 * @param <T>
 *            The type of {@link MachineOperation} the {@link MachineProcessor} should hold.
 */
public interface MachineProcessHolder<T extends MachineOperation> extends ItemAttribute {

    /**
     * This method returns our {@link MachineProcessor} instance.
     *
     * @return Our {@link MachineProcessor}
     */
    @Nonnull
    MachineProcessor<T> getMachineProcessor();
}
