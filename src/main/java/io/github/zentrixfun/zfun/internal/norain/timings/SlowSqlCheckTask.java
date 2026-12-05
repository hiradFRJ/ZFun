package io.github.zentrixfun.zfun.internal.norain.timings;

import io.github.zentrixfun.zfun.internal.norain.timings.entry.TimingEntry;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.util.Map;
import java.util.function.Supplier;
import java.util.logging.Level;

public class SlowSqlCheckTask implements Runnable {
    private final Supplier<Map<TimingEntry, Long>> statusChecker;

    public SlowSqlCheckTask(Supplier<Map<TimingEntry, Long>> statusChecker) {
        this.statusChecker = statusChecker;
    }

    @Override
    public void run() {
        for (Map.Entry<TimingEntry, Long> mapEntry : statusChecker.get().entrySet()) {
            var entry = mapEntry.getKey();
            var startTime = mapEntry.getValue();

            long elapsedTime = System.currentTimeMillis() - startTime;

            if (elapsedTime > 5000) {
                ZentrixFun.logger().log(Level.WARNING, "Detected slow SQL: {0}", entry.normalize());
                break;
            }
        }
    }
}
