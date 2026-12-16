package org.example.thuan.repository;

import org.example.thuan.entity.Employee;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.sql.SQLException;

public interface EmployeeRepository {

    /**
     *
     * @param pageRequest
     * @return
     * @throws SQLException
     */
    Page<Employee> findPage(PageRequest pageRequest) throws SQLException;

    void insert(Employee employee) throws SQLException;

    boolean update(Employee employee) throws SQLException;

    boolean delete(String code) throws SQLException;

    Employee findByCode(String code) throws SQLException;
}
