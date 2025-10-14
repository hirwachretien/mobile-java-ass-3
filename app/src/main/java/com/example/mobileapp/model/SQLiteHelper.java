package com.example.mobileapp.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * SQLiteHelper manages 3 tables:
 *  - faculties (id, faculty_name, dean_name)
 *  - students  (id, full_name, email, phone, gender, faculty_id)
 *  - courses   (id, course_name, faculty_id)
 *
 * Foreign keys are enabled in onConfigure.
 */
public class SQLiteHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "student_manager.db";
    public static final int DB_VERSION = 1;

    // Table names
    public static final String TABLE_FACULTY = "faculties";
    public static final String TABLE_STUDENT = "students";
    public static final String TABLE_COURSE = "courses";

    // Faculties columns
    public static final String F_COL_ID = "id";
    public static final String F_COL_NAME = "faculty_name";
    public static final String F_COL_DEAN = "dean_name";

    // Students columns
    public static final String S_COL_ID = "id";
    public static final String S_COL_FULLNAME = "full_name";
    public static final String S_COL_EMAIL = "email";
    public static final String S_COL_PHONE = "phone";
    public static final String S_COL_GENDER = "gender";
    public static final String S_COL_FACULTY_ID = "faculty_id";

    // Courses columns
    public static final String C_COL_ID = "id";
    public static final String C_COL_NAME = "course_name";
    public static final String C_COL_FACULTY_ID = "faculty_id";

    public SQLiteHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Enable foreign keys
    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createFaculty = "CREATE TABLE " + TABLE_FACULTY + " (" +
                F_COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                F_COL_NAME + " TEXT NOT NULL, " +
                F_COL_DEAN + " TEXT" +
                ");";

        String createStudent = "CREATE TABLE " + TABLE_STUDENT + " (" +
                S_COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                S_COL_FULLNAME + " TEXT NOT NULL, " +
                S_COL_EMAIL + " TEXT, " +
                S_COL_PHONE + " TEXT, " +
                S_COL_GENDER + " TEXT, " +
                S_COL_FACULTY_ID + " INTEGER, " +
                "FOREIGN KEY(" + S_COL_FACULTY_ID + ") REFERENCES " + TABLE_FACULTY + "(" + F_COL_ID + ") ON DELETE SET NULL" +
                ");";

        String createCourse = "CREATE TABLE " + TABLE_COURSE + " (" +
                C_COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                C_COL_NAME + " TEXT NOT NULL, " +
                C_COL_FACULTY_ID + " INTEGER, " +
                "FOREIGN KEY(" + C_COL_FACULTY_ID + ") REFERENCES " + TABLE_FACULTY + "(" + F_COL_ID + ") ON DELETE CASCADE" +
                ");";

        db.execSQL(createFaculty);
        db.execSQL(createStudent);
        db.execSQL(createCourse);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // For now drop and recreate. In production, write migrations instead.
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FACULTY);
        onCreate(db);
    }

    // ---------------------------
    // Faculty CRUD
    // ---------------------------

    public long addFaculty(String facultyName, String deanName) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(F_COL_NAME, facultyName);
        values.put(F_COL_DEAN, deanName);
        long id = db.insert(TABLE_FACULTY, null, values);
        db.close();
        return id;
    }

    public List<Faculty> getAllFaculties() {
        List<Faculty> list = new ArrayList<>();
        String q = "SELECT * FROM " + TABLE_FACULTY + " ORDER BY " + F_COL_NAME + " COLLATE NOCASE";
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(q, null);
        if (c.moveToFirst()) {
            do {
                Faculty f = new Faculty(
                        c.getInt(c.getColumnIndexOrThrow(F_COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(F_COL_NAME)),
                        c.getString(c.getColumnIndexOrThrow(F_COL_DEAN))
                );
                list.add(f);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    public Faculty getFacultyById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_FACULTY, null, F_COL_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        Faculty f = null;
        if (c.moveToFirst()) {
            f = new Faculty(
                    c.getInt(c.getColumnIndexOrThrow(F_COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(F_COL_NAME)),
                    c.getString(c.getColumnIndexOrThrow(F_COL_DEAN))
            );
        }
        c.close();
        db.close();
        return f;
    }

    public int updateFaculty(int id, String name, String dean) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(F_COL_NAME, name);
        values.put(F_COL_DEAN, dean);
        int rows = db.update(TABLE_FACULTY, values, F_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public int deleteFaculty(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_FACULTY, F_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // ---------------------------
    // Student CRUD
    // ---------------------------

    public long addStudent(String fullName, String email, String phone, String gender, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(S_COL_FULLNAME, fullName);
        values.put(S_COL_EMAIL, email);
        values.put(S_COL_PHONE, phone);
        values.put(S_COL_GENDER, gender);
        if (facultyId != null) values.put(S_COL_FACULTY_ID, facultyId);
        long id = db.insert(TABLE_STUDENT, null, values);
        db.close();
        return id;
    }

    public Student getStudentById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_STUDENT, null, S_COL_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        Student s = null;
        if (c.moveToFirst()) {
            s = new Student(
                    c.getInt(c.getColumnIndexOrThrow(S_COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(S_COL_FULLNAME)),
                    c.getString(c.getColumnIndexOrThrow(S_COL_EMAIL)),
                    c.getString(c.getColumnIndexOrThrow(S_COL_PHONE)),
                    c.getString(c.getColumnIndexOrThrow(S_COL_GENDER)),
                    c.isNull(c.getColumnIndexOrThrow(S_COL_FACULTY_ID)) ? null : c.getInt(c.getColumnIndexOrThrow(S_COL_FACULTY_ID))
            );
        }
        c.close();
        db.close();
        return s;
    }

    // Return students with their faculty name via JOIN (Student + Faculty)
    public List<StudentWithFaculty> getAllStudentsWithFaculty() {
        List<StudentWithFaculty> out = new ArrayList<>();
        String q = "SELECT s." + S_COL_ID + ", s." + S_COL_FULLNAME + ", s." + S_COL_EMAIL + ", s." + S_COL_PHONE +
                ", s." + S_COL_GENDER + ", s." + S_COL_FACULTY_ID + ", f." + F_COL_NAME +
                " FROM " + TABLE_STUDENT + " s LEFT JOIN " + TABLE_FACULTY + " f ON s." + S_COL_FACULTY_ID + " = f." + F_COL_ID +
                " ORDER BY s." + S_COL_FULLNAME + " COLLATE NOCASE";
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(q, null);
        if (c.moveToFirst()) {
            do {
                StudentWithFaculty swf = new StudentWithFaculty();
                swf.id = c.getInt(c.getColumnIndexOrThrow(S_COL_ID));
                swf.fullName = c.getString(c.getColumnIndexOrThrow(S_COL_FULLNAME));
                swf.email = c.getString(c.getColumnIndexOrThrow(S_COL_EMAIL));
                swf.phone = c.getString(c.getColumnIndexOrThrow(S_COL_PHONE));
                swf.gender = c.getString(c.getColumnIndexOrThrow(S_COL_GENDER));
                swf.facultyId = c.isNull(c.getColumnIndexOrThrow(S_COL_FACULTY_ID)) ? null : c.getInt(c.getColumnIndexOrThrow(S_COL_FACULTY_ID));
                swf.facultyName = c.getString(c.getColumnIndexOrThrow(F_COL_NAME));
                out.add(swf);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return out;
    }

    public List<StudentWithFaculty> getStudentsByFacultyId(int facultyId) {
        List<StudentWithFaculty> out = new ArrayList<>();
        String q = "SELECT s." + S_COL_ID + ", s." + S_COL_FULLNAME + ", s." + S_COL_EMAIL + ", s." + S_COL_PHONE +
                ", s." + S_COL_GENDER + ", s." + S_COL_FACULTY_ID + ", f." + F_COL_NAME +
                " FROM " + TABLE_STUDENT + " s LEFT JOIN " + TABLE_FACULTY + " f ON s." + S_COL_FACULTY_ID + " = f." + F_COL_ID +
                " WHERE s." + S_COL_FACULTY_ID + " = ?" +
                " ORDER BY s." + S_COL_FULLNAME + " COLLATE NOCASE";
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(q, new String[]{String.valueOf(facultyId)});
        if (c.moveToFirst()) {
            do {
                StudentWithFaculty swf = new StudentWithFaculty();
                swf.id = c.getInt(c.getColumnIndexOrThrow(S_COL_ID));
                swf.fullName = c.getString(c.getColumnIndexOrThrow(S_COL_FULLNAME));
                swf.email = c.getString(c.getColumnIndexOrThrow(S_COL_EMAIL));
                swf.phone = c.getString(c.getColumnIndexOrThrow(S_COL_PHONE));
                swf.gender = c.getString(c.getColumnIndexOrThrow(S_COL_GENDER));
                swf.facultyId = c.isNull(c.getColumnIndexOrThrow(S_COL_FACULTY_ID)) ? null : c.getInt(c.getColumnIndexOrThrow(S_COL_FACULTY_ID));
                swf.facultyName = c.getString(c.getColumnIndexOrThrow(F_COL_NAME));
                out.add(swf);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return out;
    }

    public int updateStudent(int id, String fullName, String email, String phone, String gender, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(S_COL_FULLNAME, fullName);
        values.put(S_COL_EMAIL, email);
        values.put(S_COL_PHONE, phone);
        values.put(S_COL_GENDER, gender);
        if (facultyId != null) values.put(S_COL_FACULTY_ID, facultyId);
        int rows = db.update(TABLE_STUDENT, values, S_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public int deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_STUDENT, S_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // ---------------------------
    // Course CRUD
    // ---------------------------

    public long addCourse(String courseName, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(C_COL_NAME, courseName);
        if (facultyId != null) values.put(C_COL_FACULTY_ID, facultyId);
        long id = db.insert(TABLE_COURSE, null, values);
        db.close();
        return id;
    }

    public List<Course> getCoursesByFaculty(int facultyId) {
        List<Course> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_COURSE, null, C_COL_FACULTY_ID + "=?", new String[]{String.valueOf(facultyId)}, null, null, C_COL_NAME + " COLLATE NOCASE");
        if (c.moveToFirst()) {
            do {
                Course course = new Course(
                        c.getInt(c.getColumnIndexOrThrow(C_COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(C_COL_NAME)),
                        c.getInt(c.getColumnIndexOrThrow(C_COL_FACULTY_ID))
                );
                list.add(course);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    public int deleteCourse(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_COURSE, C_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public int updateCourse(int id, String courseName, Integer facultyId) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(C_COL_NAME, courseName);
        if (facultyId != null) values.put(C_COL_FACULTY_ID, facultyId);
        int rows = db.update(TABLE_COURSE, values, C_COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // ---------------------------
    // Helper/model holder classes for returned joined results
    // ---------------------------

    public static class Faculty {
        public int id;
        public String name;
        public String dean;

        public Faculty(int id, String name, String dean) {
            this.id = id;
            this.name = name;
            this.dean = dean;
        }
    }

    public static class Student {
        public int id;
        public String fullName;
        public String email;
        public String phone;
        public String gender;
        public Integer facultyId;

        public Student(int id, String fullName, String email, String phone, String gender, Integer facultyId) {
            this.id = id;
            this.fullName = fullName;
            this.email = email;
            this.phone = phone;
            this.gender = gender;
            this.facultyId = facultyId;
        }
    }

    public static class StudentWithFaculty {
        public int id;
        public String fullName;
        public String email;
        public String phone;
        public String gender;
        public Integer facultyId;
        public String facultyName;
    }

    public static class Course {
        public int id;
        public String name;
        public Integer facultyId;

        public Course(int id, String name, Integer facultyId) {
            this.id = id;
            this.name = name;
            this.facultyId = facultyId;
        }
    }
}
