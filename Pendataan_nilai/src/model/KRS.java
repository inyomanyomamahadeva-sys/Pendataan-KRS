/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Lecturer;
import model.Course;

/**
 *
 * @author user
 */
public class KRS {
    private String nim;
    private String courseCode;
    private int nilaiSikap;
    private int nilaiUTS;
    private int nilaiUAS;
    private double rataRata;
    private String grade;
    private String lecturerName;
    
    public KRS(String nim, String courseCode, int nilaiSikap, int nilaiUTS, int nilaiUAS, double rataRata, String grade, String lecturerName){
        this.nim = nim;
        this.courseCode = courseCode;
        this.nilaiSikap = nilaiSikap;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
        this.rataRata = rataRata;
        this.grade = grade;
        this.lecturerName = lecturerName;
    }
    
    public String getNim() { 
        return nim; 
    }
    public String getCourseCode() { 
        return courseCode; 
    }
    public int getNilaiSikap() { 
        return nilaiSikap; 
    }
    public int getNilaiUTS() { 
        return nilaiUTS; 
    }
    public int getNilaiUAS() { 
        return nilaiUAS; 
    }
    public double getRataRata() { 
        return rataRata; 
    }
    public String getGrade() { 
        return grade; 
    }
    public String getLecturerName() { 
        return lecturerName; 
    }
    
}



