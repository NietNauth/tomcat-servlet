package org.example.thuan.dto.response;

import java.io.Serializable;

public class AccountResponse implements Serializable {
    private final String username;
    private final String fullName;

    public AccountResponse(String username, String fullName) {
        this.username = username;
        this.fullName = fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }
}
