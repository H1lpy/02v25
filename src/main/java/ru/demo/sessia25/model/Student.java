package ru.demo.sessia25.model;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "students")
public class Student implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int numberpp;

    @Column(name = "full_name", length = 100)
    private String fullName;

    @Column(name = "faculty", length = 6)
    private String faculty;

    @Column(name = "specialty_code", length = 8)
    private String specialtyCode;

    public Student() {}

    public Student(String fullName, String faculty, String specialtyCode) {
        this.fullName = fullName;
        this.faculty = faculty;
        this.specialtyCode = specialtyCode;
    }

    public String getId() { return String.valueOf(numberpp); }
    public void setId(int id) { this.numberpp = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public String getSpecialtyCode() { return specialtyCode; }
    public void setSpecialtyCode(String specialtyCode) { this.specialtyCode = specialtyCode; }
}