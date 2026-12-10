package org.example.thuan.controller.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.DataSourceConfig;
import org.example.thuan.constant.AppConstants;
import org.example.thuan.dto.request.EmployeeRequest;
import org.example.thuan.dto.response.EmployeeResponse;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;
import org.example.thuan.repository.impl.EmployeeRepositoryImpl;
import org.example.thuan.service.EmployeeService;
import org.example.thuan.service.impl.EmployeeServiceImpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class EmployeeController extends HttpServlet {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final EmployeeService employeeService;

    public EmployeeController() {
        employeeService = new EmployeeServiceImpl(new EmployeeRepositoryImpl(DataSourceConfig.getDataSource()));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Page<EmployeeResponse> page;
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
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EmployeeRequest request = objectMapper.readValue(req.getReader(), EmployeeRequest.class);
        try {
            employeeService.create(request);
            resp.setStatus(HttpServletResponse.SC_CREATED);
        } catch (IllegalArgumentException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (SQLIntegrityConstraintViolationException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, "Mã nhân viên đã tồn tại");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EmployeeRequest request = objectMapper.readValue(req.getReader(), EmployeeRequest.class);
        try {
            employeeService.update(request);
            resp.setStatus(HttpServletResponse.SC_OK);
        } catch (IllegalArgumentException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String code = req.getParameter("code");
        try {
            employeeService.delete(code);
            resp.setStatus(HttpServletResponse.SC_OK);
        } catch (IllegalArgumentException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    public void destroy() {
        DataSourceConfig.close();
    }

    private int readPage(HttpServletRequest req) {
        try {
            return Integer.parseInt(req.getParameter("page"));
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    private void writeError(HttpServletResponse resp, int status, String message) throws IOException {
        resp.setStatus(status);
        resp.setContentType(AppConstants.JSON_CONTENT_TYPE);
        resp.setCharacterEncoding(AppConstants.UTF_8);
        objectMapper.writeValue(resp.getWriter(), message);
    }
}
