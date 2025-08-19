package com.crp.servlet;

import com.crp.dao.UserDAO;
import com.crp.model.User;
import com.crp.util.PasswordUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="LoginServlet", urlPatterns={"/login"})
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        try {
            UserDAO dao = new UserDAO();
            User u = dao.findByEmail(email);
            if (u != null && u.getPasswordHash().equals(PasswordUtil.sha256(pass))) {
                HttpSession session = req.getSession();
                session.setAttribute("user", u);
                if ("ADMIN".equals(u.getRole())) {
                    resp.sendRedirect("admin/dashboard.jsp");
                } else {
                    resp.sendRedirect("student/dashboard.jsp");
                }
            } else {
                req.setAttribute("error", "Invalid credentials");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
