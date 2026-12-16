package org.example.thuan.controller.api;

import java.io.IOException;
import java.sql.SQLException;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.thuan.config.BeanConfig;
import org.example.thuan.constant.AppConstants;
import org.example.thuan.dto.request.AccountRequest;
import org.example.thuan.dto.response.AccountResponse;
import org.example.thuan.service.AuthService;

public class AuthController extends HttpServlet {
    private final ObjectMapper mapper = new ObjectMapper();
    private final AuthService authService;

    public AuthController(){
        authService = BeanConfig.getAuthService();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        AccountRequest request = mapper.readValue(req.getReader(), AccountRequest.class);
        try {
            AccountResponse accountResponse = authService.login(request.getUsername(), request.getPassword());
            HttpSession oldSession = req.getSession(false);
            if(oldSession != null){
                oldSession.invalidate();
            }
            req.getSession().setAttribute(AppConstants.SESSION_ACCOUNT, accountResponse);
            resp.setContentType(AppConstants.JSON_CONTENT_TYPE);
            resp.setCharacterEncoding(AppConstants.UTF_8);
            mapper.writeValue(resp.getWriter(), accountResponse);
        } catch (IllegalArgumentException e) {
            writeError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void writeError(HttpServletResponse resp, int status, String message) throws IOException {
        resp.setStatus(status);
        resp.setContentType(AppConstants.JSON_CONTENT_TYPE);
        resp.setCharacterEncoding(AppConstants.UTF_8);
        mapper.writeValue(resp.getWriter(), message);
    }
}
