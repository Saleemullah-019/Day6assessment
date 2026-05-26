package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.models.Bug;
import com.example.util.DBUtil;

public class BugDAO {

    public void insertBug(Bug bug) {

        try {

            Connection conn = DBUtil.getConnection();

            String sql =
                    "INSERT INTO bugs(title,severity,assigned_to,status) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug inserted successfully!");

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        try {

            Connection conn = DBUtil.getConnection();

            String sql = "SELECT * FROM bugs";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Severity: " + rs.getString("severity"));
                System.out.println("Assigned To: " + rs.getString("assigned_to"));
                System.out.println("Status: " + rs.getString("status"));

                System.out.println("----------------------");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String newStatus) {

        try {

            Connection conn = DBUtil.getConnection();

            String sql = "UPDATE bugs SET status=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, newStatus);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Status updated!");
            } else {
                System.out.println("Bug not found.");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        try {

            Connection conn = DBUtil.getConnection();

            String sql = "DELETE FROM bugs WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted!");
            } else {
                System.out.println("Bug not found.");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}