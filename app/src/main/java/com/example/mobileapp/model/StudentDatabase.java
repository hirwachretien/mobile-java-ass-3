package com.example.mobileapp.model;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {

    // In-memory list to hold all students
    private static final List<Students> studentsList = new ArrayList<>();

    // Add a new student
    public static void addStudent(Students student) {
        studentsList.add(student);
    }

    // Get student by username
    public static Students getStudentByUsername(String username) {
        for (Students s : studentsList) {
            if (s.getUsername().equalsIgnoreCase(username)) {
                return s;
            }
        }
        return null;
    }

    // Validate login credentials
    public static boolean validateCredentials(String username, String password) {
        Students s = getStudentByUsername(username);
        return s != null && s.getPassword().equals(password);
    }

    // ✅ Get all registered students (needed for StudentListActivity)
    public static ArrayList<Students> getAllStudents() {
        return new ArrayList<>(studentsList);
    }

    // Optional: clear database (useful for testing)
    public static void clearAll() {
        studentsList.clear();
    }
}
