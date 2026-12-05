package io.github.zentrixfun.zfun.internal.xzavier.storage.task;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import javax.annotation.Nonnull;

public class DatabaseThreadFactory implements ThreadFactory {
    private final AtomicInteger threadCount = new AtomicInteger(0);
    private String prefix = "ZF-Database-Thread #";

    public DatabaseThreadFactory() {}

    public DatabaseThreadFactory(String prefix) {
        this.prefix = prefix;
    }

    @Override
    public Thread newThread(@Nonnull Runnable r) {
        Thread t = new Thread(r, prefix + threadCount.getAndIncrement());
        t.setUncaughtExceptionHandler((et, e) ->
                ZentrixFun.logger().log(Level.SEVERE, "A error occurred in database thread " + et.getName(), e));

        return t;
    }
}
