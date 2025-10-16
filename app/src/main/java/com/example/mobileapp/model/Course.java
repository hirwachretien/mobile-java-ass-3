package com.example.mobileapp.model;

public class Course {
    public int id;
    public String name;
    public String code;
    public int facultyId;

    // Constructor with all fields
    public Course(int id, String name, String code, int facultyId) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.facultyId = facultyId;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public int getFacultyId() {
        return facultyId;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setFacultyId(int facultyId) {
        this.facultyId = facultyId;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}