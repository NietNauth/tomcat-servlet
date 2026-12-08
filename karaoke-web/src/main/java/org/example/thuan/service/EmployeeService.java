package org.example.thuan.service;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.dto.EmployeeForm;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.util.Optional;

public interface EmployeeService {
    Page<EmployeeDTO> findPage(PageRequest pageRequest);

    Optional<EmployeeForm> findForm(String code);

    void create(EmployeeForm employeeForm);

    void update(EmployeeForm employeeForm);

    void delete(String code);
}
