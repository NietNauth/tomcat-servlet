package org.example.thuan.mapper;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.dto.EmployeeForm;
import org.example.thuan.entity.Employee;

public class EmployeeMapper {
    private EmployeeMapper(){
    }

    public static EmployeeDTO toDTO(Employee employee){
        return new EmployeeDTO(employee.getCode(), employee.getName(), employee.getPhone(), employee.getPosition(), employee.getSalary());
    }

    public static EmployeeForm toForm(Employee employee){
        EmployeeForm form = new EmployeeForm();
        form.setCode(employee.getCode());
        form.setName(employee.getName());
        form.setPhone(employee.getPhone());
        form.setPosition(employee.getPosition());
        form.setSalary(String.valueOf(employee.getSalary()));
        return form;
    }
}
