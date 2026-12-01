package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.service.BookingService;
import org.example.thuan.service.RoomService;
import org.example.thuan.service.impl.BookingServiceImpl;
import org.example.thuan.service.impl.RoomServiceImpl;
import org.example.thuan.model.Booking;
import org.example.thuan.model.Room;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class BookingServlet extends HttpServlet {
    private final BookingService bookingService = new BookingServiceImpl();
    private final RoomService roomService = new RoomServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                Booking booking = new Booking();
                booking.setDate(LocalDate.now());
                showForm(req, resp, booking, false, new ArrayList<>());
            } else if ("edit".equals(action)) {
                Booking booking = bookingService.findByCode(req.getParameter("code"));
                if (booking == null) {
                    req.getSession().setAttribute("error", "Không tìm thấy đơn");
                    resp.sendRedirect(req.getContextPath() + "/bookings");
                    return;
                }
                showForm(req, resp, booking, true, new ArrayList<>());
            } else {
                req.setAttribute("bookings", bookingService.findAll());
                req.getRequestDispatcher("/WEB-INF/views/bookings/list.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                delete(req, resp);
            } else {
                save(req, resp, "update".equals(action));
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    //TODO ham qua dai. logic day xuong servive  1 hàm khong dai qua 1 man hinh, khong nhan qua 7 tham so.
    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException, SQLException {
        String code = req.getParameter("code").trim().toUpperCase();
        String roomCode = req.getParameter("roomCode");
        String customerCode = req.getParameter("customerCode").trim().toUpperCase();

        Booking booking = new Booking();
        booking.setCode(code);
        booking.setRoomCode(roomCode);
        booking.setCustomerCode(customerCode);

        List<String> errors = new ArrayList<>();
        Booking oldBooking = bookingService.findByCode(code);
        if (!code.matches("HD\\d{3}")) {
            errors.add("Mã hóa đơn phải có dạng HD + 3 chữ số (VD: HD001)");
        } else if (!editing && oldBooking != null) {
            errors.add("Mã hóa đơn " + code + " đã tồn tại");
        } else if (editing && oldBooking == null) {
            errors.add("Không tìm thấy đơn " + code);
        }
        if (roomCode == null || roomCode.isEmpty()) {
            errors.add("Hãy chọn phòng");
        }
        if (customerCode.isEmpty()) {
            errors.add("Mã khách hàng không được để trống");
        }
        try {
            booking.setDate(LocalDate.parse(req.getParameter("date")));
        } catch (DateTimeParseException e) {
            errors.add("Ngày đặt không hợp lệ");
        }
        try {
            booking.setTime(LocalTime.parse(req.getParameter("time")));
        } catch (DateTimeParseException e) {
            errors.add("Giờ đặt không hợp lệ");
        }

        if (!errors.isEmpty()) {
            showForm(req, resp, booking, editing, errors);
            return;
        }

        boolean success;
        if (editing) {
            success = bookingService.update(booking, oldBooking.getRoomCode());
        } else {
            Booking newBooking = new Booking(code, roomCode, customerCode, booking.getDate(), booking.getTime());
            success = bookingService.insert(newBooking);
        }

        if (!success) {
            errors.add("Phòng " + roomCode + " đang có khách");
            showForm(req, resp, booking, editing, errors);
            return;
        }

        req.getSession().setAttribute("message", (editing ? "Đã cập nhật đơn " : "Đã tạo đơn ") + code);
        resp.sendRedirect(req.getContextPath() + "/bookings");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException, SQLException {
        String code = req.getParameter("code");
        Booking booking = bookingService.findByCode(code);
        if (booking == null) {
            req.getSession().setAttribute("error", "Không tìm thấy đơn " + code);
        } else {
            bookingService.delete(booking);
            req.getSession().setAttribute("message", "Đã xóa đơn " + code + " và trả phòng " + booking.getRoomCode());
        }
        resp.sendRedirect(req.getContextPath() + "/bookings");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Booking booking, boolean editing,
                          List<String> errors) throws ServletException, IOException, SQLException {
        List<Room> rooms = roomService.findAvailable();
        if (editing) {
            Booking original = bookingService.findByCode(booking.getCode());
            if (original != null) {
                Room currentRoom = roomService.findByCode(original.getRoomCode());
                if (currentRoom != null && currentRoom.isOccupied()) {
                    rooms.add(0, currentRoom);
                }
            }
        }
        req.setAttribute("booking", booking);
        req.setAttribute("rooms", rooms);
        req.setAttribute("editing", editing);
        req.setAttribute("errors", errors);
        req.getRequestDispatcher("/WEB-INF/views/bookings/form.jsp").forward(req, resp);
    }
}
