package com.crp.dao;

import com.crp.model.Job;
import com.crp.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {
    public void insert(Job j) throws Exception {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO jobs(title, description, company, location) VALUES(?,?,?,?)")) {
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDescription());
            ps.setString(3, j.getCompany());
            ps.setString(4, j.getLocation());
            ps.executeUpdate();
        }
    }

    public List<Job> listAll() throws Exception {
        List<Job> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM jobs ORDER BY id DESC")) {
            while (rs.next()) {
                Job j = new Job();
                j.setId(rs.getInt("id"));
                j.setTitle(rs.getString("title"));
                j.setDescription(rs.getString("description"));
                j.setCompany(rs.getString("company"));
                j.setLocation(rs.getString("location"));
                list.add(j);
            }
        }
        return list;
    }

    public Job findById(int id) throws Exception {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM jobs WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Job j = new Job();
                    j.setId(rs.getInt("id"));
                    j.setTitle(rs.getString("title"));
                    j.setDescription(rs.getString("description"));
                    j.setCompany(rs.getString("company"));
                    j.setLocation(rs.getString("location"));
                    return j;
                }
            }
        }
        return null;
    }
}
