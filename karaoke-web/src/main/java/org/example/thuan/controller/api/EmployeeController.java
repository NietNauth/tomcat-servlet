package org.example.thuan.controller.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.constant.AppConstants;
import org.example.thuan.dto.EmployeeDTO;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.impl.EmployeeRepositoryImpl;
import org.example.thuan.service.EmployeeService;
import org.example.thuan.service.impl.EmployeeServiceImpl;

import java.io.IOException;
import java.sql.SQLException;

public class EmployeeController extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final HikariDataSource dataSource;
    private final EmployeeService employeeService;

    public EmployeeController() {
        dataSource = new HikariDataSource(new HikariConfig(AppConstants.DB_CONFIG_FILE));
        employeeService = new EmployeeServiceImpl(new EmployeeRepositoryImpl(dataSource));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Page<EmployeeDTO> page;
        try {
            page = employeeService.findPage(PageRequest.of(readPage(req), AppConstants.PAGE_SIZE));
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        resp.setContentType(AppConstants.JSON_CONTENT_TYPE);
        resp.setCharacterEncoding(AppConstants.UTF_8);
        objectMapper.writeValue(resp.getWriter(), page);
    }

    @Override
    public void destroy() {
        dataSource.close();
    }

    private int readPage(HttpServletRequest req) {
        try {
            return Integer.parseInt(req.getParameter("page"));
        } catch (NumberFormatException e) {
            return 1;
        }
    }
}
