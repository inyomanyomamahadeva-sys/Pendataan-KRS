/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author user
 */
public class Lecturer extends Person {
    
    private String id;
    private String nidn;
    private String name;
    private String course;

    public Lecturer() {
        super("", ""); 
    }

    public Lecturer(String id, String nidn, String name, String course) {
        super(name, id);
        this.id = id;
        this.nidn = nidn;
        this.name = name;
        this.course = course;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNidn() {
        return nidn;
    }
    public void setNidn(String nidn) {
        this.nidn = nidn;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
}
