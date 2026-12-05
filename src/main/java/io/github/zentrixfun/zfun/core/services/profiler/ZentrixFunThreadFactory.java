package io.github.zentrixfun.zfun.core.services.profiler;

import java.util.concurrent.ThreadFactory;
import javax.annotation.Nonnull;

/**
 * This is our {@link ThreadFactory} for the {@link ZentrixFunProfiler}.
 * It holds the amount of {@link Thread Threads} we dedicate towards our {@link ZentrixFunProfiler}
 * and provides a naming convention for our {@link Thread Threads}.
 *
 * @author TheBusyBiscuit
 *
 * @see ZentrixFunProfiler
 *
 */
final class ZentrixFunThreadFactory implements ThreadFactory {

    private final int threadCount;

    /**
     * This constructs a new {@link ZentrixFunThreadFactory} with the given {@link Thread} count.
     *
     * @param threadCount The amount of {@link Thread Threads} to provide to the {@link ZentrixFunProfiler}
     */
    ZentrixFunThreadFactory(int threadCount) {
        this.threadCount = threadCount;
    }

    /**
     * This returns the amount of {@link Thread Threads} we dedicate towards
     * the {@link ZentrixFunProfiler}.
     *
     * @return The {@link Thread} count
     */
    int getThreadCount() {
        return threadCount;
    }

    /**
     * This creates a new {@link Thread} for the {@link ZentrixFunProfiler}.
     */
    @Override
    public Thread newThread(@Nonnull Runnable runnable) {
        return new Thread(runnable, "ZentrixFun Profiler");
    }
}
