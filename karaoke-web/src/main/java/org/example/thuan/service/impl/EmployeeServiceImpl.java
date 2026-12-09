package org.example.thuan.service.impl;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.mapper.EmployeeMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.EmployeeRepository;
import org.example.thuan.service.EmployeeService;

import java.sql.SQLException;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Page<EmployeeDTO> findPage(PageRequest pageRequest) throws SQLException {
        return employeeRepository.findPage(pageRequest).map(EmployeeMapper::toDTO);
    }
}
