package org.example.thuan.controller.view;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.constant.AppConstants;

import java.io.IOException;

public class EmployeeViewController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType(AppConstants.HTML_CONTENT_TYPE);
        resp.setCharacterEncoding(AppConstants.UTF_8);
        req.getRequestDispatcher("/WEB-INF/views/common/header.html").include(req, resp);
        req.getRequestDispatcher("/WEB-INF/views/common/menu.html").include(req, resp);
        req.getRequestDispatcher("/WEB-INF/views/employees.html").include(req, resp);
        req.getRequestDispatcher("/WEB-INF/views/common/footer.html").include(req, resp);
    }
}
