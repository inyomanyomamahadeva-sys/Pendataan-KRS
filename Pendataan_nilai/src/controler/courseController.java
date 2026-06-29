package controler;
import DAO.courseDAO;
import model.Course;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
public class courseController {
    private courseDAO dao;

    public courseController() {
        this.dao = new courseDAO();
    }
    public int addCourse(String code, String courseName, int sks, int semester) {
        Course course = new Course(code, courseName, sks, semester);
        return dao.create(course);
    }
    public List<Course> getAllCourses() {
        return dao.getCourse();
    }
    public List<model.Course> searchCourse(String keyword) {
    return dao.searchCourse(keyword); 
    }
    public int create(Course course) {
        return dao.create(course);
    }
    public int deleteCourse(String code) {
        return dao.deleteCourse(code); 
    }
    public List<Course> getCoursePaged(int halaman, int limit) {
        return dao.getCoursePaged(halaman, limit);
    }

    public int getTotalCourseCount() {
        return dao.getTotalCourseCount();
    }
}
