package xcrash;

import A.X;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import com.market.sdk.utils.Constants$Properties;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f30144a = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};

    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return TextUtils.isDigitsOnly(str);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static String f30145a;

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0032: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:11:0x0032 */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String a(String str) throws Throwable {
            BufferedReader bufferedReader;
            BufferedReader bufferedReader2;
            BufferedReader bufferedReader3 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
                    try {
                        String line = bufferedReader.readLine();
                        bufferedReader.close();
                        try {
                            bufferedReader.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return line;
                    } catch (IOException e2) {
                        e = e2;
                        Log.e("Rom", "Unable to read prop ".concat(str), e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader3 = bufferedReader2;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader3 != null) {
                }
                throw th;
            }
        }
    }

    public static boolean a(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                return file.isDirectory();
            }
            file.mkdirs();
            return file.exists() && file.isDirectory();
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b() {
        String str;
        StringBuilder sb2 = new StringBuilder("open files:\n");
        try {
            File[] fileArrListFiles = new File("/proc/self/fd").listFiles(new a());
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

    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:35|4|(3:6|(3:38|8|41)(1:40)|39)(0))|32) */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x002f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:11:0x002f */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str) throws Throwable {
        BufferedReader bufferedReader;
        Exception e;
        BufferedReader bufferedReader2;
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader3 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(str));
            } catch (Throwable th2) {
                th = th2;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            bufferedReader = null;
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader3 != null) {
            }
            throw th;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    String strTrim = line.trim();
                    if (strTrim.length() > 0) {
                        sb2.append("  ");
                        sb2.append(strTrim);
                        sb2.append("\n");
                    }
                }
            } catch (Exception e4) {
                e = e4;
                ((Ae.b) XCrash.d).getClass();
                Log.i("xcrash", "Util getInfo(" + str + ") failed", e);
                if (bufferedReader != null) {
                    break;
                }
                return sb2.toString();
            }
            break;
        }
        bufferedReader.close();
        return sb2.toString();
    }

    public static String d(int i10, int i11, int i12) throws Throwable {
        int iMyPid = Process.myPid();
        StringBuilder sbG = androidx.constraintlayout.core.a.g("logcat:\n");
        if (i10 > 0) {
            e(iMyPid, sbG, "main", i10, 'D');
        }
        if (i11 > 0) {
            e(iMyPid, sbG, "system", i11, 'W');
        }
        if (i12 > 0) {
            e(iMyPid, sbG, "events", i11, 'I');
        }
        sbG.append("\n");
        return sbG.toString();
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0091 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(int i10, StringBuilder sb2, String str, int i11, char c6) throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        Exception e;
        String string = Integer.toString(i10);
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
        ?? r52 = "--------- tail end of log ";
        X.n(sb2, "--------- tail end of log ", str, " (");
        sb2.append(TextUtils.join(" ", array));
        sb2.append(")\n");
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new ProcessBuilder(new String[0]).command(arrayList).start().getInputStream()));
            } catch (Throwable th3) {
                th2 = th3;
                if (r52 != 0) {
                    try {
                        r52.close();
                    } catch (IOException unused) {
                    }
                }
                throw th2;
            }
        } catch (Exception e2) {
            bufferedReader = null;
            e = e2;
        } catch (Throwable th4) {
            r52 = 0;
            th2 = th4;
            if (r52 != 0) {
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
            } catch (Exception e4) {
                e = e4;
                ((Ae.b) XCrash.d).getClass();
                Log.w("xcrash", "Util run logcat command failed", e);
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

    public static String f() {
        return "memory info:\n System Summary (From: /proc/meminfo)\n" + c("/proc/meminfo") + "-\n Process Status (From: /proc/PID/status)\n" + c("/proc/self/status") + "-\n Process Limits (From: /proc/PID/limits)\n" + c("/proc/self/limits") + "-\n" + h() + "\n";
    }

    public static String g() {
        boolean zEquals;
        String str;
        String str2 = b.f30145a;
        if (str2 != null) {
            zEquals = str2.equals("MIUI");
        } else {
            if (!TextUtils.isEmpty(b.a(Constants$Properties.RO_MIUI_UI_VERSION_NAME))) {
                b.f30145a = "MIUI";
            } else if (!TextUtils.isEmpty(b.a("ro.build.version.emui"))) {
                b.f30145a = "EMUI";
            } else if (!TextUtils.isEmpty(b.a("ro.build.version.opporom"))) {
                b.f30145a = "OPPO";
            } else if (!TextUtils.isEmpty(b.a("ro.vivo.os.version"))) {
                b.f30145a = "VIVO";
            } else if (!TextUtils.isEmpty(b.a("ro.smartisan.version"))) {
                b.f30145a = "SMARTISAN";
            } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
                b.f30145a = "FLYME";
            } else {
                b.f30145a = Build.MANUFACTURER.toUpperCase();
            }
            zEquals = b.f30145a.equals("MIUI");
        }
        if (zEquals) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Method declaredMethod = cls.getDeclaredMethod("get", String.class, String.class);
                str = (String) declaredMethod.invoke(cls, "ro.product.marketname", "");
                try {
                    if (TextUtils.isEmpty(str)) {
                        str = (String) declaredMethod.invoke(cls, "ro.product.model", "");
                    }
                } catch (ClassNotFoundException e) {
                    e = e;
                    e.printStackTrace();
                } catch (IllegalAccessException e2) {
                    e = e2;
                    e.printStackTrace();
                } catch (NoSuchMethodException e4) {
                    e = e4;
                    e.printStackTrace();
                } catch (InvocationTargetException e7) {
                    e = e7;
                    e.printStackTrace();
                }
            } catch (ClassNotFoundException e10) {
                e = e10;
                str = "";
            } catch (IllegalAccessException e11) {
                e = e11;
                str = "";
            } catch (NoSuchMethodException e12) {
                e = e12;
                str = "";
            } catch (InvocationTargetException e13) {
                e = e13;
                str = "";
            }
        } else {
            str = Build.MODEL;
        }
        return str == null ? "" : str;
    }

    public static String h() {
        StringBuilder sb2 = new StringBuilder(" Process Summary (From: android.os.Debug.MemoryInfo)\n");
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "%21s %8s\n", "", "Pss(KB)"));
        sb2.append(String.format(locale, "%21s %8s\n", "", "------"));
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            sb2.append(String.format(locale, "%21s %8s\n", "Java Heap:", memoryInfo.getMemoryStat("summary.java-heap")));
            sb2.append(String.format(locale, "%21s %8s\n", "Native Heap:", memoryInfo.getMemoryStat("summary.native-heap")));
            sb2.append(String.format(locale, "%21s %8s\n", "Code:", memoryInfo.getMemoryStat("summary.code")));
            sb2.append(String.format(locale, "%21s %8s\n", "Stack:", memoryInfo.getMemoryStat("summary.stack")));
            sb2.append(String.format(locale, "%21s %8s\n", "Graphics:", memoryInfo.getMemoryStat("summary.graphics")));
            sb2.append(String.format(locale, "%21s %8s\n", "Private Other:", memoryInfo.getMemoryStat("summary.private-other")));
            sb2.append(String.format(locale, "%21s %8s\n", "System:", memoryInfo.getMemoryStat("summary.system")));
            sb2.append(String.format(locale, "%21s %8s %21s %8s\n", "TOTAL:", memoryInfo.getMemoryStat("summary.total-pss"), "TOTAL SWAP:", memoryInfo.getMemoryStat("summary.total-swap")));
        } catch (Exception e) {
            ((Ae.b) XCrash.d).getClass();
            Log.i("xcrash", "Util getProcessMemoryInfo failed", e);
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:33|3)|(3:35|4|(2:6|(3:31|8|9)))|27|12|22|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i(int i10) throws Throwable {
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
}
