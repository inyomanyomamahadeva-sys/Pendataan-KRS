/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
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
public class studentDAO {
   private Connection connection;

    public studentDAO() {
        try {
            connection = koneksi.getkoneksi();
        } catch (SQLException ex) {
            Logger.getLogger(studentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int create(Student student) {
        try {
            String sql = "INSERT INTO Students (studentID, nim, name, studyProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, student.getIdCard());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }

    public List<Student> getStudent() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Students"; 
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                String id = rs.getString("studentID");     
                String nama = rs.getString("name"); 
                String nim = rs.getString("nim");
                String prodi = rs.getString("studyProgram"); 
                
                Student mhs = new Student(id, nama, nim, prodi);
                list.add(mhs);
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public List<Student> searchStudent(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql;
        
        if (keyword == null || keyword.trim().isEmpty()) {
            sql = "SELECT * FROM Students";
        } else {
            sql = "SELECT * FROM Students WHERE nim = ? OR name LIKE ?";
        }
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                stmt.setString(1, keyword);
                stmt.setString(2, "%" + keyword + "%");
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String idCard = rs.getString("studentID"); 
                String nim = rs.getString("nim");
                String nama = rs.getString("name");
                String prodi = rs.getString("studyProgram");
                
                list.add(new Student(idCard, nama, nim, prodi));
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public int deleteStudent(String id) {
        int result = 0;
        String sql = "DELETE FROM Students WHERE studentID = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, id);
            result = stmt.executeUpdate();
        } catch (SQLException e) {
        }
        return result;
    }
    public List<Student> getStudentPaged(int halaman, int limit) {
        List<Student> list = new ArrayList<>();
        int offset = (halaman - 1) * limit;
        String query = "SELECT * FROM students LIMIT ? OFFSET ?"; 
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                String idCard = rs.getString("studentID"); 
                String nim = rs.getString("nim");
                String nama = rs.getString("name");
                String prodi = rs.getString("studyProgram");
                    
                list.add(new Student(idCard, nim, nama, prodi));
                }
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public int getTotalStudentCount() {
        String query = "SELECT COUNT(*) FROM students"; 
        try {
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
        }
        return 0;
    }
}
