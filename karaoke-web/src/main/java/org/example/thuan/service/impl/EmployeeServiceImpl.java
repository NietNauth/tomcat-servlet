package org.example.thuan.service.impl;

import org.example.thuan.dto.request.EmployeeRequest;
import org.example.thuan.dto.response.EmployeeResponse;
import org.example.thuan.entity.Employee;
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
    public Page<EmployeeResponse> findPage(PageRequest pageRequest) throws SQLException {
        return employeeRepository.findPage(pageRequest).map(EmployeeMapper::toResponse);
    }

    @Override
    public void create(EmployeeRequest req) throws SQLException {
        validate(req);
        employeeRepository.insert(EmployeeMapper.toEntity(req));
    }

    @Override
    public void update(EmployeeRequest req) throws SQLException {
        validate(req);
        if (!employeeRepository.update(EmployeeMapper.toEntity(req))) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }
    }

    @Override
    public void delete(String code) throws SQLException {
        if (!employeeRepository.delete(code)) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên để xóa");
        }
    }

    private void validate(EmployeeRequest req) {
        if (isBlank(req.getCode()) || isBlank(req.getName()) || isBlank(req.getPhone()) || isBlank(req.getPosition())) {
            throw new IllegalArgumentException("Vui lòng nhập đầy đủ thông tin");
        }

        if (req.getSalary() == null || req.getSalary() < 0) {
            throw new IllegalArgumentException("Vui lòng nhập lương và không được nhập số âm");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    @Override
    public EmployeeResponse findByCode(String code) throws SQLException {
        if (isBlank(code)) {
            throw new IllegalArgumentException("Vui lòng nhập mã nhân viên");
        }
        Employee employee = employeeRepository.findByCode(code.trim());
        if (employee == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên với mã: " + code);
        }
        return EmployeeMapper.toResponse(employee);
    }

}
