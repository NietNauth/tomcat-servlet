package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.service.BookingService;
import org.example.thuan.service.RoomService;
import org.example.thuan.service.impl.BookingServiceImpl;
import org.example.thuan.service.impl.RoomServiceImpl;

import java.io.IOException;
import java.sql.SQLException;

public class HomeServlet extends HttpServlet {
    private final RoomService roomService = new RoomServiceImpl();
    private final BookingService bookingService = new BookingServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("rooms", roomService.findAll());
            req.setAttribute("availableCount", roomService.findAvailable().size());
            req.setAttribute("bookingCount", bookingService.findAll().size());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req, resp);
    }
}
