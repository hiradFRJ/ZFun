package io.github.zentrixfun.zfun.internal.xzavier.storage.patch;

import static io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlConstants.FIELD_INVENTORY_ITEM;

import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.mysql.MysqlConfig;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.ISqlCommonConfig;
import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlUtils;
import io.github.zentrixfun.zfun.internal.xzavier.storage.common.DataScope;
import java.sql.SQLException;
import java.sql.SQLSyntaxErrorException;
import java.sql.Statement;

public class DatabasePatchV1 extends DatabasePatch {
    public DatabasePatchV1() {
        super(1);
    }

    @Override
    public void patch(Statement stmt, ISqlCommonConfig config) throws SQLException {
        if (config instanceof MysqlConfig mysqlConf) {
            var uniInvTable = SqlUtils.mapTable(DataScope.UNIVERSAL_INVENTORY, mysqlConf.tablePrefix());

            try {
                stmt.execute("SELECT * FROM " + uniInvTable + " LIMIT 1");
            } catch (SQLSyntaxErrorException ignored) {
                return;
            }

            stmt.execute("ALTER TABLE " + uniInvTable + " MODIFY COLUMN " + FIELD_INVENTORY_ITEM + " TEXT;");
        }
    }
}
