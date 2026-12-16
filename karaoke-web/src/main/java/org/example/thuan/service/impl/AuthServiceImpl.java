package org.example.thuan.service.impl;

import org.example.thuan.dto.response.AccountResponse;
import org.example.thuan.entity.Account;
import org.example.thuan.mapper.AccountMapper;
import org.example.thuan.repository.AccountRepository;
import org.example.thuan.service.AuthService;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;

public class AuthServiceImpl implements AuthService {
    private final AccountRepository accountRepository;

    public AuthServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountResponse login(String username, String password) throws SQLException {
        if (isBlank(username) || isBlank(password)) {
            throw new IllegalArgumentException("Vui lòng nhập tên đăng nhập và mật khẩu");
        }
        Account account = accountRepository.findByUsername(username.trim());
        if (account == null || !BCrypt.checkpw(password, account.getPassword())) {
            throw new IllegalArgumentException("Sai tên đăng nhập hoặc mật khẩu");
        }
        return AccountMapper.toResponse(account);
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
