package io.github.zentrixfun.zfun.internal.xzavier.storage.adapter.sqlcommon;

import com.zaxxer.hikari.HikariDataSource;

public interface ISqlCommonConfig {
    String driver();

    String jdbcUrl();

    HikariDataSource createDataSource();
}
