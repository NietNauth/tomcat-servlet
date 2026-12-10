package org.example.thuan.dto.response;

public class EmployeeResponse {
    private final String code;
    private final String name;
    private final String phone;
    private final String position;
    private final Long salary;

    public EmployeeResponse(String code, String name, String phone, String position, Long salary) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.position = position;
        this.salary = salary;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getPosition() {
        return position;
    }

    public Long getSalary() {
        return salary;
    }
}
