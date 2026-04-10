package xcrash;

import A.C0644w3;
import A.N2;
import Eg.J;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.util.ab;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"StaticFieldLeak"})
class NativeHandler {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NativeHandler f30061h = new NativeHandler();
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30063c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f30064f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30062a = 25000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30065g = false;

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            NativeHandler.nativeTraceSignalInit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void crashCallback(String str, String str2, boolean z4, boolean z7, String str3) throws Throwable {
        b bVar;
        LinkedList<Activity> linkedList;
        String string;
        ((Ae.b) XCrash.d).getClass();
        Log.d("xcrash", "NativeHandler crashCallback start ...");
        if (!TextUtils.isEmpty(str)) {
            if (z4) {
                try {
                } catch (Exception e) {
                    ((Ae.b) XCrash.d).getClass();
                    Log.e("xcrash", "NativeHandler getStacktraceByThreadName failed", e);
                }
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    Thread key = entry.getKey();
                    if (!z7 || !key.getName().equals("main")) {
                        if (z7 || !key.getName().contains(str3)) {
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (StackTraceElement stackTraceElement : entry.getValue()) {
                        sb2.append("    at ");
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    string = sb2.toString();
                    if (!TextUtils.isEmpty(string)) {
                        J.a(str, "java stacktrace:\n", string);
                    }
                }
                string = null;
                if (!TextUtils.isEmpty(string)) {
                }
            }
            J.a(str, "memory info:\n", i.h());
            J.a(str, "foreground:\n", b.f30110c.b ? "yes" : "no");
            ((Ae.b) XCrash.d).getClass();
            Log.d("xcrash", "crashCallback->dynamic common property: null");
        }
        if (f30061h.f30063c || (linkedList = (bVar = b.f30110c).f30111a) == null) {
            return;
        }
        Iterator<Activity> it = linkedList.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
        bVar.f30111a.clear();
    }

    private static native int nativeInit(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z4, boolean z7, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i14, String[] strArr, boolean z15, boolean z16, int i15, int i16, int i17, boolean z17, boolean z18);

    private static native void nativeNotifyJavaCrashed();

    private static native void nativeTestCrash(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeTraceSignalInit();

    private static void traceCallback(String str, String str2) throws Throwable {
        boolean zE;
        ((Ae.b) XCrash.d).getClass();
        Log.d("xcrash", "NativeHandler traceCallback start");
        if (TextUtils.isEmpty(str)) {
            ((Ae.b) XCrash.d).getClass();
            Log.w("xcrash", "NativeHandler traceCallback, logPath is empty");
            return;
        }
        J.a(str, "memory info:\n", i.h());
        J.a(str, "foreground:\n", b.f30110c.b ? "yes" : "no");
        Log.i("xcrash", "traceCallback->dynamic common property: null");
        NativeHandler nativeHandler = f30061h;
        if (nativeHandler.e) {
            Context context = nativeHandler.b;
            long j10 = nativeHandler.f30062a;
            ActivityManager activityManager = (ActivityManager) context.getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
            if (activityManager != null) {
                int iMyPid = Process.myPid();
                long j11 = j10 / 500;
                for (int i10 = 0; i10 < j11; i10++) {
                    List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                    if (processesInErrorState != null) {
                        g gVar = XCrash.d;
                        String strI = C0644w3.i("processErrorList is NOT null !!!!, i = ", i10);
                        ((Ae.b) gVar).getClass();
                        Log.e("xcrash", strI);
                        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                            g gVar2 = XCrash.d;
                            StringBuilder sb2 = new StringBuilder("errorStateInfo.pid = ");
                            androidx.concurrent.futures.a.h(sb2, processErrorStateInfo.pid, ", my pid = ", iMyPid, ", errorStateInfo.condition = ");
                            sb2.append(processErrorStateInfo.condition);
                            String string = sb2.toString();
                            ((Ae.b) gVar2).getClass();
                            Log.e("xcrash", string);
                            if (processErrorStateInfo.pid == iMyPid && processErrorStateInfo.condition == 2) {
                                ((Ae.b) XCrash.d).getClass();
                                Log.e("xcrash", "My Process is not responding !!!!");
                            }
                        }
                    } else {
                        ((Ae.b) XCrash.d).getClass();
                        Log.e("xcrash", "processErrorList is null !!!! poll = " + j11 + ", i = " + i10);
                    }
                    try {
                        Thread.sleep(500L);
                    } catch (Exception e) {
                        ((Ae.b) XCrash.d).getClass();
                        Log.e("xcrash", "checkProcessAnrState Thread.sleep failed,", e);
                    }
                }
            }
            d.f30113i.h(new File(str));
            ((Ae.b) XCrash.d).getClass();
            Log.w("xcrash", "NativeHandler traceCallback, not an ANR !");
            return;
        }
        d dVar = d.f30113i;
        if (i.a(dVar.f30114a)) {
            try {
                zE = dVar.e(new File(dVar.f30114a), ".anr.xcrash", dVar.d);
            } catch (Exception e2) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "FileManager maintainAnr failed", e2);
                zE = false;
            }
        } else {
            zE = false;
        }
        if (!zE) {
            ((Ae.b) XCrash.d).getClass();
            Log.w("xcrash", "NativeHandler traceCallback, maintainAnr failed !");
            return;
        }
        String str3 = str.substring(0, str.length() - 13) + ".anr.xcrash";
        File file = new File(str);
        if (!file.renameTo(new File(str3))) {
            dVar.h(file);
            return;
        }
        N2 n22 = Ti.b.d;
        if (n22 != null) {
            try {
                n22.k(str3);
            } catch (Exception e4) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "NativeHandler ANR callback.onCrash failed", e4);
            }
        }
    }

    private static void traceCallbackBeforeDump() {
        ((Ae.b) XCrash.d).getClass();
        Log.d("xcrash", "NativeHandler traceCallbackBeforeDump start");
        e eVar = f30061h.f30064f;
        if (eVar != null) {
            try {
                ((N2) eVar).k(null);
            } catch (Exception e) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "NativeHandler ANR fastCallback.onCrash failed", e);
            }
        }
    }

    private static void traceSignalInit() {
        new Handler(Looper.getMainLooper()).post(new a());
    }

    public final int b(Context context, String str, String str2, String str3, boolean z4, boolean z7, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i13, String[] strArr, boolean z15, boolean z16, boolean z17, int i14, int i15, int i16, boolean z18, boolean z19, e eVar) {
        try {
            System.loadLibrary("xcrash");
            this.b = context;
            this.f30063c = z7;
            this.d = z15;
            this.e = z17;
            this.f30064f = eVar;
            this.f30062a = z16 ? 25000L : 45000L;
            try {
                if (nativeInit(Build.VERSION.SDK_INT, Build.VERSION.RELEASE, TextUtils.join(ab.b, Build.SUPPORTED_ABIS), Build.MANUFACTURER, Build.BRAND, i.g(), Build.FINGERPRINT, str, str2, context.getApplicationInfo().nativeLibraryDir, str3, z4, z7, i10, i11, i12, z10, z11, z12, z13, z14, i13, strArr, z15, z16, i14, i15, i16, z18, z19) == 0) {
                    this.f30065g = true;
                    return 0;
                }
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "NativeHandler init failed");
                return -3;
            } catch (Throwable th2) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "NativeHandler init failed", th2);
                return -3;
            }
        } catch (Throwable th3) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "NativeHandler System.loadLibrary failed", th3);
            return -2;
        }
    }

    public final void c() {
        if (this.f30065g && this.d) {
            nativeNotifyJavaCrashed();
        }
    }

    public final void d(boolean z4) {
        if (this.f30065g) {
            nativeTestCrash(z4 ? 1 : 0);
        }
    }
}
