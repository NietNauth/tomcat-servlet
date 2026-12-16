package org.example.thuan.repository;

import org.example.thuan.entity.Account;

import java.sql.SQLException;

public interface AccountRepository {
    Account findByUsername(String username) throws SQLException;
}
