package org.example.thuan.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.example.thuan.constant.AppConstants;

public final class DataSourceConfig {
    private static final HikariDataSource DATA_SOURCE;

    private DataSourceConfig() {
    }

    static {
        try {
            DATA_SOURCE = new HikariDataSource(new HikariConfig(AppConstants.DB_CONFIG_FILE));
        } catch (Exception e) {
            throw new RuntimeException("Không tạo được kết nối DB", e);
        }
    }

    public static void close() {
        DATA_SOURCE.close();
    }

    public static HikariDataSource getDataSource() {
        return DATA_SOURCE;
    }

}
