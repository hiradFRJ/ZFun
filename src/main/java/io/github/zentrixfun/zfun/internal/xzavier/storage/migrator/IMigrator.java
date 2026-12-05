package io.github.zentrixfun.zfun.internal.xzavier.storage.migrator;

public interface IMigrator {
    boolean hasOldData();

    MigrateStatus migrateData();

    default String getName() {
        return this.getClass().getSimpleName();
    }
}
