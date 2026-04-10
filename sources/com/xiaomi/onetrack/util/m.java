package com.xiaomi.onetrack.util;

import A.W;
import android.text.TextUtils;
import android.util.LruCache;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* JADX INFO: loaded from: classes6.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20444a = "FileUtil";
    private static final String b = "onetrack";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20445c = "tombstone";
    private static LruCache<String, a> d = new n(1048576);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f20446a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private a() {
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.xiaomi.onetrack.util.m.a.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ a(n nVar) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.xiaomi.onetrack.util.n] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void a(String str, String str2) throws Throwable {
        BufferedWriter bufferedWriter;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ?? r12 = 0;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                a aVar = new a(r12);
                aVar.f20446a = str2;
                d.put(str, aVar);
                String strB = b();
                File file = new File(strB);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(strB, str);
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                bufferedWriter = new BufferedWriter(new FileWriter(file2), 1024);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            bufferedWriter.write(str2);
            bufferedWriter.flush();
            o.a(bufferedWriter);
        } catch (Exception e2) {
            r12 = bufferedWriter;
            e = e2;
            r.c(f20444a, "put error:" + e.toString());
            o.a((Closeable) r12);
        } catch (Throwable th3) {
            bufferedWriter2 = bufferedWriter;
            th = th3;
            o.a(bufferedWriter2);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String b() {
        return c("onetrack");
    }

    private static String c(String str) {
        String strH = W.h(new StringBuilder(com.xiaomi.onetrack.f.a.a().getFilesDir().getAbsolutePath()), File.separator, str);
        File file = new File(strH);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return strH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            d.remove(str);
            File file = new File(b(), str);
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        } catch (Exception e) {
            r.c(f20444a, "clear error:" + e.toString());
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x005e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x0017 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.xiaomi.onetrack.util.n] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static String a(String str) throws Throwable {
        ?? r02;
        BufferedReader bufferedReader;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        a aVar = d.get(str);
        if (aVar != null) {
            return aVar.f20446a;
        }
        ?? r03 = 0;
        r03 = 0;
        try {
            try {
                File file = new File(b(), str);
                StringBuilder sb2 = new StringBuilder();
                if (file.exists()) {
                    bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        } catch (Exception e) {
                            e = e;
                            r03 = bufferedReader;
                            r.c(f20444a, "get error:" + e.toString());
                            o.a((Closeable) r03);
                            return "";
                        } catch (Throwable th2) {
                            th = th2;
                            r02 = bufferedReader;
                            o.a((Closeable) r02);
                            throw th;
                        }
                    }
                } else {
                    bufferedReader = null;
                }
                String string = sb2.toString();
                a aVar2 = new a(r03);
                aVar2.f20446a = string;
                d.put(str, aVar2);
                o.a(bufferedReader);
                return string;
            } catch (Throwable th3) {
                th = th3;
                r02 = r03;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static String a() {
        return c(f20445c);
    }

    public static String[] a(String str, int i10) throws Throwable {
        String[] strArr = new String[2];
        BufferedReader bufferedReader = null;
        try {
            try {
                File file = new File(str);
                StringBuilder sb2 = new StringBuilder();
                if (file.exists()) {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                    boolean z4 = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            if (!z4) {
                                if (b.f20421k.equals(line)) {
                                    z4 = true;
                                }
                            } else {
                                strArr[0] = line;
                                z4 = false;
                            }
                            if (sb2.length() <= i10) {
                                sb2.append(line);
                                sb2.append("\n");
                            } else if (!TextUtils.isEmpty(strArr[0])) {
                                break;
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            r.c(f20444a, "readCrashFile error:", e);
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            o.a(bufferedReader);
                            throw th;
                        }
                    }
                    bufferedReader = bufferedReader2;
                }
                if (sb2.length() > i10) {
                    strArr[1] = sb2.substring(0, i10 - 1);
                } else {
                    strArr[1] = sb2.toString();
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e2) {
            e = e2;
        }
        o.a(bufferedReader);
        return strArr;
    }

    public static void a(File file) {
        try {
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        } catch (Exception e) {
            r.c(f20444a, "failed to remove file " + file.getName() + ", e :" + e.getMessage());
        }
    }
}
