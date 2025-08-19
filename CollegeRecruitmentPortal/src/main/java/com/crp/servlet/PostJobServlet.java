package com.crp.servlet;

import com.crp.dao.JobDAO;
import com.crp.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="PostJobServlet", urlPatterns={"/admin/post-job"})
public class PostJobServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null || 
            !"ADMIN".equals(((com.crp.model.User)session.getAttribute("user")).getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        String title = req.getParameter("title");
        String description = req.getParameter("description");
        String company = req.getParameter("company");
        String location = req.getParameter("location");
        try {
            Job j = new Job();
            j.setTitle(title);
            j.setDescription(description);
            j.setCompany(company);
            j.setLocation(location);
            new JobDAO().insert(j);
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard.jsp?msg=posted");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
