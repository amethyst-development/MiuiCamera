package xcrash;

import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.lang.Thread;
import java.util.LinkedList;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes8.dex */
public final class XCrash {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30066a = false;
    public static String b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f30067c = null;
    public static Semaphore e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Context f30068f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f30069g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f30070h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Thread.UncaughtExceptionHandler f30071i;
    public static String nativeLibDir;
    public static g d = new Ae.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f30072j = new a();

    public static class InitParameters {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f30086a = null;
        public String b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30087c = 5000;
        public g d = null;
        public int e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30088f = 128;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f30089g = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f30090h = true;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30091i = 10;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30092j = 50;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30093k = 50;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f30094l = 200;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f30095m = true;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f30096n = true;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f30097o = true;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f30098p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String[] f30099q = null;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f30100r = true;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f30101s = true;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f30102t = 10;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f30103u = 50;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f30104v = 50;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f30105w = 200;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f30106x = true;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f30107y = true;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f30108z = true;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f30073A = true;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public boolean f30074B = true;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f30075C = 0;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public String[] f30076D = null;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f30077E = true;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean f30078F = true;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f30079G = true;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f30080H = 10;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f30081I = 50;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f30082J = 50;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f30083K = 200;
        public boolean L = true;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public boolean f30084M = true;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public e f30085N = null;

        public InitParameters disableAnrCrashHandler() {
            this.f30077E = false;
            return this;
        }

        public InitParameters disableJavaCrashHandler() {
            this.f30089g = false;
            return this;
        }

        public InitParameters disableNativeCrashHandler() {
            this.f30100r = false;
            return this;
        }

        public InitParameters enableAnrCrashHandler() {
            this.f30077E = true;
            return this;
        }

        public InitParameters enableJavaCrashHandler() {
            this.f30089g = true;
            return this;
        }

        public InitParameters enableNativeCrashHandler() {
            this.f30100r = true;
            return this;
        }

        public InitParameters setAnrCheckProcessState(boolean z4) {
            this.f30079G = z4;
            return this;
        }

        public InitParameters setAnrDumpFds(boolean z4) {
            this.L = z4;
            return this;
        }

        public InitParameters setAnrDumpNetwork(boolean z4) {
            this.f30084M = z4;
            return this;
        }

        public InitParameters setAnrFastCallback(e eVar) {
            this.f30085N = eVar;
            return this;
        }

        public InitParameters setAnrLogCountMax(int i10) {
            if (i10 < 1) {
                i10 = 1;
            }
            this.f30080H = i10;
            return this;
        }

        public InitParameters setAnrLogcatEventsLines(int i10) {
            this.f30082J = i10;
            return this;
        }

        public InitParameters setAnrLogcatMainLines(int i10) {
            this.f30083K = i10;
            return this;
        }

        public InitParameters setAnrLogcatSystemLines(int i10) {
            this.f30081I = i10;
            return this;
        }

        public InitParameters setAnrRethrow(boolean z4) {
            this.f30078F = z4;
            return this;
        }

        public InitParameters setAppVersion(String str) {
            this.f30086a = str;
            return this;
        }

        public InitParameters setJavaDumpAllThreads(boolean z4) {
            this.f30097o = z4;
            return this;
        }

        public InitParameters setJavaDumpAllThreadsCountMax(int i10) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f30098p = i10;
            return this;
        }

        public InitParameters setJavaDumpAllThreadsWhiteList(String[] strArr) {
            this.f30099q = strArr;
            return this;
        }

        public InitParameters setJavaDumpFds(boolean z4) {
            this.f30095m = z4;
            return this;
        }

        public InitParameters setJavaDumpNetworkInfo(boolean z4) {
            this.f30096n = z4;
            return this;
        }

        public InitParameters setJavaLogCountMax(int i10) {
            if (i10 < 1) {
                i10 = 1;
            }
            this.f30091i = i10;
            return this;
        }

        public InitParameters setJavaLogcatEventsLines(int i10) {
            this.f30093k = i10;
            return this;
        }

        public InitParameters setJavaLogcatMainLines(int i10) {
            this.f30094l = i10;
            return this;
        }

        public InitParameters setJavaLogcatSystemLines(int i10) {
            this.f30092j = i10;
            return this;
        }

        public InitParameters setJavaRethrow(boolean z4) {
            this.f30090h = z4;
            return this;
        }

        public InitParameters setLibLoader(f fVar) {
            return this;
        }

        public InitParameters setLogDir(String str) {
            this.b = str;
            return this;
        }

        public InitParameters setLogFileMaintainDelayMs(int i10) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f30087c = i10;
            return this;
        }

        public InitParameters setLogger(g gVar) {
            this.d = gVar;
            return this;
        }

        public InitParameters setNativeDumpAllThreads(boolean z4) {
            this.f30074B = z4;
            return this;
        }

        public InitParameters setNativeDumpAllThreadsCountMax(int i10) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f30075C = i10;
            return this;
        }

        public InitParameters setNativeDumpAllThreadsWhiteList(String[] strArr) {
            this.f30076D = strArr;
            return this;
        }

        public InitParameters setNativeDumpElfHash(boolean z4) {
            this.f30106x = z4;
            return this;
        }

        public InitParameters setNativeDumpFds(boolean z4) {
            this.f30108z = z4;
            return this;
        }

        public InitParameters setNativeDumpMap(boolean z4) {
            this.f30107y = z4;
            return this;
        }

        public InitParameters setNativeDumpNetwork(boolean z4) {
            this.f30073A = z4;
            return this;
        }

        public InitParameters setNativeLogCountMax(int i10) {
            if (i10 < 1) {
                i10 = 1;
            }
            this.f30102t = i10;
            return this;
        }

        public InitParameters setNativeLogcatEventsLines(int i10) {
            this.f30104v = i10;
            return this;
        }

        public InitParameters setNativeLogcatMainLines(int i10) {
            this.f30105w = i10;
            return this;
        }

        public InitParameters setNativeLogcatSystemLines(int i10) {
            this.f30103u = i10;
            return this;
        }

        public InitParameters setNativeRethrow(boolean z4) {
            this.f30101s = z4;
            return this;
        }

        public InitParameters setPlaceholderCountMax(int i10) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.e = i10;
            return this;
        }

        public InitParameters setPlaceholderSizeKb(int i10) {
            if (i10 < 0) {
                i10 = 0;
            }
            this.f30088f = i10;
            return this;
        }
    }

    public class a implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            boolean z4;
            try {
                synchronized (XCrash.class) {
                    z4 = XCrash.f30066a;
                }
                if (!z4) {
                    InitParameters initParameters = new InitParameters();
                    initParameters.setNativeDumpAllThreads(false);
                    initParameters.setLogDir(XCrash.f30069g);
                    initParameters.setNativeDumpMap(false);
                    initParameters.setNativeDumpFds(false);
                    initParameters.setJavaDumpAllThreads(false);
                    XCrash.init(XCrash.f30068f, initParameters);
                }
                XCrash.e.acquire();
                h hVar = h.f30128q;
                hVar.f30141p = XCrash.f30071i;
                hVar.uncaughtException(thread, th2);
            } catch (InterruptedException e) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "JavaCrashHandler uncaughtException failed", e);
            }
        }
    }

    public class b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            throw new RuntimeException("test java exception");
        }
    }

    public static String getLogDir() {
        return f30067c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int init(Context context) {
        return init(context, null);
    }

    public static void initHooker(Context context, String str) {
        e = new Semaphore(0);
        f30071i = Thread.getDefaultUncaughtExceptionHandler();
        f30068f = context;
        f30069g = str;
        try {
            Thread.setDefaultUncaughtExceptionHandler(f30072j);
            f30070h = true;
        } catch (Exception e2) {
            ((Ae.b) d).getClass();
            Log.e("xcrash", "JavaCrashHandler setDefaultUncaughtExceptionHandler failed", e2);
        }
    }

    public static void testJavaCrash(boolean z4) throws RuntimeException {
        if (!z4) {
            throw new RuntimeException("test java exception");
        }
        b bVar = new b();
        bVar.setName("xcrash_test_java_thread");
        bVar.start();
    }

    public static void testNativeCrash(boolean z4) {
        NativeHandler.f30061h.d(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static synchronized int init(Context context, InitParameters initParameters) {
        String str;
        String str2;
        d dVar;
        Context context2;
        if (f30066a) {
            return 0;
        }
        f30066a = true;
        if (context == null) {
            ((Ae.b) d).getClass();
            Log.w("xcrash", "XCrash init failed, Context is null !");
            return -1;
        }
        Context applicationContext = context.getApplicationContext();
        Context context3 = applicationContext != null ? applicationContext : context;
        InitParameters initParameters2 = initParameters == null ? new InitParameters() : initParameters;
        g gVar = initParameters2.d;
        if (gVar != null) {
            d = gVar;
        }
        String packageName = context3.getPackageName();
        b = packageName;
        if (TextUtils.isEmpty(packageName)) {
            b = "unknown";
        }
        if (TextUtils.isEmpty(initParameters2.f30086a)) {
            try {
                str = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
            } catch (Exception unused) {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            initParameters2.f30086a = str;
        }
        nativeLibDir = context3.getApplicationInfo().nativeLibraryDir;
        if (TextUtils.isEmpty(initParameters2.b)) {
            initParameters2.b = context3.getFilesDir() + "/tombstones";
        }
        f30067c = initParameters2.b;
        int iMyPid = Process.myPid();
        if (initParameters2.f30089g || initParameters2.f30077E) {
            String strI = i.i(iMyPid);
            if (initParameters2.f30077E && (TextUtils.isEmpty(strI) || !strI.equals(packageName))) {
                ((Ae.b) d).getClass();
                Log.d("xcrash", "XCrash won't catch ANR, processName: " + strI);
                initParameters2.f30077E = false;
            }
            str2 = strI;
        } else {
            str2 = null;
        }
        d dVar2 = d.f30113i;
        dVar2.f(initParameters2.b, initParameters2.f30091i, initParameters2.f30102t, initParameters2.f30080H, initParameters2.e, initParameters2.f30088f, initParameters2.f30087c);
        if ((initParameters2.f30089g || initParameters2.f30100r || initParameters2.f30077E) && (context3 instanceof Application)) {
            xcrash.b.f30110c.f30111a = new LinkedList<>();
            xcrash.a aVar = new xcrash.a();
            aVar.f30109a = 0;
            aVar.b = false;
            ((Application) context3).registerActivityLifecycleCallbacks(aVar);
        }
        if (initParameters2.f30089g) {
            dVar = dVar2;
            context2 = context3;
            h.f30128q.d(iMyPid, str2, f30070h, b, initParameters2.f30086a, initParameters2.b, initParameters2.f30090h, initParameters2.f30092j, initParameters2.f30093k, initParameters2.f30094l, initParameters2.f30095m, initParameters2.f30096n, initParameters2.f30097o, initParameters2.f30098p, initParameters2.f30099q);
        } else {
            dVar = dVar2;
            context2 = context3;
        }
        boolean z4 = initParameters2.f30077E;
        boolean z7 = initParameters2.f30100r;
        int iB = (z7 || z4) ? NativeHandler.f30061h.b(context2, b, initParameters2.f30086a, initParameters2.b, z7, initParameters2.f30101s, initParameters2.f30103u, initParameters2.f30104v, initParameters2.f30105w, initParameters2.f30106x, initParameters2.f30107y, initParameters2.f30108z, initParameters2.f30073A, initParameters2.f30074B, initParameters2.f30075C, initParameters2.f30076D, z4, initParameters2.f30078F, initParameters2.f30079G, initParameters2.f30081I, initParameters2.f30082J, initParameters2.f30083K, initParameters2.L, initParameters2.f30084M, initParameters2.f30085N) : 0;
        dVar.g();
        Semaphore semaphore = e;
        if (semaphore != null) {
            semaphore.release();
        }
        f30068f = null;
        return iB;
    }
}
