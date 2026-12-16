package org.example.thuan.service;

import org.example.thuan.dto.response.AccountResponse;

import java.sql.SQLException;

public interface AuthService {
    AccountResponse login(String username, String password) throws SQLException;
}
