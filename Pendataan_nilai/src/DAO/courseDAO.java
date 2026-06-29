/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import model.Course;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import konektor.koneksi;
/**
 *
 * @author user
 */
public class courseDAO {
    private Connection connection;

    public courseDAO() {
        try {
            connection = koneksi.getkoneksi();
        } catch (SQLException ex) {
            Logger.getLogger(courseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int create(Course course) {
        try {
            String sql = "INSERT INTO course (code, courseName, sks, semester) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, course.getCode()); 
            stmt.setString(2, course.getCourseName());
            stmt.setInt(3, course.getSKS());
            stmt.setInt(4, course.getsemester());
            stmt.executeUpdate();
            return 1;
        } 
        catch (SQLException e) {
            return 0;
        }
    }

    public List<Course> getCourse() {
        List<Course> courses = new ArrayList<>();
        try {
            String sql = "SELECT * FROM course";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String code = rs.getString("code");
                String courseName = rs.getString("courseName");
                int sks = rs.getInt("sks");
                int semester = rs.getInt("semester");
                
                courses.add(new Course(code, courseName, sks, semester));
            }
        } 
        catch (SQLException e) {
        }
        return courses;
    }

    public List<Course> searchCourse(String keyword) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM course WHERE code = ? OR courseName LIKE ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, keyword);
            stmt.setString(2, "%" + keyword + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String kode = rs.getString("code");
                String nama = rs.getString("courseName");
                int sks = rs.getInt("sks");
                int semester = rs.getInt("semester");
                
                list.add(new Course(kode, nama, sks, semester));
            }
        } 
        catch (SQLException e) {
        }
        return list;
    }

    public int deleteCourse(String code) {
        int result = 0;
        String sql = "DELETE FROM course WHERE code = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, code);
            result = stmt.executeUpdate();
        } 
        catch (SQLException e) {
        }
        return result;
    }

    public List<Course> getCoursePaged(int halaman, int limit) {
        List<Course> list = new ArrayList<>();
        int offset = (halaman - 1) * limit;
        String query = "SELECT * FROM course LIMIT ? OFFSET ?"; 
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String kode = rs.getString("code");
                    String nama = rs.getString("courseName");
                    int sks = rs.getInt("sks");
                    int semester = rs.getInt("semester");
                    
                    list.add(new Course(kode, nama, sks, semester));
                }
            }
        } 
        catch (SQLException e) {
        }
        return list;
    }

    public int getTotalCourseCount() {
        String query = "SELECT COUNT(*) FROM course";
        
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                return rs.getInt(1);
            }
        } 
        catch (SQLException e) {
        }
        return 0;
    }
}