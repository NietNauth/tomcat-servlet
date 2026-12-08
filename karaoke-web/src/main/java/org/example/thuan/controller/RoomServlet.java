package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.AppContextListener;
import org.example.thuan.dto.RoomForm;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.service.RoomService;

import java.io.IOException;
import java.util.Optional;

public class RoomServlet extends BaseServlet {
    private RoomService roomService;

    @Override
    public void init() {
        roomService = getBean(AppContextListener.ROOM_SERVICE, RoomService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if ("new".equals(action)) {
            showForm(req, resp, new RoomForm(), false);
        } else if ("edit".equals(action)) {
            showEditForm(req, resp);
        } else {
            showList(req, resp);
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

    private void showList(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        boolean onlyAvailable = "available".equals(param(req, "filter"));
        req.setAttribute("roomPage", roomService.findPage(pageRequest(req), onlyAvailable));
        req.setAttribute("filter", onlyAvailable ? "available" : "all");
        render(req, resp, "rooms/list");
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String code = param(req, "code");
        Optional<RoomForm> form = roomService.findForm(code);
        if (form.isEmpty()) {
            flashError(req, "Không tìm thấy phòng " + code);
            redirect(req, resp, "/rooms");
            return;
        }
        showForm(req, resp, form.get(), true);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException {
        RoomForm form = readForm(req);
        try {
            if (editing) {
                roomService.update(form);
            } else {
                roomService.create(form);
            }
        } catch (ValidationException e) {
            req.setAttribute("errors", e.getErrors());
            showForm(req, resp, form, editing);
            return;
        }
        flashMessage(req, (editing ? "Đã cập nhật phòng " : "Đã thêm phòng ") + form.getCode());
        redirect(req, resp, "/rooms");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = param(req, "code");
        try {
            roomService.delete(code);
            flashMessage(req, "Đã xóa phòng " + code);
        } catch (ValidationException e) {
            flashError(req, e.getMessage());
        }
        redirect(req, resp, "/rooms");
    }

    private RoomForm readForm(HttpServletRequest req) {
        RoomForm form = new RoomForm();
        form.setCode(param(req, "code"));
        form.setName(param(req, "name"));
        form.setPrice(param(req, "price"));
        return form;
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, RoomForm form, boolean editing)
            throws ServletException, IOException {
        req.setAttribute("room", form);
        req.setAttribute("editing", editing);
        render(req, resp, "rooms/form");
    }
}
