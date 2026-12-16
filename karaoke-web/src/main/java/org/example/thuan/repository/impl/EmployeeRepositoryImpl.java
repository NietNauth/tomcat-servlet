package org.example.thuan.repository.impl;

import org.example.thuan.config.DataSourceConfig;
import org.example.thuan.entity.Employee;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.EmployeeRepository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class EmployeeRepositoryImpl implements EmployeeRepository {
    private static final String FIND_PAGE = "SELECT * FROM employee ORDER BY created_at DESC, code DESC LIMIT ? OFFSET ?";
    private static final String COUNT = "SELECT COUNT(*) FROM employee";
    private static final String INSERT = "INSERT INTO employee (id, code, name, phone, position, salary) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE employee SET name = ?, phone = ?, position = ?, salary = ? WHERE code = ?";
    private static final String DELETE = "DELETE FROM employee WHERE code = ?";
    private static final String FIND_BY_CODE = "SELECT * FROM employee WHERE code = ?";

    private final DataSource dataSource;

    public EmployeeRepositoryImpl() {
        this.dataSource = DataSourceConfig.getDataSource();
    }

    @Override
    public Page<Employee> findPage(PageRequest pageRequest) throws SQLException {
        try (Connection conn = dataSource.getConnection()) {
            List<Employee> employees = new ArrayList<>();
            try (PreparedStatement ps = conn.prepareStatement(FIND_PAGE)) {
                ps.setInt(1, pageRequest.getSize());
                ps.setInt(2, pageRequest.getOffset());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        employees.add(mapRow(rs));
                    }
                }
            }
            return new Page<>(employees, pageRequest, count(conn));
        }
    }

    private long count(Connection conn) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(COUNT);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getLong(1);
        }
    }

    private Employee mapRow(ResultSet rs) throws SQLException {
        return new Employee(
                UUID.fromString(rs.getString("id")),
                rs.getString("code"),
                rs.getString("name"),
                rs.getString("phone"),
                rs.getString("position"),
                rs.getLong("salary"));
    }

    @Override
    public void insert(Employee employee) throws SQLException {
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(INSERT)) {
            ps.setString(1, employee.getId().toString());
            ps.setString(2, employee.getCode());
            ps.setString(3, employee.getName());
            ps.setString(4, employee.getPhone());
            ps.setString(5, employee.getPosition());
            ps.setLong(6, employee.getSalary());
            ps.executeUpdate();
        }
    }

    @Override
    public boolean update(Employee employee) throws SQLException {
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getPhone());
            ps.setString(3, employee.getPosition());
            ps.setLong(4, employee.getSalary());
            ps.setString(5, employee.getCode());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean delete(String code) throws SQLException {
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(DELETE)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Employee findByCode(String code) throws SQLException {
        try (Connection conn = dataSource.getConnection();
                PreparedStatement ps = conn.prepareStatement(FIND_BY_CODE)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        }
    }
}
