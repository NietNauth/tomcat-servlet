package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.thuan.paging.PageRequest;

import java.io.IOException;
import java.util.List;

public abstract class BaseServlet extends HttpServlet {
    private static final int PAGE_SIZE = 10;
    private static final String MESSAGE = "message";
    private static final String ERROR = "error";

    protected <T> T getBean(String name, Class<T> type) {
        return type.cast(getServletContext().getAttribute(name));
    }

    protected String param(HttpServletRequest req, String name) {
        String value = req.getParameter(name);
        return value == null ? "" : value.trim();
    }

    protected PageRequest pageRequest(HttpServletRequest req) {
        try {
            return PageRequest.of(Integer.parseInt(param(req, "page")), PAGE_SIZE);
        } catch (NumberFormatException e) {
            return PageRequest.of(1, PAGE_SIZE);
        }
    }

    protected void render(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        moveFlashToRequest(req);
        req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, resp);
    }

    protected void redirect(HttpServletRequest req, HttpServletResponse resp, String path) throws IOException {
        resp.sendRedirect(req.getContextPath() + path);
    }

    protected void flashMessage(HttpServletRequest req, String text) {
        req.getSession().setAttribute(MESSAGE, text);
    }

    protected void flashError(HttpServletRequest req, String text) {
        req.getSession().setAttribute(ERROR, text);
    }

    private void moveFlashToRequest(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session == null) {
            return;
        }
        for (String key : List.of(MESSAGE, ERROR)) {
            Object value = session.getAttribute(key);
            if (value != null) {
                req.setAttribute(key, value);
                session.removeAttribute(key);
            }
        }
    }
}
