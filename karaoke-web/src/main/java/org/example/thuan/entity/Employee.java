package org.example.thuan.entity;

import java.util.UUID;

public class Employee {
    private UUID id;
    private String code;
    private String name;
    private String phone;
    private String position;
    private Long salary;

    public Employee(){

    }

    public Employee(UUID id, String code, String name, String phone, String position, Long salary) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.position = position;
        this.salary = salary;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Long getSalary() {
        return salary;
    }

    public void setSalary(Long salary) {
        this.salary = salary;
    }
}
