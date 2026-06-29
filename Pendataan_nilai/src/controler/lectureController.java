/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import DAO.lectureDAO;
import model.Lecturer;
import java.util.List;
/**
 *
 * @author user
 */
public class lectureController {
    private lectureDAO lDAO;

    public lectureController() {
        this.lDAO = new lectureDAO();
    }
    public List<Lecturer> getAllLecturers() {
        return lDAO.getLecturer();
    }
    public List<Lecturer> searchLecturer(String keyword) {
        return lDAO.searchLecturer(keyword);
    }
    public int addLecturer(Lecturer lecturer) {
        return lDAO.create(lecturer);
    }
    public int deleteLecturer(String id) {
        return lDAO.deleteLecturer(id);
    }
    public List<Lecturer> getLecturerPaged(int halaman, int limit) {
        return lDAO.getLecturerPaged(halaman, limit); 
    }
    public int getTotalLecturerCount() {
        return lDAO.getTotalLecturerCount();
    }
}
