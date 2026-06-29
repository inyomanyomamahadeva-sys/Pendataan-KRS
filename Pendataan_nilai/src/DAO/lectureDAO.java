/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import model.Lecturer;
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
public class lectureDAO {
    private Connection connection;

    public lectureDAO() {
        try {
            connection = koneksi.getkoneksi();
        } catch (SQLException ex) {
            Logger.getLogger(lectureDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public int create(Lecturer lecturer) {
        try {
            String sql = "INSERT INTO lecture (idlecture, idCard, name, nidn, expertise) VALUES(DEFAULT, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setString(1, lecturer.getId());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getNidn());
            stmt.setString(4, lecturer.getCourse());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            return 0;
        }
    }
    
    public List<Lecturer> getLecturer() {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lecture"; 
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                String id = rs.getString("idCard");     
                String nidn = rs.getString("nidn"); 
                String nama = rs.getString("name");
                String matkul = rs.getString("expertise"); 
                
                Lecturer lecturer = new Lecturer(id, nidn, nama, matkul);
                list.add(lecturer);
            }
        } catch (SQLException e) {
        }
        return list;
    }

    // 3. FIX SEARCH
    public List<Lecturer> searchLecturer(String keyword) {
        List<Lecturer> list = new ArrayList<>();
        String sql;
        
        if (keyword == null || keyword.trim().isEmpty()) {
            sql = "SELECT * FROM lecture";
        } else {
            sql = "SELECT * FROM lecture WHERE nidn = ? OR name LIKE ?";
        }
        
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                stmt.setString(1, keyword);
                stmt.setString(2, "%" + keyword + "%");
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String id = rs.getString("idCard"); 
                String nidn = rs.getString("nidn");
                String nama = rs.getString("name");
                String matkul = rs.getString("expertise");
                
                list.add(new Lecturer(id, nidn, nama, matkul));
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public int deleteLecturer(String id) {
        int result = 0;
        String sql = "DELETE FROM lecture WHERE idCard = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, id);
            result = stmt.executeUpdate();
        } catch (SQLException e) {
        }
        return result;
    }
    public List<Lecturer> getLecturerPaged(int halaman, int limit) {
        List<Lecturer> list = new ArrayList<>();
        int offset = (halaman - 1) * limit;
        String query = "SELECT * FROM lecture LIMIT ? OFFSET ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String id = rs.getString("idCard"); 
                String nidn = rs.getString("nidn");
                String nama = rs.getString("name");
                String matkul = rs.getString("expertise");
                
                    list.add(new Lecturer( id, nidn, nama, matkul));
                }
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public int getTotalLecturerCount() {
        String query = "SELECT COUNT(*) FROM lecture";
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