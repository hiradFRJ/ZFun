package io.github.zentrixfun.zfun.internal.xzavier.storage.patch;

import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.ISqlCommonConfig;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlCommonConfig;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabasePatchV2 extends DatabasePatch {

    public DatabasePatchV2() {
        super(2);
    }

    @Override
    public void patch(Statement stmt, ISqlCommonConfig config) throws SQLException {
        var tablePrefix = config instanceof SqlCommonConfig scc ? scc.tablePrefix() : "";
        stmt.execute("DROP TABLE IF EXISTS " + tablePrefix + SqlConstants.TABLE_NAME_TABLE_INFORMATION);
    }
}
