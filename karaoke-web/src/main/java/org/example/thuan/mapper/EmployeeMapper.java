package org.example.thuan.mapper;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.entity.Employee;

public class EmployeeMapper {

    private EmployeeMapper() {
    }

    public static EmployeeDTO toDTO(Employee employee) {
        return new EmployeeDTO(employee.getCode(), employee.getName(), employee.getPhone(),
                employee.getPosition(), employee.getSalary());
    }
}
