package io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon;

import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.FIELD_TABLE_METADATA_KEY;
import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.FIELD_TABLE_METADATA_VALUE;
import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.FIELD_TABLE_VERSION;
import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.METADATA_VERSION;
import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.TABLE_NAME_TABLE_INFORMATION;

import io.github.zentrixfun.zfun.internal.norain.timings.entry.SQLEntry;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.IDataSourceAdapter;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataScope;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.FieldKey;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.RecordSet;
import io.github.zentrixfun.zfun.internal.xzavier.storage.patch.DatabasePatch;
import io.github.zentrixfun.zfun.internal.xzavier.storage.patch.DatabasePatchV1;
import io.github.zentrixfun.zfun.internal.xzavier.storage.patch.DatabasePatchV2;
import com.zaxxer.hikari.HikariDataSource;
import io.github.zentrixfun.zfun.implementation.ZentrixFun;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;

public abstract class SqlCommonAdapter<T extends ISqlCommonConfig> implements IDataSourceAdapter<T> {
    protected HikariDataSource ds;
    protected String profileTable, researchTable, backpackTable, bpInvTable;
    protected String blockRecordTable,
            blockDataTable,
            universalRecordTable,
            universalDataTable,
            chunkDataTable,
            blockInvTable,
            universalInvTable;
    protected String tableMetadataTable;
    protected T config;

    @Override
    public void prepare(T config) {
        this.config = config;
        ds = config.createDataSource();
    }

    protected void executeSql(String sql) {
        var entry = new SQLEntry(sql);
        ZentrixFun.getSQLProfiler().recordEntry(entry);
        try (var conn = ds.getConnection()) {
            SqlUtils.execSql(conn, sql);
        } catch (SQLException e) {
            throw new IllegalStateException("An exception thrown while executing sql: " + sql, e);
        } finally {
            ZentrixFun.getSQLProfiler().finishEntry(entry);
        }
    }

    protected List<RecordSet> executeQuery(String sql) {
        var entry = new SQLEntry(sql);
        ZentrixFun.getSQLProfiler().recordEntry(entry);

        try (var conn = ds.getConnection()) {
            return SqlUtils.execQuery(conn, sql);
        } catch (SQLException e) {
            throw new IllegalStateException("An exception thrown while executing sql: " + sql, e);
        } finally {
            ZentrixFun.getSQLProfiler().finishEntry(entry);
        }
    }

    protected String mapTable(DataScope scope) {
        return switch (scope) {
            case PLAYER_PROFILE -> profileTable;
            case BACKPACK_INVENTORY -> bpInvTable;
            case BACKPACK_PROFILE -> backpackTable;
            case PLAYER_RESEARCH -> researchTable;
            case BLOCK_INVENTORY -> blockInvTable;
            case CHUNK_DATA -> chunkDataTable;
            case BLOCK_DATA -> blockDataTable;
            case BLOCK_RECORD -> blockRecordTable;
            case UNIVERSAL_INVENTORY -> universalInvTable;
            case UNIVERSAL_RECORD -> universalRecordTable;
            case UNIVERSAL_DATA -> universalDataTable;
            case TABLE_METADATA -> tableMetadataTable;
            case NONE -> throw new IllegalArgumentException("NONE cannot be a storage data scope!");
        };
    }

    @Override
    public void shutdown() {
        ds.close();
        ds = null;
        profileTable = null;
        researchTable = null;
        backpackTable = null;
        bpInvTable = null;
        blockDataTable = null;
        blockRecordTable = null;
        chunkDataTable = null;
        blockInvTable = null;
        universalInvTable = null;
        universalDataTable = null;
        universalRecordTable = null;
        tableMetadataTable = null;
    }

    public int getDatabaseVersion() {
        if (ZentrixFun.isNewlyInstalled()) {
            return IDataSourceAdapter.DATABASE_VERSION;
        }

        var query = executeQuery(String.format(
                "SELECT (%s) FROM %s WHERE %s='%s';",
                FIELD_TABLE_METADATA_VALUE, tableMetadataTable, FIELD_TABLE_METADATA_KEY, METADATA_VERSION));

        if (query.isEmpty()) {
            try {
                var prefix = config instanceof SqlCommonConfig sqc ? sqc.tablePrefix() : "";
                var fallbackQuery = executeQuery(
                        "SELECT (" + FIELD_TABLE_VERSION + ") FROM " + (prefix + TABLE_NAME_TABLE_INFORMATION));

                if (fallbackQuery.isEmpty()) {
                    return 0;
                }

                return fallbackQuery.get(0).getInt(null);
            } catch (Exception e) {
                return 0;
            }
        } else {
            return query.get(0).getInt(FieldKey.METADATA_VALUE);
        }
    }

    @Override
    public void patch() {
        DatabasePatch patch = null;
        var dbVer = getDatabaseVersion();

        ZentrixFun.logger().log(Level.INFO, "Current database version {0}", new Object[] {dbVer});

        switch (dbVer) {
            case 0 -> patch = new DatabasePatchV1();
            case 1 -> patch = new DatabasePatchV2();
        }

        if (patch == null) {
            return;
        }

        try (var conn = ds.getConnection()) {
        ZentrixFun.logger()
            .log(Level.INFO, "Updating database version to " + patch.getVersion() + ". This may take a moment...");
            var stmt = conn.createStatement();
            patch.updateVersion(stmt, config);
            patch.patch(stmt, config);
            ZentrixFun.logger().log(Level.INFO, "Update completed.");

            if (getDatabaseVersion() != IDataSourceAdapter.DATABASE_VERSION) {
                patch();
            }
        } catch (SQLException e) {
            ZentrixFun.logger().log(Level.SEVERE, "An issue occurred while updating the database!", e);
        }
    }
}
