package com.example.mobileapp.util;
import android.content.Context;
import android.content.SharedPreferences;
public class PrefUtil {
    private static final String PREF = "app_stats";
    public static void saveCounts(Context ctx, int faculties, int students, int courses){
        SharedPreferences p = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        p.edit().putInt("faculties",faculties).putInt("students",students).putInt("courses",courses).apply();
    }
    public static int getFaculties(Context ctx){ return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getInt("faculties",0); }
    public static int getStudents(Context ctx){ return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getInt("students",0); }
    public static int getCourses(Context ctx){ return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getInt("courses",0); }
}
