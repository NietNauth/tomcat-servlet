package org.example.thuan.repository;

import org.example.thuan.entity.Employee;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.Optional;

public interface EmployeeRepository {
    Page<Employee> findPage(PageRequest pageRequest);

    Optional<Employee> findByCode(String code);

    void insert(Employee employee);

    void update(Employee employee);

    void delete(String code);
}
