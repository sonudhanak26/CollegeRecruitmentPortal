package com.crp.servlet;

import com.crp.dao.UserDAO;
import com.crp.model.User;
import com.crp.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="RegisterServlet", urlPatterns={"/register"})
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        String role = req.getParameter("role");
        if (role == null || (!role.equals("ADMIN") && !role.equals("STUDENT"))) role = "STUDENT";

        try {
            UserDAO dao = new UserDAO();
            if (dao.findByEmail(email) != null) {
                req.setAttribute("error", "Email already registered");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }
            User u = new User();
            u.setName(name);
            u.setEmail(email);
            u.setPasswordHash(PasswordUtil.sha256(pass));
            u.setRole(role);
            dao.insert(u);
            resp.sendRedirect("login.jsp?msg=registered");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
