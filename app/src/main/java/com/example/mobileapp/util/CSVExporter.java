package com.example.mobileapp.util;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

public class CSVExporter {
    // simple file save to app-external files dir
    public static String exportLines(Context ctx, String filename, List<String[]> rows) throws Exception {
        File dir = ctx.getExternalFilesDir(null);
        if (dir == null) dir = ctx.getFilesDir();
        File out = new File(dir, filename);
        FileWriter fw = new FileWriter(out);
        for (String[] r : rows) {
            fw.write(joinCsvRow(r) + "\n");
        }
        fw.flush(); fw.close();
        return out.getAbsolutePath();
    }
    private static String joinCsvRow(String[] r) {
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<r.length;i++){
            String cell = r[i]==null? "" : r[i].replace("\"", "\"\"");
            sb.append("\"").append(cell).append("\"");
            if (i<r.length-1) sb.append(",");
        }
        return sb.toString();
    }
}
