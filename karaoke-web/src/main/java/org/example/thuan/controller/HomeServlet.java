package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.AppContextListener;
import org.example.thuan.service.BookingService;
import org.example.thuan.service.RoomService;

import java.io.IOException;

public class HomeServlet extends BaseServlet {
    private RoomService roomService;
    private BookingService bookingService;

    @Override
    public void init() {
        roomService = getBean(AppContextListener.ROOM_SERVICE, RoomService.class);
        bookingService = getBean(AppContextListener.BOOKING_SERVICE, BookingService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("rooms", roomService.findAll());
        req.setAttribute("availableCount", roomService.countAvailable());
        req.setAttribute("bookingCount", bookingService.count());
        render(req, resp, "home");
    }
}
