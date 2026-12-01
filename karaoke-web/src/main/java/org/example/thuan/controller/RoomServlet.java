package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.service.RoomService;
import org.example.thuan.service.impl.RoomServiceImpl;
import org.example.thuan.model.Room;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
//TODO xem lai viec su dụng session, và attribute trong request cung nhu session, cung nhu cac lenh chuyen trang.
public class RoomServlet extends HttpServlet {
    private final RoomService roomService = new RoomServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(req, resp, new Room(), false, new ArrayList<>());
            } else if ("edit".equals(action)) {
                Room room = roomService.findByCode(req.getParameter("code"));
                if (room == null) {
                    req.getSession().setAttribute("error", "Không tìm thấy phòng");
                    resp.sendRedirect(req.getContextPath() + "/rooms");
                    return;
                }
                showForm(req, resp, room, true, new ArrayList<>());
            } else {
                boolean onlyAvailable = "available".equals(req.getParameter("filter"));
                req.setAttribute("rooms", onlyAvailable ? roomService.findAvailable() : roomService.findAll());
                req.setAttribute("filter", onlyAvailable ? "available" : "all");
                req.getRequestDispatcher("/WEB-INF/views/rooms/list.jsp").forward(req, resp);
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

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException, SQLException {
        String code = req.getParameter("code").trim().toUpperCase();
        String name = req.getParameter("name").trim();
        String priceText = req.getParameter("price").trim();

        Room room = new Room();
        room.setCode(code);
        room.setName(name);

        List<String> errors = new ArrayList<>();
        if (!code.matches("P\\d{3}")) {
            errors.add("Mã phòng phải có dạng P + 3 chữ số (VD: P101)");
        } else if (!editing && roomService.findByCode(code) != null) {
            errors.add("Mã phòng " + code + " đã tồn tại");
        }
        if (name.isEmpty()) {
            errors.add("Tên phòng không được để trống");
        }
        try {
            room.setPrice(Long.parseLong(priceText));
            if (room.getPrice() <= 0) {
                errors.add("Giá phòng phải lớn hơn 0");
            }
        } catch (NumberFormatException e) {
            errors.add("Giá phòng phải là số");
        }

        if (!errors.isEmpty()) {
            showForm(req, resp, room, editing, errors);
            return;
        }

        if (editing) {
            roomService.update(room);
            req.getSession().setAttribute("message", "Đã cập nhật phòng " + code);
        } else {
            Room newRoom = new Room(code, name, room.getPrice());
            roomService.insert(newRoom);
            req.getSession().setAttribute("message", "Đã thêm phòng " + code);
        }
        resp.sendRedirect(req.getContextPath() + "/rooms");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException, SQLException {
        String code = req.getParameter("code");
        Room room = roomService.findByCode(code);
        if (room == null) {
            req.getSession().setAttribute("error", "Không tìm thấy phòng " + code);
        } else if (room.isOccupied()) {
            req.getSession().setAttribute("error", "Phòng " + code + " đang có khách, không thể xóa");
        } else {
            roomService.delete(code);
            req.getSession().setAttribute("message", "Đã xóa phòng " + code);
        }
        resp.sendRedirect(req.getContextPath() + "/rooms");
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Room room, boolean editing,
                          List<String> errors) throws ServletException, IOException {
        req.setAttribute("room", room);
        req.setAttribute("editing", editing);
        req.setAttribute("errors", errors);
        req.getRequestDispatcher("/WEB-INF/views/rooms/form.jsp").forward(req, resp);
    }
}
