package org.example.thuan.controller.view;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class EmployeeViewController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("content", "/WEB-INF/views/employee/list.jsp");
        req.getRequestDispatcher("/WEB-INF/views/layouts/main.jsp").forward(req, resp);
    }
}
