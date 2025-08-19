package com.crp.dao;

import com.crp.model.Application;
import com.crp.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {
    public void insert(Application a) throws Exception {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO applications(job_id, student_id, status) VALUES(?,?,?)")) {
            ps.setInt(1, a.getJobId());
            ps.setInt(2, a.getStudentId());
            ps.setString(3, a.getStatus());
            ps.executeUpdate();
        }
    }

    public List<Application> listByStudent(int studentId) throws Exception {
        List<Application> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM applications WHERE student_id=? ORDER BY id DESC")) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Application a = new Application();
                    a.setId(rs.getInt("id"));
                    a.setJobId(rs.getInt("job_id"));
                    a.setStudentId(rs.getInt("student_id"));
                    a.setStatus(rs.getString("status"));
                    list.add(a);
                }
            }
        }
        return list;
    }
}
