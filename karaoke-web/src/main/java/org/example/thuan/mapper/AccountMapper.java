package org.example.thuan.mapper;

import org.example.thuan.dto.response.AccountResponse;
import org.example.thuan.entity.Account;

public class AccountMapper {
    private AccountMapper() {

    }

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getUsername(), account.getFullName());
    }
}
