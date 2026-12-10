package org.example.thuan.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.example.thuan.constant.AppConstants;

import javax.sql.DataSource;

public final class DataSourceConfig {
    private static HikariDataSource dataSource;

    private DataSourceConfig() {
    }

    public static synchronized DataSource getDataSource() {
        if (dataSource == null) {
            dataSource = new HikariDataSource(new HikariConfig(AppConstants.DB_CONFIG_FILE));
        }
        return dataSource;
    }

    public static synchronized void close() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
