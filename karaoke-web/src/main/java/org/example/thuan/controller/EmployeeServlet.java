package org.example.thuan.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.thuan.config.AppContextListener;
import org.example.thuan.dto.EmployeeForm;
import org.example.thuan.exception.ValidationException;
import org.example.thuan.service.EmployeeService;
import org.example.thuan.service.impl.EmployeeServiceImpl;

import java.io.IOException;
import java.util.Optional;

public class EmployeeServlet extends BaseServlet {
    private EmployeeService employeeService;

    @Override
    public void init() {
        employeeService = getBean(AppContextListener.EMPLOYEE_SERVICE, EmployeeService.class);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if ("new".equals(action)) {
            showForm(req, resp, new EmployeeForm(), false);
        } else if ("edit".equals(action)) {
            showEditForm(req, resp);
        } else {
            req.setAttribute("employeePage", employeeService.findPage(pageRequest(req)));
            render(req, resp, "employees/list");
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
        Optional<EmployeeForm> form = employeeService.findForm(code);
        if (form.isEmpty()) {
            flashError(req, "Không tìm thấy nhân viên " + code);
            redirect(req, resp, "/employees");
            return;
        }
        showForm(req, resp, form.get(), true);
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, boolean editing)
            throws ServletException, IOException {
        EmployeeForm form = readForm(req);
        try {
            if (editing) {
                employeeService.update(form);
            } else {
                employeeService.create(form);
            }
        } catch (ValidationException e) {
            req.setAttribute("errors", e.getErrors());
            showForm(req, resp, form, editing);
            return;
        }
        flashMessage(req, (editing ? "Đã cập nhật nhân viên " : "Đã thêm nhân viên ") + form.getCode());
        redirect(req, resp, "/employees");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String code = param(req, "code");
        try {
            employeeService.delete(code);
            flashMessage(req, "Đã xóa nhân viên " + code);
        } catch (ValidationException e) {
            flashError(req, e.getMessage());
        }
        redirect(req, resp, "/employees");
    }

    private EmployeeForm readForm(HttpServletRequest req) {
        EmployeeForm form = new EmployeeForm();
        form.setCode(param(req, "code"));
        form.setName(param(req, "name"));
        form.setPhone(param(req, "phone"));
        form.setPosition(param(req, "position"));
        form.setSalary(param(req, "salary"));
        return form;
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, EmployeeForm form, boolean editing)
            throws ServletException, IOException {
        req.setAttribute("employee", form);
        req.setAttribute("positions", EmployeeServiceImpl.POSITIONS);
        req.setAttribute("editing", editing);
        render(req, resp, "employees/form");
    }
}
