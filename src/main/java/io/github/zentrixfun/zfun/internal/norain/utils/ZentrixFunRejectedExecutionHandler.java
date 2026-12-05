package io.github.zentrixfun.zfun.internal.norain.utils;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;

public class ZentrixFunRejectedExecutionHandler implements RejectedExecutionHandler {
    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        var name = executor instanceof ZentrixFunPoolExecutor
                ? ((ZentrixFunPoolExecutor) executor).getName()
                : executor.getClass().getSimpleName();

        ZentrixFun.logger().log(Level.WARNING, "A task was rejected from " + name + ", use fallback thread.");
        ZentrixFun.getThreadService().newThread(ZentrixFun.instance(), "Fallback-Service", r);
    }
}
