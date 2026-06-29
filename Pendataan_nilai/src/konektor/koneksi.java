/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package konektor;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author user
 */
public class koneksi {
    private static Connection koneksi;

    public static Connection getkoneksi() throws SQLException {
        
        if (koneksi == null || koneksi.isClosed()) {
            try {
                String url = "jdbc:mysql://localhost:3306/JavaDB";
                String user = "root";
                String password = ""; 
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                koneksi = DriverManager.getConnection(url, user, password);
                
            } catch (SQLException e) {
                throw e; 
            }
        }
        return koneksi;
    }
}