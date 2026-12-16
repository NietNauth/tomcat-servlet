package org.example.thuan.service;

import org.example.thuan.dto.request.EmployeeRequest;
import org.example.thuan.dto.response.EmployeeResponse;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.sql.SQLException;

public interface EmployeeService {

    Page<EmployeeResponse> findPage(PageRequest pageRequest) throws SQLException;

    void create(EmployeeRequest req) throws SQLException;

    void update(EmployeeRequest req) throws SQLException;

    void delete(String code) throws SQLException;

    EmployeeResponse findByCode(String code) throws SQLException;

}
