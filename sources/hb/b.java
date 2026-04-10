package hb;

import A.C0644w3;
import A.N2;
import A.Q;
import A.RunnableC0567h0;
import A.W;
import Ka.c;
import P9.n;
import Wb.f;
import Xb.t;
import android.app.ActivityManager;
import android.os.Debug;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import com.xiaomi.camera.mivi.qcom.ImageReceiverFactory;
import com.xiaomi.camera.mivi.qcom.ParallelTaskDataConverter;
import com.xiaomi.idm.api.IDMServer;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import ka.C2844b;
import w7.C3593b;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile b f22400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f22401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f22402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f22403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static ActivityManager f22404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ActivityManager.MemoryInfo f22405o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Long> f22406a = new HashMap<>();
    public final Runtime b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22407c;
    public long d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f22408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f22409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C2697a f22411i;

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int i10 = c3593b.d()[0];
        int i11 = c3593b.d()[2];
        c3593b.e.getClass();
        f22401k = f.f("camera.debug.java_low_memory_threshold_mb", i10) << 10;
        f22402l = f.f("camera.debug.native_leak_threshold_mb", i11) << 10;
        f22403m = f.e("camera.debug.low_memory_threshold_mb", 200) << 10;
        f22404n = (ActivityManager) Global.getContext().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
        f22405o = new ActivityManager.MemoryInfo();
    }

    public b() {
        Runtime runtime = Runtime.getRuntime();
        this.b = runtime;
        this.f22407c = runtime.maxMemory() >> 10;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMemoryMonitor", type = 0)
    public static void b() {
        String str = MIVISDKConfig.getInstance().getContext().getCacheDir().getAbsolutePath() + "/debug_log/memory/oom/";
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        Locale locale = Locale.ENGLISH;
        sbG.append("camera_app_oom_" + System.currentTimeMillis() + ".hprof");
        String string = sbG.toString();
        t.j(str);
        Log.d("HeapMemoryManager", N2.g("OOM -> Start to dump hprof, save as: ", string), new Object[0]);
        try {
            Debug.dumpHprofData(string);
        } catch (Exception e) {
            Log.e("HeapMemoryManager", W.d(e, "OOM -> Dump error"), new Object[0]);
        }
        Log.d("HeapMemoryManager", "OOM -> Dump hprof success, end time: " + System.currentTimeMillis(), new Object[0]);
    }

    public static b c() {
        if (f22400j == null) {
            synchronized (b.class) {
                try {
                    if (f22400j == null) {
                        f22400j = new b();
                    }
                } finally {
                }
            }
        }
        return f22400j;
    }

    public static void d() {
        Locale locale = Locale.ENGLISH;
        C2844b c2844b = C2844b.a.f23291a;
        c2844b.getClass();
        AtomicInteger atomicInteger = new AtomicInteger();
        c2844b.f23290a.snapshot().forEach(new c(atomicInteger, 1));
        Log.d("HeapMemoryManager", Q.e("commonCache:{", C0644w3.i("ByteArrayPool: ", atomicInteger.get()), "}"), new Object[0]);
    }

    public static void e() {
        n.a aVar;
        if (MIVISDKConfig.getInstance().isSupportAlgoUp()) {
            String cacheSizeInfo = ParallelTaskDataConverter.instance().getCacheSizeInfo();
            Object parallelTaskSize = MIVISDKConfig.getInstance().isSupportMIVI2InMTK() ? OfflineImageDataZipper.getInstance().getParallelTaskSize() : 0;
            n nVar = n.e.f7730a;
            if (nVar.f7722a.isAlive() && (aVar = nVar.b) != null) {
                aVar.post(new RunnableC0567h0(nVar, 9));
            }
            Log.d("HeapMemoryManager", Q.e("ParallelTaskMaps:{", String.format("\"ParallelTaskDataConverter\": %s,\"OfflineImageDataZipper\": %s,\"ParallelDataZipper\": %s,\"MockCameraImageReceiver\": %s,\"MIVICaptureManagerImpl\": %s", cacheSizeInfo, parallelTaskSize, "workThread is already print", ImageReceiverFactory.getInstance().getMockCameraInfo(), MIVICaptureManager.getTaskSize()), "}"), new Object[0]);
        }
    }

    public final synchronized void a(String str) {
        try {
            Log.d("HeapMemoryManager", "checkUsedMemory is called by " + str, new Object[0]);
            f();
            d();
            e();
            if (this.f22406a.size() != 0) {
                Log.e("HeapMemoryManager", "mUsedMemory detail：" + this.f22406a.toString(), new Object[0]);
            } else {
                Log.d("HeapMemoryManager", "mUsedMemory is released", new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMemoryMonitor", type = 0)
    public final synchronized void f() {
        this.d = this.b.totalMemory() >> 10;
        long jFreeMemory = this.b.freeMemory() >> 10;
        this.e = jFreeMemory;
        long j10 = this.d - jFreeMemory;
        this.f22408f = j10;
        long j11 = this.f22407c;
        long j12 = j11 - j10;
        this.f22409g = j12;
        this.f22410h = j12 < f22401k;
        Log.d("HeapMemoryManager", "jvm:{maxMemory:" + j11 + ", totalMemory:" + this.d + ", freeMemory:" + this.e + ", usedMemory:" + this.f22408f + ", availableMemory:" + this.f22409g + ", javaUsedRate:" + ((int) ((j10 / j11) * 100.0f)) + "%}", new Object[0]);
    }
}
