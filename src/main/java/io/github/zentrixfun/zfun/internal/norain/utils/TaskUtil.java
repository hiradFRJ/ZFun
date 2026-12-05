package io.github.zentrixfun.zfun.internal.norain.utils;

import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;

@UtilityClass
public class TaskUtil {
    @SneakyThrows
    public void runSyncMethod(Runnable runnable) {
        if (Bukkit.isPrimaryThread()) {
            runnable.run();
        } else {
            ZentrixFun.runSync(runnable);
        }
    }

    @SneakyThrows
    public <T> T runSyncMethod(Callable<T> callable) {
        if (Bukkit.isPrimaryThread()) {
            return callable.call();
        } else {
            try {
                return Bukkit.getScheduler()
                        .callSyncMethod(ZentrixFun.instance(), callable)
                        .get(1, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                ZentrixFun.logger().log(Level.WARNING, "Timeout when executing sync method", e);
                return null;
            }
        }
    }
}
