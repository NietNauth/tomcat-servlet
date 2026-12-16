package org.example.thuan.repository.impl;

import org.example.thuan.config.DataSourceConfig;
import org.example.thuan.entity.Account;
import org.example.thuan.repository.AccountRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class AccountRepositoryImpl implements AccountRepository {
    private static final String FIND_BY_USERNAME = "SELECT * FROM account WHERE username = ?";

    private final DataSource dataSource;

    public AccountRepositoryImpl() {
        this.dataSource = DataSourceConfig.getDataSource();
    }

    @Override
    public Account findByUsername(String username) throws SQLException {
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(FIND_BY_USERNAME)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Account(UUID.fromString(rs.getString("id")), rs.getString("username"),
                            rs.getString("password"), rs.getString("full_name"));
                }
                return null;
            }
        }
    }
}
