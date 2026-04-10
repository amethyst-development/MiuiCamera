package C3;

import A.C0589l2;
import A.N2;
import android.app.ActivityManager;
import android.hardware.camera2.CaptureResult;
import android.os.Debug;
import android.os.Process;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.idm.api.IDMServer;
import hb.C2697a;
import j6.C2797b;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: renamed from: C3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0792u extends B3.l<Integer, B3.i> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f1594j = Wb.f.c("camera.debug.native.track_heap", false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Long f1595k = Long.valueOf(((long) Wb.f.e("camera.debug.native.track_heap.interval", 60)) * 1000);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1597m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1598n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f1599o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f1600p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f1601q;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public hb.b f1603i;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        f1596l = Wb.f.c("camera.debug.memory_asd_enable", false);
        f1597m = c3593b.d()[1];
        f1598n = Wb.f.e("camera.debug.memory_asd_sample", c3593b.d()[3]);
    }

    public static void v() {
        String strB = Wb.f.b("persist.track.malloc.enable", "false");
        String strB2 = Wb.f.b("persist.track.malloc.program", "");
        if (!"track-heap".equals(strB) || !"com.android.camera".equals(strB2)) {
            Log.d("CameraMemorySimpleASD", A.N.g("dump track-heap not enabled. enable: ", strB, ", program: ", strB2), new Object[0]);
            return;
        }
        int iMyPid = Process.myPid();
        if (iMyPid == 0) {
            return;
        }
        Locale locale = Locale.ENGLISH;
        String str = "kill -51 '" + iMyPid + "'";
        Ch.j.d(str);
        Log.d("CameraMemorySimpleASD", "execCommand: ".concat(str), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0145  */
    @Override // B3.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        long j10;
        long j11;
        boolean z4;
        String str;
        boolean z7;
        long j12;
        boolean z10;
        int i10;
        String strConcat;
        int i11;
        hb.b bVar = this.f1603i;
        if (bVar == null) {
            return;
        }
        bVar.f();
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize() >> 10;
        boolean z11 = nativeHeapAllocatedSize > hb.b.f22402l;
        if (hb.b.f22404n == null) {
            hb.b.f22404n = (ActivityManager) Global.getContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
        }
        ActivityManager activityManager = hb.b.f22404n;
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = hb.b.f22405o;
            activityManager.getMemoryInfo(memoryInfo);
            long j13 = memoryInfo.availMem >> 10;
            j10 = memoryInfo.totalMem >> 10;
            z4 = memoryInfo.lowMemory;
            j11 = j13;
        } else {
            j10 = 0;
            j11 = 0;
            z4 = false;
        }
        Locale locale = Locale.ENGLISH;
        StringBuilder sbC = C0589l2.c(j11, "getSystemAvailableMemory: available = ", "Kb, total = ");
        sbC.append(j10);
        sbC.append("Kb, threshold = ");
        int i12 = hb.b.f22403m;
        sbC.append(i12);
        sbC.append("Kb， isSystemLowMemory = ");
        sbC.append(z4);
        LogC.v("HeapMemoryManager", sbC.toString(), new Object[0]);
        boolean z12 = j11 < ((long) i12);
        if (bVar.f22411i == null) {
            long j14 = j11;
            z7 = z12;
            j12 = j14;
            z10 = z11;
            str = "HeapMemoryManager";
            i10 = 0;
            bVar.f22411i = new C2697a(bVar.d, bVar.e, bVar.f22408f, bVar.f22409g, bVar.f22410h, nativeHeapAllocatedSize, z10, j14, z7);
        } else {
            str = "HeapMemoryManager";
            z7 = z12;
            j12 = j11;
            z10 = z11;
            i10 = 0;
            bVar.f22411i = new C2697a(bVar.d, bVar.e, bVar.f22408f, bVar.f22409g, bVar.f22410h, nativeHeapAllocatedSize, z10, j12, z7);
        }
        long j15 = bVar.f22408f;
        boolean z13 = bVar.f22410h;
        StringBuilder sbC2 = C0589l2.c(j15, "meminfo{javaUsedMemory=", "Kb, nativeUsedMemory=");
        sbC2.append(nativeHeapAllocatedSize);
        sbC2.append("Kb, systemAvailableMemory=");
        sbC2.append(j12);
        sbC2.append("Kb, isJavaLowMemory=");
        sbC2.append(z13);
        sbC2.append(", isNativeLeak=");
        sbC2.append(z10);
        sbC2.append(", isSystemLowMemory=");
        String str2 = str;
        Log.d(str2, A.S.j(sbC2, z7, "}"), new Object[i10]);
        hb.b bVar2 = this.f1603i;
        C2697a c2697a = bVar2.f22411i;
        if (c2697a == null) {
            return;
        }
        if (c2697a.e) {
            bVar2.a("CameraMemorySimpleASD");
            if (!f1599o) {
                int i13 = f1597m;
                if (c2697a.d < i13) {
                    strConcat = K2.j.g(i13, "Java Available Memory less than ", "Kb;");
                    this.f1603i.getClass();
                    hb.b.b();
                    f1599o = true;
                } else {
                    strConcat = "";
                }
            }
        }
        if (c2697a.f22397g && !f1600p) {
            strConcat = strConcat + "Native Used Memory more than " + C3593b.C0436b.f29857a.d()[2] + "Kb;";
            v();
            f1600p = true;
        }
        if (c2697a.f22399i && !f1601q) {
            C3593b.C0436b.f29857a.e.getClass();
            strConcat = strConcat.concat("System Available Memory less than 200Kb;");
            f1601q = true;
        }
        if (!strConcat.isEmpty()) {
            Log.w("CameraMemorySimpleASD", strConcat, new Object[i10]);
            this.f1603i.getClass();
            Debug.MemoryInfo memoryInfo2 = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo2);
            long j16 = memoryInfo2.nativePss >> 10;
            long j17 = memoryInfo2.dalvikPss >> 10;
            long j18 = memoryInfo2.otherPss >> 10;
            long totalPss = memoryInfo2.getTotalPss() >> 10;
            long totalSwappablePss = memoryInfo2.getTotalSwappablePss() >> 10;
            StringBuilder sbC3 = C0589l2.c(totalPss, "meminfo_pss:{totalPss:", ", dalvikPss:");
            sbC3.append(j17);
            sbC3.append(", nativePss:");
            sbC3.append(j16);
            sbC3.append(", otherPss:");
            sbC3.append(j18);
            sbC3.append(", swapPss:");
            sbC3.append(totalSwappablePss);
            sbC3.append("}");
            Log.d(str2, sbC3.toString(), new Object[0]);
            this.f1603i.getClass();
            int iMyPid = Process.myPid();
            if (iMyPid == 0) {
                i11 = 0;
            } else {
                String str3 = MIVISDKConfig.getInstance().getContext().getCacheDir().getAbsolutePath() + "/debug_log/memory/smaps/";
                StringBuilder sbG = androidx.constraintlayout.core.a.g(str3);
                sbG.append("camera_app_smaps_" + System.currentTimeMillis());
                String string = sbG.toString();
                Xb.t.j(str3);
                Log.d(str2, N2.g("LowMemory -> Start to dump smaps, save as: ", string), new Object[0]);
                i11 = 0;
                Log.d(str2, "LowMemory -> Dump smaps success, end time: " + System.currentTimeMillis() + "res: " + Ch.j.d("cp /proc/" + iMyPid + "/smaps > " + string), new Object[0]);
            }
            Log.d("CameraMemorySimpleASD", A.N.g("=== Memory Info ===\n", Ch.j.d("cat /proc/meminfo"), "\n\n=== All Process Memory Info ===\n", Ch.j.d("procrank")), new Object[i11]);
            L3.l.g().a(L3.a.f4660Q0, 2000L, strConcat);
        }
        if (f1594j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f1602h >= f1595k.longValue()) {
                this.f1602h = jCurrentTimeMillis;
                v();
            }
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return f1598n * 1000;
    }

    @Override // B3.d
    public final int e() {
        return 5;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "CameraMemorySimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        if (!f1596l) {
            return false;
        }
        if (L3.l.f4731r != 1 && !C2797b.f22993i && L3.b.b != 2) {
            return false;
        }
        this.f1603i = hb.b.c();
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.I1.a();
    }
}
