package Lh;

import A.C0594m2;
import A.N;
import K2.j;
import V1.A;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import dalvik.system.PathClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static int f5017A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static int f5018B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Class f5026k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final PathClassLoader f5027l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Constructor<Class> f5028m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Method f5032q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Method f5033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Context f5034s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f5041z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f5019a = Pattern.compile("Inc ([A-Z]+)([\\d]+)");
    public static final Pattern b = Pattern.compile("MT([\\d]{2})([\\d]+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f5020c = null;
    public static int d = -2;
    public static int e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f5021f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f5022g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f5023h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f5024i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f5025j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Object f5029n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Method f5030o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Method f5031p = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f5035t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f5036u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f5037v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f5038w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f5039x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f5040y = 3;

    /* JADX INFO: renamed from: Lh.a$a, reason: collision with other inner class name */
    public static class C0071a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5042a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5043c;
        public int d;
        public int e;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CpuInfo{id=");
            sb2.append(this.f5042a);
            sb2.append(", implementor=");
            A.j(sb2, ", architecture=", this.b);
            sb2.append(this.f5043c);
            sb2.append(", part=");
            A.j(sb2, ", maxFreq=", this.d);
            return N.h(sb2, this.e, '}');
        }
    }

    static {
        f5028m = null;
        f5032q = null;
        f5033r = null;
        try {
            if (Build.VERSION.SDK_INT > 33) {
                PathClassLoader pathClassLoader = new PathClassLoader("/system_ext/framework/MiuiBooster.jar", ClassLoader.getSystemClassLoader());
                f5027l = pathClassLoader;
                f5026k = pathClassLoader.loadClass("com.miui.performance.DeviceLevelUtils");
            } else {
                PathClassLoader pathClassLoader2 = new PathClassLoader("/system/framework/MiuiBooster.jar", ClassLoader.getSystemClassLoader());
                f5027l = pathClassLoader2;
                f5026k = pathClassLoader2.loadClass("com.miui.performance.DeviceLevelUtils");
            }
            Class cls = f5026k;
            f5028m = cls.getConstructor(Context.class);
            f5032q = cls.getDeclaredMethod("getMiuiLiteVersion", null);
        } catch (Exception e2) {
            Log.e("DeviceUtils", "static init(): Load Class Exception:" + e2);
        }
        PathClassLoader pathClassLoader3 = f5027l;
        if (pathClassLoader3 != null) {
            try {
                Class<?> clsLoadClass = pathClassLoader3.loadClass("com.miui.performance.ComputilityLevelUtils");
                clsLoadClass.getConstructor(null);
                clsLoadClass.getDeclaredMethod("initComputilityLevel", null);
                clsLoadClass.getDeclaredMethod("getComputilityVersion", null);
                clsLoadClass.getDeclaredMethod("getComputilityLevel", null);
            } catch (Exception e4) {
                Log.e("DeviceUtils", "static init: ComputilityLevel Load Class Exception:" + e4);
            }
        }
        try {
            f5033r = f5026k.getDeclaredMethod("getMiuiMiddleVersion", null);
        } catch (Exception e7) {
            Log.e("DeviceUtils", "static init(): Load MiuiMiddle Class Exception:" + e7);
        }
        if (f5026k == null) {
            Log.e("DeviceUtils", "static init(): MiuiBooster is not in this rom");
        }
    }

    public static Context a() {
        if (f5034s == null) {
            try {
                Application application = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
                if (application != null) {
                    f5034s = application.getApplicationContext();
                }
            } catch (Exception e2) {
                Log.e("DeviceUtils", "android.app.ActivityThread Exception:" + e2);
            }
        }
        if (f5034s == null) {
            try {
                Application application2 = (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", null).invoke(null, null);
                if (application2 != null) {
                    f5034s = application2.getApplicationContext();
                }
            } catch (Exception e4) {
                Log.e("DeviceUtils", "android.app.AppGlobals Exception:" + e4);
            }
        }
        return f5034s;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b() {
        int iIntValue;
        int i10;
        Object objE;
        int i11;
        int iIntValue2;
        Object objE2;
        int i12;
        int i13 = f5036u;
        int i14 = f5035t;
        if (i13 == i14 && (i12 = f5022g) != -1) {
            return i12;
        }
        f5036u = i14;
        int iC = 2;
        if (h()) {
            try {
                objE = e();
            } catch (Exception e2) {
                C0594m2.m(e2, new StringBuilder("getDeviceLevel failed , e:"), "DeviceUtils");
                iIntValue = -1;
            }
            if (objE == null) {
                throw new Exception("perf is null!");
            }
            iIntValue = ((Integer) f5031p.invoke(objE, Integer.valueOf(i14))).intValue();
            if (iIntValue == f5041z) {
                i10 = 0;
            } else if (iIntValue == f5017A) {
                i10 = 1;
            } else if (iIntValue == f5018B) {
                i10 = 2;
            }
        } else {
            i10 = -1;
        }
        f5022g = i10;
        if (i10 != -1 || i10 != -1) {
            return i10;
        }
        if (j()) {
            f5022g = 0;
        } else {
            int iC2 = c(f5039x);
            int iC3 = c(f5038w);
            int i15 = f5040y;
            if (i15 != f5039x ? f5036u != i14 || (i11 = f5024i) == -1 : f5036u != i14 || (i11 = f5023h) == -1) {
                if (h()) {
                    try {
                        objE2 = e();
                    } catch (Exception e4) {
                        C0594m2.m(e4, new StringBuilder("getDeviceLevel failed , e:"), "DeviceUtils");
                        iIntValue2 = -1;
                    }
                    if (objE2 == null) {
                        throw new Exception("perf is null!");
                    }
                    iIntValue2 = ((Integer) f5030o.invoke(objE2, Integer.valueOf(i14), Integer.valueOf(i15))).intValue();
                    if (iIntValue2 == f5041z) {
                        iC = 0;
                    } else if (iIntValue2 == f5017A) {
                        iC = 1;
                    } else if (iIntValue2 != f5018B) {
                    }
                    if (iC == -1) {
                    }
                } else {
                    iC = -1;
                    if (iC == -1) {
                        f5036u = i14;
                        if (i15 == f5039x) {
                            f5023h = iC;
                        } else if (i15 == f5040y) {
                            f5024i = iC;
                        } else if (i15 != f5038w) {
                            i11 = -1;
                        }
                        i11 = iC;
                    } else {
                        iC = c(i15);
                        f5036u = i14;
                        if (i15 == f5039x) {
                            f5023h = iC;
                        } else if (i15 == f5040y) {
                            f5024i = iC;
                        } else if (i15 == f5038w) {
                        }
                        i11 = iC;
                    }
                }
            }
            int[] iArr = {iC2, iC3, i11};
            int i16 = iArr[0];
            for (int i17 = 0; i17 < 3; i17++) {
                int i18 = iArr[i17];
                if (i18 > -1 && i18 < i16) {
                    i16 = i18;
                }
            }
            f5022g = i16;
        }
        return f5022g;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(int i10) {
        String str;
        int i11;
        String strGroup;
        String strGroup2;
        String strGroup3;
        String strGroup4;
        Scanner scanner;
        int i12 = 0;
        if (i10 == f5038w) {
            int iG = g();
            if (iG > 6) {
                return 2;
            }
            if (iG > 4) {
                return 1;
            }
            if (iG > 0) {
                return 0;
            }
        } else if (i10 == f5039x) {
            try {
                scanner = new Scanner(new File("/proc/cpuinfo"));
            } catch (Exception e2) {
                Log.e("DeviceUtils", "getChipSetFromCpuInfo failed", e2);
            }
            while (scanner.hasNextLine()) {
                try {
                    String strNextLine = scanner.nextLine();
                    if (!scanner.hasNextLine()) {
                        String[] strArrSplit = strNextLine.split(": ");
                        if (strArrSplit.length > 1) {
                            str = strArrSplit[1];
                            scanner.close();
                            break;
                        }
                        Log.e("DeviceUtils", "getChipSetFromCpuInfo failed", e2);
                        str = "";
                    }
                } finally {
                }
            }
            scanner.close();
            str = "";
            if (str.length() <= 0) {
                i11 = -1;
            } else if (str.contains("Qualcomm")) {
                Matcher matcher = f5019a.matcher(str);
                if (matcher.find() && (strGroup3 = matcher.group(1)) != null && (strGroup4 = matcher.group(2)) != null) {
                    String lowerCase = strGroup3.toLowerCase(Locale.ENGLISH);
                    if (lowerCase.equals("sm")) {
                        int i13 = Integer.parseInt(strGroup4.substring(0, 1));
                        i11 = i13 >= 8 ? 2 : i13 >= 7 ? 1 : 0;
                    } else if (lowerCase.equals("sdm")) {
                        if (Integer.parseInt(strGroup4.substring(0, 1)) >= 7) {
                        }
                    } else if (lowerCase.equals("msm")) {
                    }
                }
            } else {
                Matcher matcher2 = b.matcher(str);
                if (matcher2.find() && (strGroup = matcher2.group(1)) != null && (strGroup2 = matcher2.group(2)) != null) {
                    int i14 = Integer.parseInt(strGroup);
                    int i15 = Integer.parseInt(strGroup2);
                    if (i14 != 68 || i15 < 73) {
                    }
                }
                i11 = -1;
            }
            if (i11 != -1) {
                return i11;
            }
            ArrayList<C0071a> arrayList = new ArrayList();
            try {
                Scanner scanner2 = new Scanner(new File("/proc/cpuinfo"));
                C0071a c0071aM = null;
                while (scanner2.hasNextLine()) {
                    try {
                        String[] strArrSplit2 = scanner2.nextLine().split(": ");
                        if (strArrSplit2.length > 1) {
                            c0071aM = m(strArrSplit2, arrayList, c0071aM);
                        }
                    } finally {
                    }
                }
                scanner2.close();
            } catch (Exception e4) {
                Log.e("DeviceUtils", "getChipSetFromCpuInfo failed", e4);
            }
            int i16 = arrayList.size() < 8 ? 0 : -1;
            int i17 = 0;
            int i18 = 0;
            for (C0071a c0071a : arrayList) {
                if (c0071a.f5043c < 8) {
                    i16 = 0;
                }
                int i19 = c0071a.e;
                if (i19 > i17) {
                    i17 = i19;
                }
                if (i19 >= 2000000) {
                    i18++;
                }
            }
            if (i16 != -1) {
                return i16;
            }
            if (i18 >= 4) {
                if (i17 > 2700000) {
                    i12 = 2;
                } else if (i17 > 2300000) {
                    i12 = 1;
                }
            } else if (i17 > 2300000) {
            }
            return i12;
        }
        return -1;
    }

    public static int d() {
        int iIntValue;
        Object objE;
        if (!j()) {
            d = 0;
            return 0;
        }
        int i10 = d;
        if (i10 != -2) {
            return i10;
        }
        try {
            objE = e();
        } catch (Exception e2) {
            C0594m2.m(e2, new StringBuilder("getMiuiLiteVersion failed , e:"), "DeviceUtils");
            iIntValue = -1;
        }
        if (objE == null) {
            throw new Exception("perf is null!");
        }
        if (f5032q == null) {
            f5032q = f5026k.getDeclaredMethod("getMiuiLiteVersion", null);
        }
        iIntValue = ((Integer) f5032q.invoke(objE, null)).intValue();
        if (iIntValue >= 2) {
            d = iIntValue;
        } else {
            d = 1;
        }
        return d;
    }

    public static Object e() {
        Constructor<Class> constructor;
        if (f5029n == null) {
            try {
                Context contextA = a();
                if (contextA == null || (constructor = f5028m) == null) {
                    throw new Exception("getAppContext fail");
                }
                f5029n = constructor.newInstance(contextA);
            } catch (Exception e2) {
                Log.e("DeviceUtils", "getPerf DeviceUtils(): newInstance Exception:" + e2);
                e2.printStackTrace();
            }
        }
        return f5029n;
    }

    public static Object f(Class cls, String str) throws Exception {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    public static int g() {
        if (f5025j == Integer.MAX_VALUE) {
            try {
                f5025j = (int) (((((Long) Class.forName("miui.util.HardwareInfo").getMethod("getTotalPhysicalMemory", null).invoke(null, null)).longValue() / 1024) / 1024) / 1024);
            } catch (Throwable th2) {
                Log.e("DeviceUtils", th2.getMessage());
                f5025j = 0;
            }
        }
        return f5025j;
    }

    public static boolean h() {
        boolean z4 = f5037v;
        if (z4) {
            return z4;
        }
        try {
            Class cls = f5026k;
            if (cls == null) {
                return z4;
            }
            Class cls2 = Integer.TYPE;
            f5030o = cls.getDeclaredMethod("getDeviceLevel", cls2, cls2);
            f5031p = cls.getDeclaredMethod("getDeviceLevel", cls2);
            f5038w = ((Integer) f(cls, "DEVICE_LEVEL_FOR_RAM")).intValue();
            f5039x = ((Integer) f(cls, "DEVICE_LEVEL_FOR_CPU")).intValue();
            f5040y = ((Integer) f(cls, "DEVICE_LEVEL_FOR_GPU")).intValue();
            f5041z = ((Integer) f(cls, "LOW_DEVICE")).intValue();
            f5017A = ((Integer) f(cls, "MIDDLE_DEVICE")).intValue();
            f5018B = ((Integer) f(cls, "HIGH_DEVICE")).intValue();
            ((Integer) f(cls, "DEVICE_LEVEL_UNKNOWN")).getClass();
            f5037v = true;
        } catch (Exception e2) {
            Log.e("DeviceUtils", "initDeviceLevelInfo Fail: Exception:" + e2);
        }
        return f5037v;
    }

    public static boolean i() {
        if (f5021f == null) {
            Method method = b.b;
            String str = "false";
            if (method != null) {
                try {
                    str = (String) method.invoke(null, "ro.config.low_ram.support_miuilite_plus", "false");
                } catch (Exception e2) {
                    Log.e("LiteSystemProperties", "key: ro.config.low_ram.support_miuilite_plus detail:" + e2);
                }
            }
            f5021f = Boolean.valueOf(com.xiaomi.onetrack.util.a.f20365i.contentEquals(str));
        }
        return f5021f.booleanValue();
    }

    public static boolean j() {
        if (f5020c == null) {
            try {
                Boolean bool = (Boolean) Class.forName("miui.os.Build").getDeclaredField("IS_MIUI_LITE_VERSION").get(null);
                bool.booleanValue();
                f5020c = bool;
            } catch (Throwable th2) {
                Log.i("DeviceUtils", "isMiuiLiteRom failed", th2);
                f5020c = null;
            }
        }
        return Boolean.TRUE.equals(f5020c);
    }

    public static boolean k() {
        return j() && d() >= 2;
    }

    public static boolean l() {
        if (e == -2) {
            try {
                Object objInvoke = f5033r.invoke(e(), null);
                if (objInvoke != null) {
                    e = ((Integer) objInvoke).intValue();
                } else {
                    e = -1;
                }
            } catch (Exception e2) {
                e = -1;
                C0594m2.m(e2, new StringBuilder("getMiuiMiddleVersion failed , e:"), "DeviceUtils");
            }
        }
        return e >= 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0071a m(String[] strArr, ArrayList arrayList, C0071a c0071a) throws Throwable {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        String strTrim = strArr[1].trim();
        if (strArr[0].contains("processor") && TextUtils.isDigitsOnly(strTrim)) {
            c0071a = new C0071a();
            int i10 = Integer.parseInt(strTrim);
            c0071a.f5042a = i10;
            Locale locale = Locale.ENGLISH;
            FileInputStream fileInputStream2 = null;
            line = null;
            String line = null;
            try {
                fileInputStream = new FileInputStream(j.g(i10, "/sys/devices/system/cpu/cpu", "/cpufreq/cpuinfo_max_freq"));
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    try {
                        line = bufferedReader.readLine();
                        try {
                            fileInputStream.close();
                        } catch (IOException unused) {
                        }
                    } catch (IOException unused2) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (bufferedReader != null) {
                        }
                        if (line != null) {
                        }
                        arrayList.add(c0071a);
                        return c0071a;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (bufferedReader == null) {
                            throw th;
                        }
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (IOException unused5) {
                            throw th;
                        }
                    }
                } catch (IOException unused6) {
                    bufferedReader = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (IOException unused7) {
                bufferedReader = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
            try {
                bufferedReader.close();
            } catch (IOException unused8) {
            }
            if (line != null) {
                c0071a.e = Integer.parseInt(line);
            }
            arrayList.add(c0071a);
        } else if (c0071a != null) {
            String str = strArr[0];
            if (str.contains("CPU implementer")) {
                c0071a.b = n(strTrim);
            } else if (str.contains("CPU architecture")) {
                c0071a.f5043c = n(strTrim);
            } else if (str.contains("CPU part")) {
                c0071a.d = n(strTrim);
            }
        }
        return c0071a;
    }

    public static int n(String str) {
        return str.startsWith("0x") ? Integer.parseInt(str.substring(2), 16) : Integer.parseInt(str);
    }
}
