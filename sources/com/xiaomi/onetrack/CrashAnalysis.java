package com.xiaomi.onetrack;

import A.Q;
import android.content.Context;
import android.text.TextUtils;
import androidx.concurrent.futures.a;
import com.xiaomi.onetrack.api.c;
import com.xiaomi.onetrack.d.d;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.ac;
import com.xiaomi.onetrack.util.ae;
import com.xiaomi.onetrack.util.b;
import com.xiaomi.onetrack.util.m;
import com.xiaomi.onetrack.util.r;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xcrash.XCrash;

/* JADX INFO: loaded from: classes6.dex */
public class CrashAnalysis {
    public static final String ANR_CRASH = "anr";
    public static final String JAVA_CRASH = "java";
    public static final String NATIVE_CRASH = "native";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19618a = "CrashAnalysis";
    private static final String b = "backtrace feature id:\n\t";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f19619c = "error reason:\n\t";
    private static final String d = "Crash time: '";
    private static final String e = ".xcrash";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f19620f = 604800000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f19621g = 358400;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f19622h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f19623i = 20;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f19624j = "@[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19625k = "\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f19626l = "0x[0-9a-fA-F]{1,10}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f19627m = "\\d+[B,KB,MB]*";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f19628n = "((java:)|(length=)|(index=)|(Index:)|(Size:))\\d+";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f19629o = 20;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final boolean f19630p = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile CrashAnalysis f19631s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final FileProcessor[] f19632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f19633r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f19634t;

    private CrashAnalysis(Context context, c cVar) {
        try {
            Object objNewInstance = XCrash.InitParameters.class.getConstructor(null).newInstance(null);
            Boolean bool = Boolean.FALSE;
            a(objNewInstance, "setNativeDumpAllThreads", bool);
            a(objNewInstance, "setLogDir", getCrashPath());
            a(objNewInstance, "setNativeDumpMap", bool);
            a(objNewInstance, "setNativeDumpFds", bool);
            a(objNewInstance, "setJavaDumpAllThreads", bool);
            if (DeviceUtil.g()) {
                r.a(f19618a, "isMiTv:true");
                a(objNewInstance, "setAnrCheckProcessState", bool);
            } else {
                r.a(f19618a, "isMiTv:false");
            }
            XCrash.class.getDeclaredMethod("init", Context.class, objNewInstance.getClass()).invoke(null, context.getApplicationContext(), objNewInstance);
            r.a(f19618a, "XCrash init success");
            this.f19634t = true;
        } catch (Throwable th2) {
            r.c(f19618a, "XCrash init failed: ", th2);
        }
        this.f19633r = cVar;
        this.f19632q = new FileProcessor[]{new FileProcessor("java"), new FileProcessor(ANR_CRASH), new FileProcessor(NATIVE_CRASH)};
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str, String str2) {
        int iIndexOf;
        int iIndexOf2;
        String strSubstring = "uncategoried";
        if (!TextUtils.isEmpty(str)) {
            try {
                if (str2.equals(ANR_CRASH)) {
                    int iIndexOf3 = str.indexOf(" tid=1 ");
                    if (iIndexOf3 != -1 && (iIndexOf = str.indexOf("\n  at ", iIndexOf3)) != -1 && (iIndexOf2 = str.indexOf(10, iIndexOf + 6)) != -1) {
                        strSubstring = str.substring(iIndexOf + 2, iIndexOf2);
                    }
                } else {
                    int iIndexOf4 = str.indexOf(f19619c);
                    if (iIndexOf4 != -1) {
                        int i10 = iIndexOf4 + 15;
                        int iIndexOf5 = str.indexOf("\n\n", i10);
                        if (iIndexOf5 != -1) {
                            strSubstring = str.substring(i10, iIndexOf5);
                        }
                    } else if (str2.equals(NATIVE_CRASH)) {
                        String strB = b.b(str);
                        if (!TextUtils.isEmpty(strB)) {
                            strSubstring = strB;
                        }
                    }
                }
            } catch (Exception e2) {
                Q.h(e2, new StringBuilder("getErrorReasonString error: "), f19618a);
            }
        }
        return strSubstring;
    }

    public static String calculateJavaDigest(String str) {
        String[] strArrSplit = str.replaceAll("\\t", "").split("\\n");
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(strArrSplit.length, 20);
        for (int i10 = 0; i10 < iMin; i10++) {
            strArrSplit[i10] = strArrSplit[i10].replaceAll(f19628n, "$1XX").replaceAll("\\$[0-9a-fA-F]{1,10}@[0-9a-fA-F]{1,10}|@[0-9a-fA-F]{1,10}|0x[0-9a-fA-F]{1,10}", "XX").replaceAll(f19627m, "");
        }
        for (int i11 = 0; i11 < iMin && (!strArrSplit[i11].contains("...") || !strArrSplit[i11].contains("more")); i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append('\n');
        }
        return d.h(sb2.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, String str2) {
        int i10;
        int iIndexOf;
        int iIndexOf2;
        String strSubstring = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                if (str2.equals(ANR_CRASH)) {
                    int iIndexOf3 = str.indexOf(" tid=1 ");
                    if (iIndexOf3 != -1 && (iIndexOf2 = str.indexOf("\n\n", iIndexOf3)) != -1) {
                        strSubstring = calculateJavaDigest(str.substring(iIndexOf3, iIndexOf2));
                    }
                } else {
                    int iIndexOf4 = str.indexOf(b);
                    if (iIndexOf4 != -1 && (iIndexOf = str.indexOf("\n\n", (i10 = iIndexOf4 + 23))) != -1) {
                        strSubstring = str.substring(i10, iIndexOf);
                    }
                }
            } catch (Exception e2) {
                Q.h(e2, new StringBuilder("calculateFeatureId error: "), f19618a);
            }
        }
        return strSubstring;
    }

    private void e() throws Throwable {
        for (FileProcessor fileProcessor : this.f19632q) {
            fileProcessor.a();
        }
    }

    public static String getCrashPath() {
        return m.a();
    }

    public static CrashAnalysis getInstance(Context context, c cVar) {
        if (f19631s == null) {
            synchronized (CrashAnalysis.class) {
                try {
                    if (f19631s == null) {
                        f19631s = new CrashAnalysis(context, cVar);
                    }
                } finally {
                }
            }
        }
        return f19631s;
    }

    public boolean isSupport() {
        return this.f19634t;
    }

    public class FileProcessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<File> f19636a = new ArrayList();
        final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f19637c;

        public FileProcessor(String str) {
            this.f19637c = str;
            this.b = a.g(str, CrashAnalysis.e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean a(File file) {
            if (!file.getName().contains(this.b)) {
                return false;
            }
            this.f19636a.add(file);
            return true;
        }

        private String a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("__");
            if (strArrSplit.length < 2) {
                return null;
            }
            String[] strArrSplit2 = strArrSplit[0].split("_");
            if (strArrSplit2.length == 3) {
                return strArrSplit2[2];
            }
            return null;
        }

        public void a() throws Throwable {
            for (int i10 = 0; i10 < this.f19636a.size(); i10++) {
                File file = this.f19636a.get(i10);
                String absolutePath = file.getAbsoluteFile().getAbsolutePath();
                String strA = a(file.getName());
                String[] strArrA = m.a(absolutePath, CrashAnalysis.f19621g);
                r.a(CrashAnalysis.f19618a, "crash content size: " + strArrA[1].length());
                if (!TextUtils.isEmpty(strArrA[1]) && CrashAnalysis.this.f19633r != null) {
                    String strD = CrashAnalysis.d(strArrA[1], this.f19637c);
                    String strC = CrashAnalysis.c(strArrA[1], this.f19637c);
                    long jD = CrashAnalysis.d(strArrA[1]);
                    Map<String, Object> mapC = CrashAnalysis.c(strArrA[0]);
                    r.a(CrashAnalysis.f19618a, "fileName: " + absolutePath);
                    r.a(CrashAnalysis.f19618a, "feature id: " + strD);
                    r.a(CrashAnalysis.f19618a, "error: " + strC);
                    r.a(CrashAnalysis.f19618a, "crashTimeStamp: " + jD);
                    StringBuilder sb2 = new StringBuilder("dynamicCommonProperty: ");
                    sb2.append(mapC == null ? "" : mapC.toString());
                    r.a(CrashAnalysis.f19618a, sb2.toString());
                    CrashAnalysis.this.f19633r.a(strArrA[1], strC, this.f19637c, strA, strD, jD, mapC, false);
                    m.a(new File(absolutePath));
                    r.a(CrashAnalysis.f19618a, "remove reported crash file");
                }
            }
        }
    }

    private long b() {
        long jC = ac.c();
        if (jC == 0) {
            r.a(f19618a, "no ticket data found, return max count");
            return 10L;
        }
        long jB = ae.b();
        if (jC / 100 != jB) {
            r.a(f19618a, "no today's ticket, return max count");
            return 10L;
        }
        long j10 = jC - (jB * 100);
        r.a(f19618a, "today's remain ticket is " + j10);
        return j10;
    }

    public static void a(Context context) {
        try {
            com.xiaomi.onetrack.f.a.a(context.getApplicationContext());
            XCrash.class.getDeclaredMethod("initHooker", Context.class, String.class).invoke(null, context.getApplicationContext(), getCrashPath());
            r.a(f19618a, "registerHook succeeded");
        } catch (Throwable th2) {
            r.c(f19618a, "registerHook failed: ", th2);
        }
    }

    private void a() {
        try {
            if (!d()) {
                r.a(f19618a, "no crash file found");
            } else {
                e();
            }
        } catch (Throwable th2) {
            r.b(f19618a, "processCrash error: ", th2);
        }
    }

    private void a(Object obj, String str, Object obj2) throws Exception {
        obj.getClass().getDeclaredMethod(str, obj2.getClass() == Boolean.class ? Boolean.TYPE : obj2.getClass()).invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long d(String str) {
        int i10;
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            int iIndexOf2 = str.indexOf(d);
            if (iIndexOf2 == -1 || (iIndexOf = str.indexOf("'\n", (i10 = iIndexOf2 + 13))) == -1) {
                return 0L;
            }
            return b.a(str.substring(i10, iIndexOf));
        } catch (Exception e2) {
            Q.h(e2, new StringBuilder("getCrashTimeStamp error: "), f19618a);
            return 0L;
        }
    }

    private void a(long j10) {
        ac.c((ae.b() * 100) + j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> c(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str.substring(1));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.opt(next));
                }
            } catch (Exception e2) {
                r.b(f19618a, "getDynamicCommonProperty error：", e2);
            }
        }
        return map;
    }

    private boolean d() {
        boolean z4;
        Iterator<File> it;
        List<File> listC = c();
        long jB = b();
        if (listC == null || listC.size() <= 0) {
            z4 = false;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB2 = ac.b();
            long j10 = ae.f20408a;
            if (jB2 > jCurrentTimeMillis) {
                jB2 = jCurrentTimeMillis - ae.f20408a;
            }
            Iterator<File> it2 = listC.iterator();
            long j11 = 0;
            long j12 = 0;
            boolean z7 = false;
            while (it2.hasNext()) {
                File next = it2.next();
                long jLastModified = next.lastModified();
                if (jLastModified < jCurrentTimeMillis - j10 || jLastModified > jCurrentTimeMillis) {
                    it = it2;
                    r.a(f19618a, "remove obsolete crash files: " + next.getName());
                    m.a(next);
                } else {
                    if (jLastModified <= jB2) {
                        r.a(f19618a, "found already reported crash file, ignore");
                    } else if (jB > j11) {
                        FileProcessor[] fileProcessorArr = this.f19632q;
                        int length = fileProcessorArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            Iterator<File> it3 = it2;
                            if (fileProcessorArr[i10].a(next)) {
                                r.a(f19618a, "find crash file:" + next.getName());
                                jB--;
                                z7 = true;
                                if (j12 < jLastModified) {
                                    j12 = jLastModified;
                                }
                            }
                            i10++;
                            it2 = it3;
                        }
                    }
                    it = it2;
                }
                it2 = it;
                j10 = ae.f20408a;
                j11 = 0;
            }
            if (j12 > j11) {
                ac.b(j12);
            }
            z4 = z7;
        }
        if (z4) {
            a(jB);
        }
        return z4;
    }

    private List<File> c() {
        File[] fileArrListFiles = new File(getCrashPath()).listFiles();
        if (fileArrListFiles == null) {
            r.a(f19618a, "this path does not denote a directory, or if an I/O error occurs.");
            return null;
        }
        List<File> listAsList = Arrays.asList(fileArrListFiles);
        Collections.sort(listAsList, new Comparator<File>() { // from class: com.xiaomi.onetrack.CrashAnalysis.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(File file, File file2) {
                return (int) (file.lastModified() - file2.lastModified());
            }
        });
        int size = listAsList.size();
        if (size <= 20) {
            return listAsList;
        }
        int i10 = size - 20;
        for (int i11 = 0; i11 < i10; i11++) {
            m.a(listAsList.get(i11));
        }
        return listAsList.subList(i10, size);
    }
}
