package com.xiaomi.onetrack.util;

import A.N;
import A.W;
import A.X;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.system.Os;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f20414a = "3.1.2";
    static final String b = "OneTrack 3.1.2";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f20415c = "CrashUtil";
    public static final String d = "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***";
    public static final String e = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f20416f = "+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f20417g = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f20418h = "java";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f20419i = "tombstone";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f20420j = ".java.xcrash";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f20421k = "dynamic common property:";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f20422l = "dynamic common property:\n\t";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20423m = "%21s %8s\n";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f20424n = "%21s %8s %21s %8s\n";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String[] f20425o = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    private b() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:33|3)|(3:35|4|(2:6|(3:31|8|9)))|27|12|22|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context, int i10) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i10 + "/cmdline"));
        } catch (Exception unused) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String line = bufferedReader.readLine();
            if (!TextUtils.isEmpty(line)) {
                String strTrim = line.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                    return strTrim;
                }
            }
        } catch (Exception unused3) {
            if (bufferedReader != null) {
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
        bufferedReader.close();
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b() {
        return TextUtils.join(ab.b, Build.SUPPORTED_ABIS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c() {
        StringBuilder sb2 = new StringBuilder(" Process Summary (From: android.os.Debug.MemoryInfo)\n");
        Locale locale = Locale.US;
        sb2.append(String.format(locale, f20423m, "", "Pss(KB)"));
        sb2.append(String.format(locale, f20423m, "", "------"));
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            sb2.append(String.format(locale, f20423m, "Java Heap:", memoryInfo.getMemoryStat("summary.java-heap")));
            sb2.append(String.format(locale, f20423m, "Native Heap:", memoryInfo.getMemoryStat("summary.native-heap")));
            sb2.append(String.format(locale, f20423m, "Code:", memoryInfo.getMemoryStat("summary.code")));
            sb2.append(String.format(locale, f20423m, "Stack:", memoryInfo.getMemoryStat("summary.stack")));
            sb2.append(String.format(locale, f20423m, "Graphics:", memoryInfo.getMemoryStat("summary.graphics")));
            sb2.append(String.format(locale, f20423m, "Private Other:", memoryInfo.getMemoryStat("summary.private-other")));
            sb2.append(String.format(locale, f20423m, "System:", memoryInfo.getMemoryStat("summary.system")));
            sb2.append(String.format(locale, f20424n, "TOTAL:", memoryInfo.getMemoryStat("summary.total-pss"), "TOTAL SWAP:", memoryInfo.getMemoryStat("summary.total-swap")));
        } catch (Exception e2) {
            r.b(f20415c, "CrashUtil getProcessMemoryInfo failed", e2);
        }
        return sb2.toString();
    }

    public static String d() {
        return "memory info:\n System Summary (From: /proc/meminfo)\n" + c("/proc/meminfo") + "-\n Process Status (From: /proc/PID/status)\n" + c("/proc/self/status") + "-\n Process Limits (From: /proc/PID/limits)\n" + c("/proc/self/limits") + "-\n" + c() + "\n";
    }

    public static String e() {
        return "network info:\nNot supported on Android Q (API level 29) and later.\n\n";
    }

    public static String f() {
        String str;
        StringBuilder sb2 = new StringBuilder("open files:\n");
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new c());
            if (fileArrListFiles != null) {
                int i10 = 0;
                for (File file : fileArrListFiles) {
                    try {
                        str = Os.readlink(file.getAbsolutePath());
                    } catch (Exception unused) {
                        str = null;
                    }
                    sb2.append("    fd ");
                    sb2.append(file.getName());
                    sb2.append(": ");
                    sb2.append(TextUtils.isEmpty(str) ? "???" : str.trim());
                    sb2.append('\n');
                    i10++;
                    if (i10 > 1024) {
                        break;
                    }
                }
                if (fileArrListFiles.length > 1024) {
                    sb2.append("    ......\n");
                }
                sb2.append("    (number of FDs: ");
                sb2.append(fileArrListFiles.length);
                sb2.append(")\n");
            }
        } catch (Exception unused2) {
        }
        sb2.append('\n');
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String b(String str) {
        int iIndexOf;
        String[] strArrSplit;
        try {
            int iIndexOf2 = str.indexOf("\nbacktrace:\n");
            if (iIndexOf2 == -1 || (iIndexOf = str.indexOf("\n\n", iIndexOf2 + 12)) == -1) {
                return "";
            }
            String strSubstring = str.substring(iIndexOf2, iIndexOf);
            if (TextUtils.isEmpty(strSubstring.trim()) || (strArrSplit = strSubstring.split("\n")) == null || strArrSplit.length <= 0) {
                return "";
            }
            for (String str2 : strArrSplit) {
                int iIndexOf3 = str2.indexOf("(");
                if (iIndexOf3 != -1) {
                    String strSubstring2 = str2.substring(iIndexOf3);
                    r.a(f20415c, "getErrorReason->errorReason: " + strSubstring2);
                    return strSubstring2;
                }
            }
            return "";
        } catch (Exception e2) {
            r.b(f20415c, "getErrorReason error, e: ", e2);
            return "";
        }
    }

    public static boolean a() {
        try {
            for (String str : f20425o) {
                if (new File(str).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String a(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            str = null;
        }
        return TextUtils.isEmpty(str) ? "unknown" : str;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0055 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0057 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0006 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x0011 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0011 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    private static String a(String str, int i10) throws Throwable {
        BufferedReader bufferedReader;
        int i11;
        StringBuilder sb2 = new StringBuilder();
        ?? r12 = 0;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader(str));
                    i11 = 0;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception unused) {
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String strTrim = line.trim();
                if (strTrim.length() > 0) {
                    i11++;
                    if (i10 == 0 || i11 <= i10) {
                        sb2.append("  ");
                        sb2.append(strTrim);
                        sb2.append("\n");
                    }
                }
            } catch (Exception e4) {
                e = e4;
                bufferedReader2 = bufferedReader;
                r.c(f20415c, "CrashUtil getInfo(" + str + ") failed", e);
                r12 = bufferedReader2;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                    r12 = bufferedReader2;
                }
            } catch (Throwable th3) {
                th = th3;
                r12 = bufferedReader;
                if (r12 != 0) {
                    try {
                        r12.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
            return sb2.toString();
        }
        if (i10 > 0 && i11 > i10) {
            sb2.append("  ......\n");
            sb2.append("  (number of records: ");
            sb2.append(i11);
            sb2.append(")\n");
        }
        bufferedReader.close();
        r12 = i11;
        return sb2.toString();
    }

    private static String c(String str) {
        return a(str, 0);
    }

    public static String a(Date date, Date date2, String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(f20417g, Locale.US);
        StringBuilder sbI = N.i("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\nTombstone maker: 'OneTrack 3.1.2'\nCrash type: '", str, "'\nStart time: '");
        sbI.append(simpleDateFormat.format(date));
        sbI.append("'\nCrash time: '");
        sbI.append(simpleDateFormat.format(date2));
        X.o(sbI, "'\nApp ID: '", str2, "'\nApp version: '", str3);
        sbI.append("'\nRooted: '");
        sbI.append(a() ? "Yes" : "No");
        sbI.append("'\nAPI level: '");
        sbI.append(Build.VERSION.SDK_INT);
        sbI.append("'\nOS version: '");
        sbI.append(Build.VERSION.RELEASE);
        sbI.append("'\nABI list: '");
        sbI.append(b());
        sbI.append("'\nManufacturer: '");
        sbI.append(Build.MANUFACTURER);
        sbI.append("'\nBrand: '");
        sbI.append(Build.BRAND);
        sbI.append("'\nModel: '");
        sbI.append(Build.MODEL);
        sbI.append("'\nBuild fingerprint: '");
        return W.h(sbI, Build.FINGERPRINT, "'\n");
    }

    public static String a(int i10, int i11, int i12) throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sbG = androidx.constraintlayout.core.a.g("logcat:\n");
        if (i10 > 0) {
            a(iMyPid, sbG, "main", i10, 'D');
        }
        if (i11 > 0) {
            a(iMyPid, sbG, "system", i11, 'W');
        }
        if (i12 > 0) {
            a(iMyPid, sbG, "events", i11, 'I');
        }
        sbG.append("\n");
        return sbG.toString();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x00a2 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(int i10, StringBuilder sb2, String str, int i11, char c6) throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        Exception e2;
        String string = Integer.toString(i10);
        StringBuilder sb3 = new StringBuilder(" ");
        sb3.append(string);
        sb3.append(" ");
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        arrayList.add(Integer.toString(i11));
        arrayList.add("--pid");
        arrayList.add(string);
        arrayList.add("*:" + c6);
        Object[] array = arrayList.toArray();
        ?? r62 = "--------- tail end of log ";
        sb2.append("--------- tail end of log ");
        sb2.append(str);
        sb2.append(" (");
        sb2.append(TextUtils.join(" ", array));
        sb2.append(")\n");
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
            } catch (Throwable th3) {
                th2 = th3;
                if (r62 != 0) {
                    try {
                        r62.close();
                    } catch (IOException unused) {
                    }
                }
                throw th2;
            }
        } catch (Exception e4) {
            bufferedReader = null;
            e2 = e4;
        } catch (Throwable th4) {
            r62 = 0;
            th2 = th4;
            if (r62 != 0) {
            }
            throw th2;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append("\n");
                }
            } catch (Exception e7) {
                e2 = e7;
                r.b(f20415c, "CrashUtil run logcat command failed", e2);
                if (bufferedReader == null) {
                    return;
                }
            }
            try {
                bufferedReader.close();
                return;
            } catch (IOException unused2) {
                return;
            }
        }
    }

    public static long a(String str) {
        try {
            return new SimpleDateFormat(f20417g, Locale.US).parse(str).getTime();
        } catch (ParseException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }
}
