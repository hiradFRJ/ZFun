package io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.postgresql;

import io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon.SqlCommonConfig;

public class PostgreSqlConfig extends SqlCommonConfig {
    public PostgreSqlConfig(
            String host,
            int port,
            String database,
            String tablePrefix,
            String user,
            String passwd,
            boolean useSsl,
            int maxConnection) {
        super(host, port, database, tablePrefix, user, passwd, useSsl, maxConnection);
    }

    @Override
    public String jdbcUrl() {
        return "jdbc:postgresql://" + host + ":" + port + "/" + database + "?ssl=" + useSsl;
    }

    @Override
    public String driver() {
        return "org.postgresql.Driver";
    }
}
