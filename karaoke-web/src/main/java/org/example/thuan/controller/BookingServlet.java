package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.AppContextListener;
import org.example.thuan.dto.BookingDTO;
import org.example.thuan.dto.BookingForm;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.service.BookingService;

import java.io.IOException;
import java.util.Optional;

public class BookingServlet extends BaseServlet {
    private BookingService bookingService;

    @Override
    public void init() {
        bookingService = getBean(AppContextListener.BOOKING_SERVICE, BookingService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if ("new".equals(action)) {
            showForm(req, resp, bookingService.newForm(), false);
        } else if ("edit".equals(action)) {
            showEditForm(req, resp);
        } else {
            req.setAttribute("bookingPage", bookingService.findPage(pageRequest(req)));
            render(req, resp, "bookings/list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if ("delete".equals(action)) {
            delete(req, resp);
        } else {
            save(req, resp, "update".equals(action));
        }
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String code = param(req, "code");
        Optional<BookingForm> form = bookingService.findForm(code);
        if (form.isEmpty()) {
            flashError(req, "Không tìm thấy đơn " + code);
            redirect(req, resp, "/bookings");
            return;
        }
        showForm(req, resp, form.get(), true);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException {
        BookingForm form = readForm(req);
        String code;
        try {
            if (editing) {
                bookingService.update(form);
                code = form.getCode();
            } else {
                code = bookingService.create(form);
            }
        } catch (ValidationException e) {
            req.setAttribute("errors", e.getErrors());
            showForm(req, resp, form, editing);
            return;
        }
        flashMessage(req, (editing ? "Đã cập nhật đơn " : "Đã tạo đơn ") + code);
        redirect(req, resp, "/bookings");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = param(req, "code");
        try {
            BookingDTO deleted = bookingService.delete(code);
            flashMessage(req, "Đã xóa đơn " + code + " và trả phòng " + deleted.getRoomCode());
        } catch (ValidationException e) {
            flashError(req, e.getMessage());
        }
        redirect(req, resp, "/bookings");
    }

    private BookingForm readForm(HttpServletRequest req) {
        BookingForm form = new BookingForm();
        form.setCode(param(req, "code"));
        form.setRoomCode(param(req, "roomCode"));
        form.setCustomerName(param(req, "customerName"));
        form.setDate(param(req, "date"));
        form.setTime(param(req, "time"));
        return form;
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, BookingForm form, boolean editing)
            throws ServletException, IOException {
        req.setAttribute("booking", form);
        req.setAttribute("rooms", bookingService.findRoomOptions(editing ? form.getCode() : null));
        req.setAttribute("editing", editing);
        render(req, resp, "bookings/form");
    }
}
