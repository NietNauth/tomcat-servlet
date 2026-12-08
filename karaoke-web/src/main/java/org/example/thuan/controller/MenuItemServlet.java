package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.AppContextListener;
import org.example.thuan.dto.MenuItemForm;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.service.MenuItemService;

import java.io.IOException;
import java.util.Optional;

public class MenuItemServlet extends BaseServlet {
    private MenuItemService menuItemService;

    @Override
    public void init() {
        menuItemService = getBean(AppContextListener.MENU_ITEM_SERVICE, MenuItemService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if ("new".equals(action)) {
            showForm(req, resp, new MenuItemForm(), false);
        } else if ("edit".equals(action)) {
            showEditForm(req, resp);
        } else {
            req.setAttribute("menuPage", menuItemService.findPage(pageRequest(req)));
            render(req, resp, "menu/list");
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
        Optional<MenuItemForm> form = menuItemService.findForm(code);
        if (form.isEmpty()) {
            flashError(req, "Không tìm thấy món " + code);
            redirect(req, resp, "/menu");
            return;
        }
        showForm(req, resp, form.get(), true);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException {
        MenuItemForm form = readForm(req);
        try {
            if (editing) {
                menuItemService.update(form);
            } else {
                menuItemService.create(form);
            }
        } catch (ValidationException e) {
            req.setAttribute("errors", e.getErrors());
            showForm(req, resp, form, editing);
            return;
        }
        flashMessage(req, (editing ? "Đã cập nhật món " : "Đã thêm món ") + form.getCode());
        redirect(req, resp, "/menu");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = param(req, "code");
        try {
            menuItemService.delete(code);
            flashMessage(req, "Đã xóa món " + code);
        } catch (ValidationException e) {
            flashError(req, e.getMessage());
        }
        redirect(req, resp, "/menu");
    }

    private MenuItemForm readForm(HttpServletRequest req) {
        MenuItemForm form = new MenuItemForm();
        form.setCode(param(req, "code"));
        form.setName(param(req, "name"));
        form.setPrice(param(req, "price"));
        return form;
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, MenuItemForm form, boolean editing)
            throws ServletException, IOException {
        req.setAttribute("item", form);
        req.setAttribute("editing", editing);
        render(req, resp, "menu/form");
    }
}
