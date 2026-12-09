package org.example.thuan.repository.impl;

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
    private static final String FIND_PAGE = "SELECT * FROM employee ORDER BY code LIMIT ? OFFSET ?";
    private static final String COUNT = "SELECT COUNT(*) FROM employee";

    private final DataSource dataSource;

    public EmployeeRepositoryImpl(DataSource dataSource) {
        this.dataSource = dataSource;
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
}
