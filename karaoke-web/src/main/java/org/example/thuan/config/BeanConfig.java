package org.example.thuan.config;

import org.example.thuan.repository.AccountRepository;
import org.example.thuan.repository.EmployeeRepository;
import org.example.thuan.repository.impl.AccountRepositoryImpl;
import org.example.thuan.repository.impl.EmployeeRepositoryImpl;
import org.example.thuan.service.AuthService;
import org.example.thuan.service.EmployeeService;
import org.example.thuan.service.impl.AuthServiceImpl;
import org.example.thuan.service.impl.EmployeeServiceImpl;

public final class BeanConfig {
    private static final EmployeeService EMPLOYEE_SERVICE;
    private static final AuthService AUTH_SERVICE;

    static {
        EmployeeRepository employeeRepository = new EmployeeRepositoryImpl();
        EMPLOYEE_SERVICE = new EmployeeServiceImpl(employeeRepository);
        AccountRepository accountRepository = new AccountRepositoryImpl();
        AUTH_SERVICE = new AuthServiceImpl(accountRepository);
    }

    private BeanConfig() {

    }

    public static EmployeeService getEmployeeService() {
        return EMPLOYEE_SERVICE;
    }

    public static AuthService getAuthService() {
        return AUTH_SERVICE;
    }
}
