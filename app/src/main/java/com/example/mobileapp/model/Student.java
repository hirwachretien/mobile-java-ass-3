package com.example.mobileapp.model;

public class Student {
    public int id;
    public String username;
    public String fullName;
    public String email;
    public String password;
    public String gender;
    public String phone;
    public String facultyName;
    public int facultyId;

    // Constructor 1: New student (without ID, for adding new records)
    public Student(String username, String fullName, String email, String password, String gender, String phone) {
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.phone = phone;
        this.id = 0; // Default, will be set by database
    }

    // Constructor 2: Student with ID (from database)
    public Student(int id, String username, String fullName, String email, String password, String gender, String phone) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.gender = gender;
        this.phone = phone;
    }

    // Constructor 3: Simple constructor for basic info (id, fullName, gender, email, phone)
    public Student(int id, String fullName, String gender, String email, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.username = "";
        this.password = "";
    }

    // Constructor 4: With faculty info (for joins)
    public Student(int id, String fullName, String gender, String email, String phone, String facultyName) {
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
        this.facultyName = facultyName;
        this.username = "";
        this.password = "";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public int getFacultyId() {
        return facultyId;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public void setFacultyId(int facultyId) {
        this.facultyId = facultyId;
    }

    @Override
    public String toString() {
        return fullName + " (" + email + ")";
    }
}