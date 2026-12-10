package org.example.thuan.mapper;

import java.util.UUID;

import org.example.thuan.dto.request.EmployeeRequest;
import org.example.thuan.dto.response.EmployeeResponse;
import org.example.thuan.entity.Employee;

public class EmployeeMapper {

    private EmployeeMapper() {
    }

    public static EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(employee.getCode(), employee.getName(), employee.getPhone(),
                employee.getPosition(), employee.getSalary());
    }

    public static Employee toEntity(EmployeeRequest req) {
        return new Employee(UUID.randomUUID(), req.getCode().trim(), req.getName().trim(),
                req.getPhone().trim(), req.getPosition().trim(), req.getSalary());
    }
}
