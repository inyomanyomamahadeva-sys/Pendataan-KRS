/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controler;

import DAO.studentDAO;
import model.Student;
import java.util.List; 
/**
 *
 * @author user
 */
public class studentController {
    private studentDAO dao;

    public studentController() {
        this.dao = new studentDAO();
    }
    public int addStudent(String idCard, String nim, String name, String studyProgram) {
        Student student = new Student(idCard, name, nim, studyProgram);
        return dao.create(student);
    }
    public List<Student> getAllStudents() {
        return dao.getStudent();
    }  
    public List<Student> searchStudent(String keyword) {
        return dao.searchStudent(keyword); 
    }
    public int deleteStudent(String id) {
        return dao.deleteStudent(id); 
    }
    public List<Student> getStudentPaged(int halaman, int limit) {
        return dao.getStudentPaged(halaman, limit);
    }
    public int getTotalStudentCount() {
        return dao.getTotalStudentCount();
    }
    
}
