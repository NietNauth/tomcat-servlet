package org.example.thuan.service;

import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import java.sql.SQLException;

public interface EmployeeService {

    Page<EmployeeDTO> findPage(PageRequest pageRequest) throws SQLException;
}
