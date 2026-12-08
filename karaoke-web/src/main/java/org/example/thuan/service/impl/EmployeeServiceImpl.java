package org.example.thuan.service.impl;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.dto.EmployeeForm;
import org.example.thuan.entity.Employee;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.mapper.EmployeeMapper;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.EmployeeRepository;
import org.example.thuan.service.EmployeeService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class EmployeeServiceImpl implements EmployeeService {
    public static final List<String> POSITIONS = List.of("Quản lý", "Thu ngân", "Phục vụ");

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Page<EmployeeDTO> findPage(PageRequest pageRequest) {
        return employeeRepository.findPage(pageRequest).map(EmployeeMapper::toDTO);
    }

    @Override
    public Optional<EmployeeForm> findForm(String code) {
        return employeeRepository.findByCode(code).map(EmployeeMapper::toForm);
    }

    @Override
    public void create(EmployeeForm employeeForm) {
        normalize(employeeForm);
        List<String> errors = validate(employeeForm);
        if (errors.isEmpty() && employeeRepository.findByCode(employeeForm.getCode()).isPresent()) {
            errors.add("Mã nhân viên " + employeeForm.getCode() + " đã tồn tại");
        }
        ValidationException.throwIfAny(errors);
        employeeRepository.insert(new Employee(UUID.randomUUID(), employeeForm.getCode(), employeeForm.getName(),
                employeeForm.getPhone(), employeeForm.getPosition(), parseLong(employeeForm.getSalary())));
    }

    @Override
    public void update(EmployeeForm employeeForm) {
        normalize(employeeForm);
        ValidationException.throwIfAny(validate(employeeForm));
        Employee employee = getEmployee(employeeForm.getCode());
        employee.setName(employeeForm.getName());
        employee.setPhone(employeeForm.getPhone());
        employee.setPosition(employeeForm.getPosition());
        employee.setSalary(parseLong(employeeForm.getSalary()));
        employeeRepository.update(employee);
    }

    @Override
    public void delete(String code) {
        getEmployee(code);
        employeeRepository.delete(code);
    }

    private Employee getEmployee(String code) {
        return employeeRepository.findByCode(code)
                .orElseThrow(() -> new ValidationException("Không tìm thấy nhân viên " + code));
    }

    private void normalize(EmployeeForm employeeForm) {
        employeeForm.setCode(employeeForm.getCode().toUpperCase());
    }

    private List<String> validate(EmployeeForm form) {
        List<String> errors = new ArrayList<>();
        if (!form.getCode().matches("NV\\d{3}")) {
            errors.add("Mã nhân viên phải có dạng NV + 3 chữ số (VD: NV001)");
        }
        if (form.getName().isEmpty()) {
            errors.add("Tên nhân viên không được để trống");
        }
        if (!form.getPhone().matches("0\\d{9}")) {
            errors.add("Số điện thoại phải gồm 10 số, bắt đầu bằng 0");
        }
        if (!POSITIONS.contains(form.getPosition())) {
            errors.add("Hãy chọn chức vụ");
        }
        Long salary = parseLong(form.getSalary());
        if (salary == null) {
            errors.add("Lương phải là số");
        } else if (salary <= 0) {
            errors.add("Lương phải lớn hơn 0");
        }
        return errors;
    }

    private Long parseLong(String text) {
        try {
            return Long.parseLong(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
