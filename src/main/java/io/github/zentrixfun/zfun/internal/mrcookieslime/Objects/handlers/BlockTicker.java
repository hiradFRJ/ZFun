package io.github.zentrixfun.zfun.internal.mrcookieslime.Objects.handlers;

import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.BlockDataConfigWrapper;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunBlockData;
import io.github.zentrixfun.zfun.internal.xzavier.storage.controller.ZentrixFunUniversalData;
import io.github.zentrixfun.zfun.api.exceptions.IncompatibleItemHandlerException;
import io.github.zentrixfun.zfun.api.items.ItemHandler;
import io.github.zentrixfun.zfun.api.items.ZentrixFunItem;
import io.github.zentrixfun.zfun.core.attributes.NotPlaceable;
import java.util.Optional;
import lombok.Getter;
import me.mrCookieSlime.CSCoreLibPlugin.Configuration.Config;
import org.bukkit.block.Block;

public abstract class BlockTicker implements ItemHandler {

    @Getter
    private final boolean universal;

    protected boolean unique = true;

    public BlockTicker() {
        this.universal = false;
    }

    public BlockTicker(boolean universal) {
        this.universal = universal;
    }

    /**
     * Updates the current ticker execution status
     */
    public void update() {
        if (unique) {
            uniqueTick();
            unique = false;
        }
    }

    @Override
    public Optional<IncompatibleItemHandlerException> validate(ZentrixFunItem item) {
        if (!item.getItem().getType().isBlock()) {
            return Optional.of(new IncompatibleItemHandlerException(
                    "Only Materials that are blocks can have a BlockTicker.", item, this));
        }

        if (item instanceof NotPlaceable) {
            return Optional.of(new IncompatibleItemHandlerException(
                    "Only ZentrixFun items that are not marked as 'NotPlaceable' can have a BlockTicker.", item, this));
        }

        return Optional.empty();
    }

    /**
     * This method must be overridden to define whether a Block
     * needs to be run on the main server thread (World Manipulation requires that)
     *
     * @return Whether this task should run on the main server thread
     */
    public abstract boolean isSynchronized();

    /**
     * This method is called every tick for every block
     *
     * @param b
     *            The {@link Block} that was ticked
     * @param item
     *            The corresponding {@link ZentrixFunItem}
     * @param data
     *            The data stored in this {@link Block}
     */
    public void tick(Block b, ZentrixFunItem item, ZentrixFunBlockData data) {
        tick(b, item, new BlockDataConfigWrapper(data));
    }

    /**
     * This method is called every tick for every block
     *
     * @param b
     *            The {@link Block} that was ticked
     * @param item
     *            The corresponding {@link ZentrixFunItem}
     * @param data
     *            The data stored in this {@link Block}
     */
    public void tick(Block b, ZentrixFunItem item, ZentrixFunUniversalData data) {
        // Override this method and fill it with content
    }

    @Deprecated
    public void tick(Block b, ZentrixFunItem item, Config data) {}

    /**
     * This method is called every tick but not per-block and only once.
     */
    public void uniqueTick() {
        // Override this method and fill it with content
    }

    @Override
    public Class<? extends ItemHandler> getIdentifier() {
        return BlockTicker.class;
    }

    /**
     * This method resets the 'unique' flag for {@link BlockTicker#uniqueTick()}
     */
    public void startNewTick() {
        unique = true;
    }
}
