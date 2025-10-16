package com.example.mobileapp.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.mobileapp.model.Course;
import com.example.mobileapp.model.Enrollment;
import com.example.mobileapp.model.Faculty;
import com.example.mobileapp.model.Student;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "student_manager.db";
    public static final int DB_VERSION = 4;

    public static final String T_FAC = "faculties";
    public static final String T_STU = "students";
    public static final String T_COURSE = "courses";
    public static final String T_ENROLL = "enrollments";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createFac = "CREATE TABLE " + T_FAC + " (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, dean TEXT)";
        String createStu = "CREATE TABLE " + T_STU + " (id INTEGER PRIMARY KEY AUTOINCREMENT, full_name TEXT NOT NULL, gender TEXT, email TEXT, phone TEXT, faculty_id INTEGER, FOREIGN KEY(faculty_id) REFERENCES " + T_FAC + "(id) ON DELETE SET NULL)";
        String createCourse = "CREATE TABLE " + T_COURSE + " (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, code TEXT, faculty_id INTEGER, FOREIGN KEY(faculty_id) REFERENCES " + T_FAC + "(id) ON DELETE CASCADE)";
        String createEnroll = "CREATE TABLE " + T_ENROLL + " (id INTEGER PRIMARY KEY AUTOINCREMENT, student_id INTEGER NOT NULL, course_id INTEGER NOT NULL, FOREIGN KEY(student_id) REFERENCES " + T_STU + "(id) ON DELETE CASCADE, FOREIGN KEY(course_id) REFERENCES " + T_COURSE + "(id) ON DELETE CASCADE, UNIQUE(student_id, course_id))";

        db.execSQL(createFac);
        db.execSQL(createStu);
        db.execSQL(createCourse);
        db.execSQL(createEnroll);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + T_ENROLL);
        db.execSQL("DROP TABLE IF EXISTS " + T_COURSE);
        db.execSQL("DROP TABLE IF EXISTS " + T_STU);
        db.execSQL("DROP TABLE IF EXISTS " + T_FAC);
        onCreate(db);
    }

    // ---------- Faculty ----------
    public long addFaculty(String name, String dean) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("name", name);
        v.put("dean", dean);
        long id = db.insert(T_FAC, null, v);
        db.close();
        return id;
    }


    public List<Faculty> getAllFaculties() {
        List<Faculty> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id,name,dean FROM " + T_FAC + " ORDER BY name COLLATE NOCASE", null);
        if (c.moveToFirst()) {
            do {
                out.add(new Faculty(c.getInt(0), c.getString(1), c.getString(2)));
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return out;
    }

    public Faculty getFacultyById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id,name,dean FROM " + T_FAC + " WHERE id=?", new String[]{String.valueOf(id)});
        Faculty f = null;
        if (c.moveToFirst()) f = new Faculty(c.getInt(0), c.getString(1), c.getString(2));
        c.close();
        db.close();
        return f;
    }

    public int updateFaculty(int id, String name, String dean) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("name", name);
        v.put("dean", dean);
        int rows = db.update(T_FAC, v, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public int deleteFaculty(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(T_FAC, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // ---------- Course ----------
    public long addCourse(String name, String code, int facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("name", name);
        v.put("code", code);
        v.put("faculty_id", facultyId);
        long id = db.insert(T_COURSE, null, v);
        db.close();
        return id;
    }
    public long updateCourse(int id, String name, String code, int facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("name", name);
        v.put("code", code);
        v.put("faculty_id", facultyId);
        long rows = db.update(T_COURSE, v, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }


    public List<Course> getAllCourses() {
        List<Course> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id,name,code,faculty_id FROM " + T_COURSE + " ORDER BY name COLLATE NOCASE", null);
        if (c.moveToFirst()) {
            do {
                out.add(new Course(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3)));
            } while(c.moveToNext());
        }
        c.close(); db.close();
        return out;
    }

    public Course getCourseById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id,name,code,faculty_id FROM " + T_COURSE + " WHERE id=?", new String[]{String.valueOf(id)});
        Course course = null;
        if (c.moveToFirst()) course = new Course(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3));
        c.close(); db.close();
        return course;
    }

    public List<Course> getCoursesByFaculty(int facultyId) {
        List<Course> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id,name,code,faculty_id FROM " + T_COURSE + " WHERE faculty_id=?", new String[]{String.valueOf(facultyId)});
        if (c.moveToFirst()) {
            do {
                out.add(new Course(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3)));
            } while(c.moveToNext());
        }
        c.close(); db.close();
        return out;
    }

    public int deleteCourse(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int r = db.delete(T_COURSE, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return r;
    }

    // ---------- Student ----------
    public long addStudent(String fullName, String gender, String email, String phone, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("full_name", fullName);
        v.put("gender", gender);
        v.put("email", email);
        v.put("phone", phone);
        if (facultyId != null) v.put("faculty_id", facultyId);
        long id = db.insert(T_STU, null, v);
        db.close();
        return id;
    }

    public long updateStudent(int id, String fullName, String gender, String email, String phone, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("full_name", fullName);
        v.put("gender", gender);
        v.put("email", email);
        v.put("phone", phone);
        if (facultyId != null) v.put("faculty_id", facultyId);
        long rows = db.update(T_STU, v, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public List<Student> getAllStudents() {
        List<Student> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, full_name, gender, email, phone FROM " + T_STU + " ORDER BY full_name COLLATE NOCASE", null);

        if (c.moveToFirst()) {
            do {
                String fullName = c.getString(1);
                String gender = c.getString(2);
                String email = c.getString(3);
                String phone = c.getString(4);
                String username = email.split("@")[0]; // generate username from email
                out.add(new Student(
                        c.getInt(0),  // id
                        username,     // username
                        fullName,     // fullName
                        email,        // email
                        "",           // password (empty, not stored in DB)
                        gender,       // gender
                        phone         // phone
                ));
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return out;
    }


    // THIS IS THE NEW METHOD NEEDED
    public List<Student> getAllStudentsWithFaculty() {
        List<Student> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT s.id, s.full_name, s.gender, s.email, s.phone, f.name " +
                        "FROM " + T_STU + " s LEFT JOIN " + T_FAC + " f ON s.faculty_id=f.id " +
                        "ORDER BY s.full_name COLLATE NOCASE",
                null
        );

        if (c.moveToFirst()) {
            do {
                String fullName = c.getString(1);
                String gender = c.getString(2);
                String email = c.getString(3);
                String phone = c.getString(4);
                String username = email.split("@")[0]; // generate username from email

                out.add(new Student(
                        c.getInt(0),   // id
                        username,      // username
                        fullName,      // fullName
                        email,         // email
                        "",            // password (empty)
                        gender,        // gender
                        phone          // phone
                ));
            } while (c.moveToNext());
        }

        c.close();
        db.close();
        return out;
    }

    public List<Student> getStudentsByFaculty(int facultyId) {
        List<Student> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT s.id, s.full_name, s.gender, s.email, s.phone, f.name " +
                        "FROM " + T_STU + " s LEFT JOIN " + T_FAC + " f ON s.faculty_id=f.id " +
                        "WHERE s.faculty_id=? ORDER BY s.full_name COLLATE NOCASE",
                new String[]{String.valueOf(facultyId)}
        );

        if (c.moveToFirst()) {
            do {
                String fullName = c.getString(1);
                String gender = c.getString(2);
                String email = c.getString(3);
                String phone = c.getString(4);
                String username = email.split("@")[0]; // generate username
                String password = ""; // no password available in this query

                out.add(new Student(
                        c.getInt(0),  // id
                        username,     // username
                        fullName,     // fullName
                        email,        // email
                        password,     // password
                        gender,       // gender
                        phone         // phone
                ));
            } while(c.moveToNext());
        }

        c.close();
        db.close();
        return out;
    }

    public int deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int r = db.delete(T_STU, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return r;
    }

    // ---------- Enrollment ----------
    public long addEnrollment(int studentId, int courseId, String date) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("student_id", studentId);
        v.put("course_id", courseId);
        long id = -1;
        try { id = db.insertOrThrow(T_ENROLL, null, v); } catch (Exception ex) { id = -1; }
        db.close();
        return id;
    }

    public int unenroll(int enrollmentId) {
        SQLiteDatabase db = getWritableDatabase();
        int r = db.delete(T_ENROLL, "id=?", new String[]{String.valueOf(enrollmentId)});
        db.close();
        return r;
    }

    public List<Enrollment> getEnrollmentsForStudent(int studentId) {
        List<Enrollment> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT e.id, e.student_id, e.course_id, c.name, c.code " +
                        "FROM " + T_ENROLL + " e JOIN " + T_COURSE + " c ON e.course_id=c.id " +
                        "WHERE e.student_id=?",
                new String[]{String.valueOf(studentId)}
        );
        if (c.moveToFirst()) {
            do {
                out.add(new Enrollment(c.getInt(0), c.getInt(1), c.getInt(2),
                        c.getString(3), c.getString(4)));
            } while(c.moveToNext());
        }
        c.close(); db.close();
        return out;
    }
    // ---------- Enrollment ----------
    public List<Enrollment> getAllEnrollments() {
        List<Enrollment> out = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT e.id, e.student_id, e.course_id, c.name, c.code " +
                        "FROM " + T_ENROLL + " e " +
                        "JOIN " + T_COURSE + " c ON e.course_id = c.id",
                null
        );

        if (c.moveToFirst()) {
            do {
                out.add(new Enrollment(
                        c.getInt(0),   // enrollment id
                        c.getInt(1),   // student id
                        c.getInt(2),   // course id
                        c.getString(3), // course name
                        c.getString(4)  // course code
                ));
            } while(c.moveToNext());
        }

        c.close();
        db.close();
        return out;
    }


    // ---------- Stats ----------
    public int countFaculties() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + T_FAC, null);
        int v = 0;
        if (c.moveToFirst()) v = c.getInt(0);
        c.close(); db.close();
        return v;
    }

    public int countStudents() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + T_STU, null);
        int v = 0;
        if (c.moveToFirst()) v = c.getInt(0);
        c.close(); db.close();
        return v;
    }

    public int countCourses() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + T_COURSE, null);
        int v = 0;
        if (c.moveToFirst()) v = c.getInt(0);
        c.close(); db.close();
        return v;
    }
}

