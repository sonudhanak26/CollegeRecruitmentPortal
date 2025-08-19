package com.crp.servlet;

import com.crp.dao.JobDAO;
import com.crp.model.Job;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name="ListJobsServlet", urlPatterns={"/jobs"})
public class ListJobsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Job> jobs = new JobDAO().listAll();
            req.setAttribute("jobs", jobs);
            req.getRequestDispatcher("/jobs.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
