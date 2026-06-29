/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import model.KRS;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import konektor.koneksi;
/**
 *
 * @author user
 */
public class krsDAO {

    public krsDAO() {
    }
    
    public int create(KRS krs) {
        String sql = "INSERT INTO KRS (nim, courseCode, nilaiSikap, nilaiUTS, nilaiUAS, rataRata, grade, lectureName) VALUES(?,?,?,?,?,?,?,?)";
        
        try (Connection conn = koneksi.getkoneksi();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, krs.getNim());
            stmt.setString(2, krs.getCourseCode());
            stmt.setInt(3, krs.getNilaiSikap());
            stmt.setInt(4, krs.getNilaiUTS());
            stmt.setInt(5, krs.getNilaiUAS());
            stmt.setDouble(6, krs.getRataRata());
            stmt.setString(7, krs.getGrade());
            stmt.setString(8, krs.getLecturerName());
            
            stmt.executeUpdate();
            return 1;
        }   
        catch (SQLException e) {
            return 0;
        }
    }

    public List<KRS> getAllKrs() {
        List<KRS> krsList = new ArrayList<>();
        String sql = "SELECT * FROM KRS";
        
        try (Connection conn = koneksi.getkoneksi();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String nim = rs.getString("nim");
                String courseCode = rs.getString("courseCode");
                int nilaiSikap = rs.getInt("nilaiSikap");
                int nilaiUTS = rs.getInt("nilaiUTS");
                int nilaiUAS = rs.getInt("nilaiUAS");
                double rataRata = rs.getDouble("rataRata");
                String grade = rs.getString("grade");
                String lectureName = rs.getString("lectureName");
                
                krsList.add(new KRS(nim, courseCode, nilaiSikap, nilaiUTS, nilaiUAS, rataRata, grade, lectureName));
            }
        } 
        catch (SQLException e) {
        }
        return krsList;
    }

    public List<KRS> getKRSPaged(int halaman, int limit) {
        List<KRS> list = new ArrayList<>();
        int offset = (halaman - 1) * limit;
        String query = "SELECT * FROM KRS LIMIT ? OFFSET ?"; 
        
        try (Connection conn = koneksi.getkoneksi();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String nim = rs.getString("nim");
                    String courseCode = rs.getString("courseCode");
                    int nilaiSikap = rs.getInt("nilaiSikap");
                    int nilaiUTS = rs.getInt("nilaiUTS");
                    int nilaiUAS = rs.getInt("nilaiUAS");
                    double rataRata = rs.getDouble("rataRata");
                    String grade = rs.getString("grade");
                    String lectureName = rs.getString("lectureName");
                        
                    list.add(new KRS(nim, courseCode, nilaiSikap, nilaiUTS, nilaiUAS, rataRata, grade, lectureName));
                }
            }
        } 
        catch (SQLException e) {
        }
        return list;
    }

    public int getTotalKRSCount() {
        String query = "SELECT COUNT(*) FROM KRS";
        
        try (Connection conn = koneksi.getkoneksi();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        catch (SQLException e) {
        }
        return 0;
    }
        public java.util.List<KRS> searchKRSPaged(String keyword, int page, int limit) {
        java.util.List<KRS> list = new java.util.ArrayList<>();
        int offset = (page - 1) * limit;
    
        String sql = "SELECT * FROM KRS WHERE nim LIKE ? OR courseCode LIKE ? OR lectureName LIKE ? LIMIT ? OFFSET ?";
    
        try (Connection conn = konektor.koneksi.getkoneksi();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        String searchKey = "%" + keyword + "%";
        ps.setString(1, searchKey);
        ps.setString(2, searchKey);
        ps.setString(3, searchKey);
        ps.setInt(4, limit);
        ps.setInt(5, offset);
        
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                KRS k = new KRS(
                    rs.getString("nim"),
                    rs.getString("courseCode"),
                    rs.getInt("nilaiSikap"),
                    rs.getInt("nilaiUTS"),
                    rs.getInt("nilaiUAS"),
                    rs.getDouble("rataRata"),
                    rs.getString("grade"),
                    rs.getString("lectureName")
                );
                list.add(k);
            }
        }
    } 
    catch (SQLException e) {
    }
    return list;
}

    public int getTotalSearchCount(String keyword) {
    String sql = "SELECT COUNT(*) FROM KRS WHERE nim LIKE ? OR courseCode LIKE ? OR lectureName LIKE ?";
    try (Connection conn = konektor.koneksi.getkoneksi();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        String searchKey = "%" + keyword + "%";
        ps.setString(1, searchKey);
        ps.setString(2, searchKey);
        ps.setString(3, searchKey);
        
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
    }
    catch (SQLException e) {
    }
    return 0;
}
}
