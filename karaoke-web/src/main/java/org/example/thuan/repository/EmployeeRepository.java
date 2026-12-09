package org.example.thuan.repository;

import org.example.thuan.entity.Employee;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.sql.SQLException;

public interface EmployeeRepository {

    Page<Employee> findPage(PageRequest pageRequest) throws SQLException;
}
