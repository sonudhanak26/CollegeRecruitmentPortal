package com.crp.servlet;

import com.crp.dao.ApplicationDAO;
import com.crp.model.Application;
import com.crp.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="ApplyJobServlet", urlPatterns={"/student/apply"})
public class ApplyJobServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User u = (User) session.getAttribute("user");
        int jobId = Integer.parseInt(req.getParameter("jobId"));
        try {
            Application a = new Application();
            a.setJobId(jobId);
            a.setStudentId(u.getId());
            a.setStatus("APPLIED");
            new ApplicationDAO().insert(a);
            resp.sendRedirect(req.getContextPath() + "/student/dashboard.jsp?applied=1");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
