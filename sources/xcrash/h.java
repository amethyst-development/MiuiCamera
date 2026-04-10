package xcrash;

import A.N2;
import A.Q;
import A.S;
import A.W;
import A.X;
import E2.x;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.onetrack.util.ab;
import java.io.File;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.lang.Thread;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"StaticFieldLeak"})
public final class h implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final h f30128q = new h();
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30130c;
    public String d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f30132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f30134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f30136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f30138m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f30139n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String[] f30140o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f30129a = new Date();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f30141p = null;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Thread f30142a;
        public final /* synthetic */ Throwable b;

        public a(Thread thread, Throwable th2) {
            this.f30142a = thread;
            this.b = th2;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            try {
                h.a(h.this, this.f30142a, this.b);
            } catch (Exception e) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "JavaCrashHandler handleException failed", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a3  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.io.RandomAccessFile] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(h hVar, Thread thread, Throwable th2) throws Throwable {
        File fileB;
        String string;
        String strB;
        Object obj;
        Throwable th3;
        RandomAccessFile randomAccessFile;
        Exception exc;
        Ae.b bVar;
        N2 n22;
        StringWriter stringWriter;
        hVar.getClass();
        Date date = new Date();
        NativeHandler.f30061h.c();
        c.f30112a.getClass();
        ?? r92 = 0;
        String absolutePath = null;
        try {
            fileB = d.f30113i.b(String.format(Locale.US, "%s/%s_%020d_%s__%s%s", hVar.f30132g, "tombstone", Long.valueOf(hVar.f30129a.getTime() * 1000), hVar.e, hVar.f30130c, ".java.xcrash"));
        } catch (Exception e) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "JavaCrashHandler createLogFile failed", e);
            fileB = null;
        }
        try {
            stringWriter = new StringWriter();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            try {
                th2.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
            } catch (Exception e4) {
                e = e4;
                string = null;
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "JavaCrashHandler getEmergency failed", e);
                strB = null;
                obj = "JavaCrashHandler getEmergency failed";
                if (fileB != null) {
                }
                n22 = Ti.b.f8726c;
                if (n22 == null) {
                }
            }
            if (fileB != null) {
                try {
                    randomAccessFile = new RandomAccessFile(fileB, "rws");
                    if (strB != null) {
                        try {
                            randomAccessFile.write(strB.getBytes("UTF-8"));
                        } catch (Exception e7) {
                            e = e7;
                            ((Ae.b) XCrash.d).getClass();
                            Log.e("xcrash", "JavaCrashHandler write log file failed", e);
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (Exception e10) {
                                    exc = e10;
                                    bVar = (Ae.b) XCrash.d;
                                    bVar.getClass();
                                    Log.e("xcrash", "RandomAccessFile close failed", exc);
                                }
                            }
                        }
                    }
                    randomAccessFile.write(("backtrace feature id:\n\t" + x.c(string) + "\n\n").getBytes("UTF-8"));
                    randomAccessFile.write(("error reason:\n\t" + th2.toString() + "\n\n").getBytes("UTF-8"));
                    int i10 = hVar.f30135j;
                    if (i10 > 0 || hVar.f30133h > 0 || hVar.f30134i > 0) {
                        randomAccessFile.write(i.d(i10, hVar.f30133h, hVar.f30134i).getBytes("UTF-8"));
                    }
                    if (hVar.f30136k) {
                        randomAccessFile.write(i.b().getBytes("UTF-8"));
                    }
                    if (hVar.f30137l) {
                        randomAccessFile.write("network info:\nNot supported on Android Q (API level 29) and later.\n\n".getBytes("UTF-8"));
                    }
                    randomAccessFile.write(i.f().getBytes("UTF-8"));
                    StringBuilder sb2 = new StringBuilder("foreground:\n");
                    sb2.append(b.f30110c.b ? "yes" : "no");
                    sb2.append("\n\n");
                    randomAccessFile.write(sb2.toString().getBytes("UTF-8"));
                    if (hVar.f30138m) {
                        randomAccessFile.write(hVar.c(thread).getBytes("UTF-8"));
                    }
                    ((Ae.b) XCrash.d).getClass();
                    Log.d("xcrash", "JavaCrashHandler->dynamic common property:: null");
                    try {
                        randomAccessFile.close();
                    } catch (Exception e11) {
                        exc = e11;
                        bVar = (Ae.b) XCrash.d;
                        bVar.getClass();
                        Log.e("xcrash", "RandomAccessFile close failed", exc);
                    }
                } catch (Exception e12) {
                    e = e12;
                    randomAccessFile = null;
                } catch (Throwable th4) {
                    th3 = th4;
                    if (r92 == 0) {
                        throw th3;
                    }
                    try {
                        r92.close();
                        throw th3;
                    } catch (Exception e13) {
                        ((Ae.b) XCrash.d).getClass();
                        Log.e("xcrash", "RandomAccessFile close failed", e13);
                        throw th3;
                    }
                }
            }
            n22 = Ti.b.f8726c;
            if (n22 == null) {
                if (fileB != null) {
                    try {
                        absolutePath = fileB.getAbsolutePath();
                    } catch (Exception e14) {
                        ((Ae.b) XCrash.d).getClass();
                        Log.e("xcrash", "JavaCrashHandler callback.onCrash failed", e14);
                        return;
                    }
                }
                n22.k(absolutePath);
                return;
            }
            return;
        } catch (Throwable th5) {
            th3 = th5;
            r92 = obj;
        }
        try {
            strB = hVar.b(date, thread, string);
            obj = date;
        } catch (Exception e15) {
            e = e15;
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "JavaCrashHandler getEmergency failed", e);
            strB = null;
            obj = "JavaCrashHandler getEmergency failed";
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final String b(Date date, Thread thread, String str) {
        String str2;
        String strE;
        String[] strArr;
        ArrayList arrayList;
        int i10;
        String[] strArr2;
        ArrayList arrayList2;
        int i11;
        String str3;
        StringBuilder sb2 = new StringBuilder();
        Date date2 = this.f30129a;
        String str4 = this.d;
        String str5 = this.e;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        StringBuilder sb3 = new StringBuilder("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\nTombstone maker: 'xCrash 3.1.0'\nCrash type: 'java'\nStart time: '");
        sb3.append(simpleDateFormat.format(date2));
        sb3.append("'\nCrash time: '");
        sb3.append(simpleDateFormat.format(date));
        X.o(sb3, "'\nApp ID: '", str4, "'\nApp version: '", str5);
        sb3.append("'\nRooted: '");
        try {
            String[] strArr3 = i.f30144a;
            for (int i12 = 0; i12 < 11; i12++) {
                if (new File(strArr3[i12]).exists()) {
                    str2 = "Yes";
                    break;
                }
            }
        } catch (Exception unused) {
        }
        str2 = "No";
        sb3.append(str2);
        sb3.append("'\nAPI level: '");
        sb3.append(Build.VERSION.SDK_INT);
        sb3.append("'\nOS version: '");
        sb3.append(Build.VERSION.RELEASE);
        sb3.append("'\nABI list: '");
        sb3.append(TextUtils.join(ab.b, Build.SUPPORTED_ABIS));
        sb3.append("'\nManufacturer: '");
        sb3.append(Build.MANUFACTURER);
        sb3.append("'\nBrand: '");
        sb3.append(Build.BRAND);
        sb3.append("'\nModel: '");
        sb3.append(i.g());
        sb3.append("'\nBuild fingerprint: '");
        sb3.append(Build.FINGERPRINT);
        sb3.append("'\n");
        sb2.append(sb3.toString());
        sb2.append("pid: ");
        sb2.append(this.b);
        sb2.append(", tid: ");
        sb2.append(Process.myTid());
        sb2.append(", name: ");
        sb2.append(thread.getName());
        sb2.append("  >>> ");
        sb2.append(this.f30130c);
        sb2.append(" <<<\n\njava stacktrace:\n");
        sb2.append(str);
        sb2.append("\n");
        ArrayList<String> arrayList3 = new ArrayList();
        if (str.contains("UnsatisfiedLinkError")) {
            String[] strArrSplit = str.split("\"");
            int length = strArrSplit.length;
            int i13 = 0;
            String string = null;
            while (i13 < length) {
                String str6 = strArrSplit[i13];
                if (str6.isEmpty() || !str6.endsWith(SplitConstants.DOT_SO)) {
                    strArr = strArrSplit;
                    arrayList = arrayList3;
                    i10 = length;
                } else {
                    arrayList3.add(str6);
                    boolean z4 = true;
                    String strSubstring = str6.substring(str6.lastIndexOf(47) + 1);
                    arrayList3.add(XCrash.nativeLibDir + "/" + strSubstring);
                    StringBuilder sb4 = new StringBuilder("/vendor/lib/");
                    sb4.append(strSubstring);
                    arrayList3.add(sb4.toString());
                    arrayList3.add("/vendor/lib64/" + strSubstring);
                    arrayList3.add("/system/lib/" + strSubstring);
                    arrayList3.add("/system/lib64/" + strSubstring);
                    StringBuilder sb5 = new StringBuilder();
                    for (String str7 : arrayList3) {
                        File file = new File(str7);
                        if (file.exists() && file.isFile()) {
                            if (file.exists()) {
                                byte[] bArr = new byte[1024];
                                try {
                                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                    FileInputStream fileInputStream = new FileInputStream(file);
                                    strArr2 = strArrSplit;
                                    arrayList2 = arrayList3;
                                    while (true) {
                                        try {
                                            int i14 = fileInputStream.read(bArr, 0, 1024);
                                            if (i14 == -1) {
                                                break;
                                            }
                                            messageDigest.update(bArr, 0, i14);
                                        } catch (Exception e) {
                                            e = e;
                                            e.printStackTrace();
                                            str3 = null;
                                            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
                                            i11 = length;
                                            Date date3 = new Date(file.lastModified());
                                            sb5.append("    ");
                                            sb5.append(str7);
                                            sb5.append("(BuildId: unknown. FileSize: ");
                                            sb5.append(file.length());
                                            sb5.append(". LastModified: ");
                                            sb5.append(simpleDateFormat2.format(date3));
                                            sb5.append(". MD5: ");
                                            sb5.append(str3);
                                            sb5.append(")\n");
                                            arrayList3 = arrayList2;
                                            strArrSplit = strArr2;
                                            length = i11;
                                            z4 = true;
                                        }
                                    }
                                    fileInputStream.close();
                                    try {
                                        str3 = String.format("%032x", new BigInteger(1, messageDigest.digest()));
                                    } catch (Exception e2) {
                                        e = e2;
                                        e.printStackTrace();
                                        str3 = null;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    strArr2 = strArrSplit;
                                    arrayList2 = arrayList3;
                                }
                                SimpleDateFormat simpleDateFormat22 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
                                i11 = length;
                                Date date32 = new Date(file.lastModified());
                                sb5.append("    ");
                                sb5.append(str7);
                                sb5.append("(BuildId: unknown. FileSize: ");
                                sb5.append(file.length());
                                sb5.append(". LastModified: ");
                                sb5.append(simpleDateFormat22.format(date32));
                                sb5.append(". MD5: ");
                                sb5.append(str3);
                                sb5.append(")\n");
                            } else {
                                strArr2 = strArrSplit;
                                arrayList2 = arrayList3;
                            }
                            str3 = null;
                            SimpleDateFormat simpleDateFormat222 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
                            i11 = length;
                            Date date322 = new Date(file.lastModified());
                            sb5.append("    ");
                            sb5.append(str7);
                            sb5.append("(BuildId: unknown. FileSize: ");
                            sb5.append(file.length());
                            sb5.append(". LastModified: ");
                            sb5.append(simpleDateFormat222.format(date322));
                            sb5.append(". MD5: ");
                            sb5.append(str3);
                            sb5.append(")\n");
                        } else {
                            strArr2 = strArrSplit;
                            arrayList2 = arrayList3;
                            i11 = length;
                            X.n(sb5, "    ", str7, " (Not found)\n");
                        }
                        arrayList3 = arrayList2;
                        strArrSplit = strArr2;
                        length = i11;
                        z4 = true;
                    }
                    strArr = strArrSplit;
                    arrayList = arrayList3;
                    i10 = length;
                    string = sb5.toString();
                }
                i13++;
                arrayList3 = arrayList;
                strArrSplit = strArr;
                length = i10;
            }
            strE = Q.e("build id:\n", string, "\n");
        } else {
            strE = "";
        }
        return W.h(sb2, strE, "\n");
    }

    public final String c(Thread thread) {
        ArrayList arrayList;
        if (this.f30140o != null) {
            arrayList = new ArrayList();
            for (String str : this.f30140o) {
                try {
                    arrayList.add(Pattern.compile(str));
                } catch (Exception e) {
                    ((Ae.b) XCrash.d).getClass();
                    Log.w("xcrash", "JavaCrashHandler pattern compile failed", e);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb2 = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!key.getName().equals(thread.getName())) {
                if (arrayList != null) {
                    String name = key.getName();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((Pattern) it.next()).matcher(name).matches()) {
                        }
                    }
                }
                i11++;
                int i13 = this.f30139n;
                if (i13 <= 0 || i10 < i13) {
                    sb2.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\npid: ");
                    sb2.append(this.b);
                    sb2.append(", tid: ");
                    sb2.append(key.getId());
                    sb2.append(", name: ");
                    sb2.append(key.getName());
                    sb2.append("  >>> ");
                    sb2.append(this.f30130c);
                    sb2.append(" <<<\n\njava stacktrace:\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb2.append("    at ");
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    sb2.append("\n");
                    i10++;
                } else {
                    i12++;
                }
            }
        }
        if (allStackTraces.size() > 1) {
            if (i10 == 0) {
                sb2.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }
            sb2.append("total JVM threads (exclude the crashed thread): ");
            sb2.append(allStackTraces.size() - 1);
            sb2.append("\n");
            if (arrayList != null) {
                sb2.append("JVM threads matched whitelist: ");
                sb2.append(i11);
                sb2.append("\n");
            }
            if (this.f30139n > 0) {
                sb2.append("JVM threads ignored by max count limit: ");
                sb2.append(i12);
                sb2.append("\n");
            }
            sb2.append("dumped JVM threads:");
            sb2.append(i10);
            sb2.append("\n+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++\n");
        }
        return sb2.toString();
    }

    public final void d(int i10, String str, boolean z4, String str2, String str3, String str4, boolean z7, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, int i14, String[] strArr) {
        this.b = i10;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        this.f30130c = str;
        this.d = str2;
        this.e = str3;
        this.f30131f = z7;
        this.f30132g = str4;
        this.f30133h = i11;
        this.f30134i = i12;
        this.f30135j = i13;
        this.f30136k = z10;
        this.f30137l = z11;
        this.f30138m = z12;
        this.f30139n = i14;
        this.f30140o = strArr;
        if (z4) {
            return;
        }
        this.f30141p = Thread.getDefaultUncaughtExceptionHandler();
        try {
            Thread.setDefaultUncaughtExceptionHandler(this);
        } catch (Exception e) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "JavaCrashHandler setDefaultUncaughtExceptionHandler failed", e);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        ((Ae.b) XCrash.d).getClass();
        Log.e("xcrash", "App Crash!!!");
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f30141p;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        FutureTask futureTask = new FutureTask(new a(thread, th2), null);
        Executors.newSingleThreadExecutor().execute(futureTask);
        try {
            futureTask.get(2L, TimeUnit.SECONDS);
        } catch (Exception e) {
            g gVar = XCrash.d;
            String strH = S.h(e, new StringBuilder("JavaCrashHandler handleException timeout :"));
            ((Ae.b) gVar).getClass();
            Log.e("xcrash", strH);
        }
        if (this.f30131f) {
            if (this.f30141p != null) {
                ((Ae.b) XCrash.d).getClass();
                Log.d("xcrash", "JavaCrashHandler rethrow throwable");
                this.f30141p.uncaughtException(thread, th2);
                return;
            }
            return;
        }
        b bVar = b.f30110c;
        LinkedList<Activity> linkedList = bVar.f30111a;
        if (linkedList != null) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
            bVar.f30111a.clear();
        }
        Process.killProcess(this.b);
        System.exit(10);
    }
}
