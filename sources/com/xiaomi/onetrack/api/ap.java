package com.xiaomi.onetrack.api;

import android.os.Process;
import android.util.Log;
import com.xiaomi.onetrack.CrashAnalysis;
import java.io.File;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ap implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19834a = "OneTrackExceptionHandler";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19835c = "tombstone";
    private static final String d = ".java.xcrash";
    private static final String e = "backtrace feature id:\n\t";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19836f = "error reason:\n\t";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f19837h = 2;
    private Thread.UncaughtExceptionHandler b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f19839i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Date f19838g = new Date();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19840j = 50;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f19841k = 50;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19842l = 200;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f19843m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f19844n = true;

    public ap(c cVar) {
        this.f19839i = cVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        Log.d(com.xiaomi.onetrack.util.r.a(f19834a), "crash happened->stacktrace: " + th2.getStackTrace());
        FutureTask futureTask = new FutureTask(new aq(this, thread, th2), null);
        com.xiaomi.onetrack.util.j.a(futureTask);
        try {
            futureTask.get(2L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            Log.e(com.xiaomi.onetrack.util.r.a(f19834a), "handleException error :" + e2.getMessage());
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler instanceof ap) {
            return;
        }
        this.b = defaultUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0166 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:74:0x017e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:75:0x0085 */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x015e -> B:74:0x017e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Thread thread, Throwable th2) throws Throwable {
        File file;
        String string;
        String strA;
        Throwable th3;
        ?? r10;
        RandomAccessFile randomAccessFile;
        StringWriter stringWriter;
        Date date = new Date();
        ?? r102 = 0;
        r102 = 0;
        r102 = 0;
        try {
            file = new File(String.format(Locale.US, "%s/%s_%020d_%s__%s%s", CrashAnalysis.getCrashPath(), f19835c, Long.valueOf(this.f19838g.getTime() * 1000), com.xiaomi.onetrack.util.b.a(com.xiaomi.onetrack.f.a.b()), com.xiaomi.onetrack.f.a.e(), d));
        } catch (Exception e2) {
            e = e2;
            file = null;
        }
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e4) {
            e = e4;
            com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler createLogFile failed", e);
        }
        try {
            stringWriter = new StringWriter();
        } catch (Exception e7) {
            e = e7;
        }
        try {
            try {
                try {
                    th2.printStackTrace(new PrintWriter(stringWriter));
                    string = stringWriter.toString();
                } catch (Exception e10) {
                    e = e10;
                    string = null;
                    com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler getEmergency failed", e);
                    strA = null;
                    if (file == null) {
                    }
                }
            } catch (Exception e11) {
                com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler close RandomAccessFile failed", e11);
                r102 = r102;
            }
            if (file == null) {
                try {
                    randomAccessFile = new RandomAccessFile(file, "rws");
                } catch (Exception e12) {
                    e = e12;
                }
                try {
                    randomAccessFile.write((e + CrashAnalysis.calculateJavaDigest(string) + "\n\n").getBytes("UTF-8"));
                    randomAccessFile.write((f19836f + th2.toString() + "\n\n").getBytes("UTF-8"));
                    if (strA != null) {
                        randomAccessFile.write(strA.getBytes("UTF-8"));
                    }
                    int i10 = this.f19842l;
                    if (i10 > 0 || this.f19840j > 0 || this.f19841k > 0) {
                        randomAccessFile.write(com.xiaomi.onetrack.util.b.a(i10, this.f19840j, this.f19841k).getBytes("UTF-8"));
                    }
                    if (this.f19843m) {
                        randomAccessFile.write(com.xiaomi.onetrack.util.b.f().getBytes("UTF-8"));
                    }
                    if (this.f19844n) {
                        randomAccessFile.write(com.xiaomi.onetrack.util.b.e().getBytes("UTF-8"));
                    }
                    randomAccessFile.write(com.xiaomi.onetrack.util.b.d().getBytes("UTF-8"));
                    randomAccessFile.write("foreground:\nyes\n\n".getBytes("UTF-8"));
                    Map<String, Object> dynamicProperty = this.f19839i.d() != null ? this.f19839i.d().getDynamicProperty("onetrack_bug_report") : null;
                    JSONObject jSONObjectA = com.xiaomi.onetrack.util.t.a(dynamicProperty, false);
                    if (jSONObjectA != null && jSONObjectA.length() != 0) {
                        randomAccessFile.write((com.xiaomi.onetrack.util.b.f20422l + jSONObjectA + "\n\n").getBytes("UTF-8"));
                    }
                    randomAccessFile.close();
                    r102 = dynamicProperty;
                } catch (Exception e13) {
                    e = e13;
                    r102 = randomAccessFile;
                    com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler write log file failed", e);
                    if (r102 != 0) {
                        r102.close();
                        r102 = r102;
                    }
                    return;
                } catch (Throwable th4) {
                    th3 = th4;
                    r10 = randomAccessFile;
                    if (r10 != 0) {
                        try {
                            r10.close();
                            throw th3;
                        } catch (Exception e14) {
                            com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler close RandomAccessFile failed", e14);
                            throw th3;
                        }
                    }
                    throw th3;
                }
                return;
            }
            return;
        } catch (Throwable th5) {
            th3 = th5;
            r10 = r102;
        }
        try {
            strA = a(date, thread, string);
        } catch (Exception e15) {
            e = e15;
            com.xiaomi.onetrack.util.r.b(f19834a, "JavaCrashHandler getEmergency failed", e);
            strA = null;
        }
    }

    private String a(Date date, Thread thread, String str) {
        return com.xiaomi.onetrack.util.b.a(this.f19838g, date, "java", com.xiaomi.onetrack.f.a.e(), com.xiaomi.onetrack.util.b.a(com.xiaomi.onetrack.f.a.b())) + "pid: " + Process.myPid() + ", tid: " + Process.myTid() + ", name: " + thread.getName() + "  >>> " + com.xiaomi.onetrack.f.a.e() + " <<<\n\njava stacktrace:\n" + str + "\n";
    }
}
