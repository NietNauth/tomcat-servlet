package org.example.thuan.repository.impl;

import org.example.thuan.entity.Employee;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.jdbc.RowMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.EmployeeRepository;

import java.util.Optional;
import java.util.UUID;

public class EmployeeRepositoryImpl implements EmployeeRepository {
    private static final RowMapper<Employee> EMPLOYEE_ROW_MAPPER =  rs -> new Employee(
            UUID.fromString(rs.getString("id")),
            rs.getString("code"),
            rs.getString("name"),
            rs.getString("phone"),
            rs.getString("position"),
            rs.getLong("salary"));

    private final JdbcTemplate jdbc;

    public EmployeeRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Page<Employee> findPage(PageRequest pageRequest) {
        return jdbc.queryPage(
                "SELECT * FROM employee ORDER BY code",
                "SELECT COUNT(*) FROM employee",
                EMPLOYEE_ROW_MAPPER, pageRequest
        );
    }

    @Override
    public Optional<Employee> findByCode(String code) {
        return jdbc.queryOne("SELECT * FROM employee WHERE code = ?", EMPLOYEE_ROW_MAPPER, code);
    }

    @Override
    public void insert(Employee employee) {
        jdbc.update("INSERT INTO employee (id, code, name, phone, position, salary) VALUES (?, ?, ?, ?, ?, ?)",
                employee.getId().toString(), employee.getCode(), employee.getName(), employee.getPhone(), employee.getPosition(), employee.getSalary());
    }

    @Override
    public void update(Employee employee) {
        jdbc.update("UPDATE employee SET name = ?, phone = ?, position = ?, salary = ? WHERE code = ?",
                employee.getName(), employee.getPhone(), employee.getPosition(), employee.getSalary(), employee.getCode());
    }

    @Override
    public void delete(String code) {
        jdbc.update("DELETE FROM employee WHERE code = ?", code);
    }
}
