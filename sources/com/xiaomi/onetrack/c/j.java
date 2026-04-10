package com.xiaomi.onetrack.c;

import A.W;
import android.content.Context;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.ao;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f20085a = 0;
    public static final String b = "eventName";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f20086c = "data";
    private static final String d = "NetworkAccessManager";
    private static final String e = "networkAccess";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f20087f = "onetrack_netaccess_%s";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f20089h = 10485760;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SimpleDateFormat f20088g = new SimpleDateFormat("yyyyMMdd");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f20090i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile boolean f20091j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile boolean f20092k = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a() {
        return f20090i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void c(String str, String str2) {
        try {
            File file = new File(e(), String.format(f20087f, f20088g.format(new Date())));
            try {
                if (!file.exists()) {
                    if (file.getParentFile().exists()) {
                        file.createNewFile();
                    } else {
                        new File(file.getParentFile().getAbsolutePath()).mkdirs();
                        file.createNewFile();
                    }
                    a(file, str, str2);
                    com.xiaomi.onetrack.util.r.a(d, "cache file size: " + file.length() + " bytes");
                } else if (file.length() < f20089h) {
                    a(file, str, str2);
                    com.xiaomi.onetrack.util.r.a(d, "cache file size: " + file.length() + " bytes");
                } else {
                    com.xiaomi.onetrack.util.r.a(d, "cache file reach max size, ignore!");
                }
            } catch (Exception e2) {
                com.xiaomi.onetrack.util.r.b(d, "cta doSaveData error: " + e2.getMessage());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static String e() {
        Context contextA = com.xiaomi.onetrack.f.a.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(contextA.getFilesDir().getAbsolutePath());
        return W.h(sb2, File.separator, e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void a(boolean z4) {
        f20090i = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean b() {
        return !new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_disallowed").exists();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean d() {
        return !f20092k && f20091j;
    }

    public static void a(String str, String str2) {
        com.xiaomi.onetrack.util.j.a(new k(str, str2));
    }

    private static void a(File file, String str, String str2) throws Throwable {
        FileWriter fileWriter;
        byte[] bArrB;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(b, str);
            jSONObject.put("data", str2);
            bArrB = com.xiaomi.onetrack.d.a.b(jSONObject.toString());
        } catch (Exception e2) {
            e = e2;
            fileWriter = null;
        } catch (Throwable th2) {
            th = th2;
            fileWriter = null;
        }
        if (bArrB == null) {
            com.xiaomi.onetrack.util.o.a((Closeable) null);
            com.xiaomi.onetrack.util.o.a((Closeable) null);
            return;
        }
        fileWriter = new FileWriter(file, true);
        try {
            try {
                bufferedWriter = new BufferedWriter(fileWriter);
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            bufferedWriter.write(com.xiaomi.onetrack.d.c.a(bArrB));
            bufferedWriter.newLine();
            f20091j = true;
            com.xiaomi.onetrack.util.o.a(bufferedWriter);
        } catch (Exception e7) {
            e = e7;
            bufferedWriter2 = bufferedWriter;
            com.xiaomi.onetrack.util.r.b(d, "writeData error: " + e.getMessage());
            com.xiaomi.onetrack.util.o.a(bufferedWriter2);
        } catch (Throwable th4) {
            th = th4;
            bufferedWriter2 = bufferedWriter;
            com.xiaomi.onetrack.util.o.a(bufferedWriter2);
            com.xiaomi.onetrack.util.o.a(fileWriter);
            throw th;
        }
        com.xiaomi.onetrack.util.o.a(fileWriter);
        com.xiaomi.onetrack.util.r.b(d, "writeData error: " + e.getMessage());
        com.xiaomi.onetrack.util.o.a(bufferedWriter2);
        com.xiaomi.onetrack.util.o.a(fileWriter);
    }

    public static void b(boolean z4) {
        File file = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_allowed");
        File file2 = new File(com.xiaomi.onetrack.f.a.a().getFilesDir(), ".ot_net_disallowed");
        try {
            if (z4) {
                file.createNewFile();
                if (file2.exists()) {
                    file2.delete();
                }
            } else {
                file2.createNewFile();
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (IOException e2) {
            com.xiaomi.onetrack.util.r.b(d, "setNetworkAccessStateEnabled: " + z4 + "failed ", e2);
        }
    }

    public static synchronized void c(boolean z4) {
        File file;
        try {
            try {
                file = new File(e());
            } catch (Exception e2) {
                com.xiaomi.onetrack.util.r.b(d, "cta removeObsoleteEvent error: " + e2.getMessage());
            }
            if (file.exists() && file.isDirectory()) {
                String str = String.format(f20087f, f20088g.format(new Date()));
                File[] fileArrListFiles = file.listFiles();
                for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                    if (fileArrListFiles[i10].isFile() && (z4 || !fileArrListFiles[i10].getName().equalsIgnoreCase(str))) {
                        fileArrListFiles[i10].delete();
                    }
                }
                if (file.listFiles().length == 0) {
                    f20091j = false;
                }
                return;
            }
            f20091j = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void a(ao aoVar) {
        if (d()) {
            if (aoVar != null && b() && !OneTrack.isDisable()) {
                f20092k = true;
                com.xiaomi.onetrack.util.j.a(new l(aoVar));
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x005e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    public static synchronized List<JSONObject> c() {
        FileReader fileReader;
        Exception e2;
        BufferedReader bufferedReader;
        File file = new File(e(), String.format(f20087f, f20088g.format(new Date())));
        ?? r32 = 0;
        r32 = 0;
        if (!file.exists()) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            try {
                fileReader = new FileReader(file);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            arrayList.add(new JSONObject(com.xiaomi.onetrack.d.a.a(com.xiaomi.onetrack.d.c.a(line))));
                        } catch (Exception e4) {
                            e2 = e4;
                            com.xiaomi.onetrack.util.r.b(d, "cta getCacheData error: " + e2.getMessage());
                            com.xiaomi.onetrack.util.o.a(bufferedReader);
                        }
                    }
                    com.xiaomi.onetrack.util.o.a(bufferedReader);
                } catch (Exception e7) {
                    e2 = e7;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    com.xiaomi.onetrack.util.o.a((Closeable) r32);
                    com.xiaomi.onetrack.util.o.a(fileReader);
                    throw th;
                }
            } catch (Exception e10) {
                fileReader = null;
                e2 = e10;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
            com.xiaomi.onetrack.util.o.a(fileReader);
            int size = arrayList.size();
            List<JSONObject> listSubList = arrayList;
            if (size > 200) {
                listSubList = arrayList.subList(arrayList.size() - 200, arrayList.size());
            }
            if (listSubList.size() > 0) {
                f20091j = true;
            }
            return listSubList;
        } catch (Throwable th4) {
            th = th4;
            r32 = file;
        }
    }
}
