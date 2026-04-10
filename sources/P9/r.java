package P9;

import A.C0589l2;
import A.C0644w3;
import A.N;
import A.O;
import A.Q;
import A.RunnableC0567h0;
import A.W;
import A3.C0709m1;
import P5.C0998h;
import P5.M;
import P9.n;
import V0.c;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.b;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogUtil;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ImageReaderHelper;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.imagecodec.ReprocessorFactory;
import com.xiaomi.camera.isp.ISPResult;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.GraphDescriptorBean;
import com.xiaomi.engine.MiCameraAlgo;
import com.xiaomi.engine.ResultData;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.onetrack.util.ab;
import com.xiaomi.protocol.ICustomCaptureResult;
import com.xiaomi.protocol.IImageReaderParameterSets;
import d6.I;
import d6.K;
import ia.C2767a;
import j6.C2797b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BinaryOperator;
import l4.f;
import q0.C3170a;
import r9.C3231b;
import r9.C3232c;
import v9.b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public l b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HandlerThread f7875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f7876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b.a f7877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l4.j f7878i;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Ja.a f7888s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HashMap f7889t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public HashMap f7890u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap f7891v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public WeakReference<j> f7892w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7873a = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<BufferFormat, l> f7874c = new HashMap<>();
    public final ArrayList d = new ArrayList();
    public final SparseArray<Y5.e> e = new SparseArray<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f7879j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap<Long, o> f7880k = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap<Long, ReprocessData> f7881l = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f7882m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f7883n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g f7884o = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7885p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7886q = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f7893x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7894y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7895z = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final a f7867A = new a();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final b f7868B = new b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final c f7869C = new c();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final d f7870D = new d();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final e f7871E = new e();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final f f7872F = new f();

    public class a implements TaskSession.SessionStatusCallback {
        public a() {
        }

        @Override // com.xiaomi.engine.TaskSession.SessionStatusCallback
        public final void onSessionCallback(int i10, String str, Object obj) {
            String string;
            j jVar;
            b.C0201b c0201b;
            int i11 = 2;
            if (i10 != 1) {
                if (i10 == 2) {
                    Log.w("PostProcessor", "onSessionCallback: session died", new Object[0]);
                    if (r.this.f7877h != null) {
                        Log.d("PostProcessor", "notifySessionDied", new Object[0]);
                        b.C0201b c0201b2 = com.android.camera.b.this.f12757a;
                        if (c0201b2 != null) {
                            Iterator<r> itE = c0201b2.e();
                            while (itE.hasNext()) {
                                r next = itE.next();
                                next.getClass();
                                Log.e("PostProcessor", "!!! onTaskSessionDied E: Invalid ImageProcessor may cause fatal issue", new Object[0]);
                                ArrayList arrayList = new ArrayList();
                                synchronized (next.f7879j) {
                                    try {
                                        l lVar = next.b;
                                        for (l lVar2 : next.f7874c.values()) {
                                            if (lVar2 != null && lVar2 != lVar) {
                                                arrayList.addAll(lVar2.p());
                                            }
                                        }
                                        if (lVar != null) {
                                            arrayList.addAll(lVar.p());
                                        }
                                        next.f7874c.clear();
                                    } finally {
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    next.f7876g.post(new Dd.c(i11, next, arrayList));
                                } else {
                                    next.l();
                                }
                                C2767a.b();
                                Log.w("PostProcessor", "onTaskSessionDied: X", new Object[0]);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i10 != 3) {
                    if (i10 == 10) {
                        Log.d("PostProcessor", "onSessionCallback: anchor timestamp", new Object[0]);
                        WeakReference<j> weakReference = r.this.f7892w;
                        if (weakReference == null || obj == null || (jVar = weakReference.get()) == null) {
                            return;
                        }
                        jVar.a(i10, obj);
                        return;
                    }
                    if (i10 != 20) {
                        Log.e("PostProcessor", C0644w3.i("Unknown result type ", i10), new Object[0]);
                        return;
                    }
                    if (obj instanceof ResultData) {
                        long timeStamp = ((ResultData) obj).getTimeStamp();
                        Log.w("PostProcessor", "onSessionCallback: task %d post process error", Long.valueOf(timeStamp));
                        b.a aVar = r.this.f7877h;
                        if (aVar == null || (c0201b = com.android.camera.b.this.f12757a) == null) {
                            return;
                        }
                        Iterator<r> itE2 = c0201b.e();
                        while (itE2.hasNext()) {
                            r next2 = itE2.next();
                            synchronized (next2.f7879j) {
                                try {
                                    l lVar3 = next2.b;
                                    if (lVar3 != null && lVar3.q(timeStamp)) {
                                        return;
                                    }
                                    for (l lVar4 : next2.f7874c.values()) {
                                        if (lVar4 != null && lVar4 != lVar3 && lVar4.q(timeStamp)) {
                                            return;
                                        }
                                    }
                                } finally {
                                }
                            }
                            Log.w("PostProcessor", "No processor found for task %d", Long.valueOf(timeStamp));
                        }
                        return;
                    }
                    return;
                }
            }
            e eVar = r.this.f7871E;
            if (eVar != null) {
                r rVar = r.this;
                if (i10 != 1) {
                    if (i10 != 3) {
                        Log.w("PostProcessor", C0644w3.i("unexpected meta type: ", i10), new Object[0]);
                        return;
                    }
                    ResultData resultData = (ResultData) obj;
                    long timeStamp2 = resultData.getTimeStamp();
                    o oVarU = rVar.u(timeStamp2);
                    if (oVarU == null) {
                        Log.e("PostProcessor", V1.A.c(timeStamp2, "processAlgorithmMeta: no parallelTaskData with timestamp "), new Object[0]);
                        return;
                    }
                    p pVar = oVarU.f7788r;
                    if (pVar == null) {
                        Log.e("PostProcessor", V1.A.c(timeStamp2, "processAlgorithmMeta: null ParallelTaskDataParameter with timestamp "), new Object[0]);
                        return;
                    }
                    v9.f fVar = pVar.f7815M;
                    Map<String, String> metaResult = resultData.getMetaResult();
                    if (metaResult == null || metaResult.size() == 0) {
                        string = null;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        int i12 = 0;
                        for (Map.Entry<String, String> entry : metaResult.entrySet()) {
                            i12++;
                            sb2.append(entry.getKey());
                            sb2.append(":");
                            sb2.append(entry.getValue());
                            if (metaResult.size() != i12) {
                                sb2.append(ab.b);
                            }
                        }
                        string = sb2.toString();
                    }
                    if (string != null) {
                        Log.d("PostProcessor", "processAlgorithmMeta: ".concat(string), new Object[0]);
                        fVar.f29197D = string;
                        if (string.contains("MiSnapshotFusion:1")) {
                            pVar.f7830a0 = (byte) 1;
                            fVar.f29203J = (byte) 1;
                            return;
                        }
                        return;
                    }
                    return;
                }
                ResultData resultData2 = (ResultData) obj;
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.U()) {
                    return;
                }
                int[] cropRegion = resultData2.getCropRegion();
                long timeStamp3 = resultData2.getTimeStamp();
                o oVarU2 = rVar.u(timeStamp3);
                if (oVarU2 == null) {
                    throw new RuntimeException(V1.A.c(timeStamp3, "no parallelTaskData with timestamp "));
                }
                if (cropRegion == null || cropRegion.length != 4 || timeStamp3 <= 0) {
                    Log.e("PostProcessor", "error get crop region", new Object[0]);
                } else {
                    Locale locale = Locale.ENGLISH;
                    Log.d("PostProcessor", C0644w3.k(C0589l2.b(cropRegion[0], cropRegion[1], "crop region is [", ab.b, ab.b), cropRegion[2], ab.b, cropRegion[3], "]"), new Object[0]);
                }
                if (rVar.f7889t == null) {
                    rVar.f7889t = new HashMap(4);
                }
                rVar.f7889t.put(Long.valueOf(timeStamp3), new Rect(cropRegion[0], cropRegion[1], cropRegion[2], cropRegion[3]));
                if (rVar.f7890u == null) {
                    rVar.f7890u = new HashMap(4);
                }
                if (!rVar.f7890u.containsKey(Long.valueOf(timeStamp3))) {
                    Log.d("PostProcessor", "reprocessData not ready, should wait", new Object[0]);
                    return;
                }
                ReprocessData reprocessData = (ReprocessData) rVar.f7890u.get(Long.valueOf(timeStamp3));
                Log.d("PostProcessor", "both reprocessData and cropRegion are ready", new Object[0]);
                Rect rect = (Rect) rVar.f7889t.get(Long.valueOf(timeStamp3));
                r.i(rect, oVarU2.f7748R, oVarU2.f7749S, oVarU2.f7750T, oVarU2.f7751U);
                int i13 = rect.left;
                int i14 = rect.top;
                reprocessData.setCropRegion(new int[]{i13, i14, rect.right - i13, rect.bottom - i14});
                try {
                    try {
                        rVar.z(timeStamp3, reprocessData);
                        rVar.f7890u.remove(Long.valueOf(timeStamp3));
                    } catch (Throwable th2) {
                        rVar.f7890u.remove(Long.valueOf(timeStamp3));
                        rVar.f7889t.remove(Long.valueOf(timeStamp3));
                        throw th2;
                    }
                } catch (Exception e) {
                    rVar.f7872F.onError(e.getMessage(), "could not reprocess timestamp " + timeStamp3);
                    rVar.f7890u.remove(Long.valueOf(timeStamp3));
                }
                rVar.f7889t.remove(Long.valueOf(timeStamp3));
            }
        }
    }

    public class b {
        public b() {
        }

        public final void a(long j10, @NonNull ArrayList arrayList) {
            Log.d("PostProcessor", V1.A.c(j10, "[z] onParallelDataAbandoned: timestamp = "), new Object[0]);
            o oVarY = r.this.y(j10);
            if (oVarY != null) {
                Log.d("PostProcessor", Q.e("onParallelDataAbandoned: should remove record ", oVarY.f7786q, "?"), new Object[0]);
            }
            c(j10, arrayList);
        }

        @JacocoForceIgnore
        public final void b(long j10, int i10, @NonNull ArrayList arrayList, @Nullable l lVar) {
            o oVarU = r.this.u(j10);
            if (oVarU != null) {
                if (oVarU.f7803z) {
                    oVarU.f7803z = false;
                    r.this.f7871E.b(0, j10);
                }
                if (i10 <= 0) {
                    r.this.y(j10);
                    C3170a.b(oVarU.f7786q);
                } else if (lVar != null) {
                    lVar.r(j10);
                }
            } else {
                Log.w("PostProcessor", V1.A.c(j10, "[z] processFailedTask: no task with timestamp = "), new Object[0]);
            }
            c(j10, arrayList);
        }

        public final void c(long j10, @NonNull ArrayList arrayList) {
            Log.d("PostProcessor", V1.A.c(j10, "releaseCaptureData: E. timestamp = "), new Object[0]);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b.a aVar = (b.a) it.next();
                if (aVar != null) {
                    r rVar = r.this;
                    r.h(rVar, aVar, rVar.f7869C);
                }
            }
            Log.w("PostProcessor", "releaseCaptureData: X", new Object[0]);
        }
    }

    public class c {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0178  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x01c1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(@NonNull v9.b bVar) {
            ArrayList arrayList;
            boolean z4;
            long j10 = bVar.d;
            ArrayList arrayList2 = bVar.f29152f;
            int i10 = bVar.f29150a;
            r rVar = r.this;
            if (2 == i10 || (3 == i10 && rVar.f7887r)) {
                b.a aVar = bVar.f29155i;
                if (aVar == null) {
                    throw new RuntimeException("No multi-frame process result!");
                }
                o oVarU = rVar.u(j10);
                long timeStamp = aVar.f29173c.getTimeStamp();
                StringBuilder sbC = C0589l2.c(j10, "[1] onCaptureDataAvailable: timestamp: ", " | ");
                sbC.append(timeStamp);
                Log.d("PostProcessor", sbC.toString(), new Object[0]);
                if (timeStamp != j10) {
                    oVarU.e = timeStamp;
                    rVar.y(j10);
                    r.f(rVar, timeStamp, oVarU);
                }
                if (3 == i10 && rVar.f7887r && bVar.f29159m && (arrayList = bVar.f29153g) != null) {
                    arrayList2.addAll(arrayList);
                    bVar.f29153g.clear();
                } else {
                    arrayList2.add(aVar);
                }
            }
            if (4 == i10) {
                if (C3594c.b) {
                    Log.d("PostProcessor", "[1] onCaptureDataAvailable: start process multi-shot image...", new Object[0]);
                }
                b.a aVar2 = (b.a) arrayList2.get(0);
                ICustomCaptureResult iCustomCaptureResult = aVar2.f29173c;
                Image image = aVar2.d;
                o oVarU2 = rVar.u(j10);
                if (oVarU2 == null) {
                    Log.e("PostProcessor", V1.A.c(j10, "[1] onCaptureDataAvailable: no captureResult "), new Object[0]);
                    image.close();
                    b(image);
                    return;
                }
                oVarU2.f7766g = iCustomCaptureResult;
                if (!oVarU2.f7788r.f7821S) {
                    e eVar = rVar.f7871E;
                    eVar.b(0, j10);
                    L3.l.g().c("algo_process_" + j10);
                    L3.l.g().m("algo_reprocess_" + j10);
                    eVar.c(image, 0, false);
                    image.close();
                    b(image);
                    return;
                }
                v9.h hVar = new v9.h(arrayList2, true, j10, bVar.f29165s, oVarU2.L);
                hVar.f29242f = bVar.f29170x;
                l lVar = bVar.f29164r;
                if (!C2797b.f22959B) {
                    lVar.b.getAndIncrement();
                }
                L3.l.g().c("algo_device_multi_capture_" + j10);
                L3.l.g().m("algo_process_" + j10);
                lVar.e(hVar);
                return;
            }
            o oVarU3 = rVar.u(j10);
            if (oVarU3 == null || !oVarU3.f7762d0) {
                c(bVar, "onCaptureDataAvailable");
                return;
            }
            b.a aVar3 = (b.a) arrayList2.get(0);
            ICustomCaptureResult iCustomCaptureResult2 = aVar3.f29173c;
            TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult2, 0);
            List<String> list = M.f6804a;
            if (totalCaptureResult != null) {
                Integer num = (Integer) K.j(totalCaptureResult, I.f20726J1, 47806);
                Log.d("CaptureResultUtil", W.e("isMiviAlgoBypassRequired : ", num), new Object[0]);
                if (num != null && num.intValue() == 1) {
                    z4 = true;
                }
                Log.d("PostProcessor", O.b("[1] onCaptureDataAvailable: isAlgoBypassRequired ", z4), new Object[0]);
                if (z4) {
                    c(bVar, "onCaptureDataAvailable");
                    return;
                }
                Image image2 = aVar3.d;
                oVarU3.f7766g = iCustomCaptureResult2;
                bVar.f29164r.d(new v9.c(r9.e.k(ImagePool.getInstance(), image2, 2, true), 0, r9.e.j(), c.a.f8872a.a()));
                image2.close();
                Log.d("PostProcessor", "[1] onCaptureDataAvailable: is from Raw2Yuv: " + bVar.f29171y, new Object[0]);
                if (bVar.f29171y) {
                    ImagePool.getInstance().releaseImage(image2);
                    return;
                } else {
                    b(image2);
                    return;
                }
            }
            LogC.v("CaptureResultUtil", "isMiviAlgoBypassRequired, capture result is null", new Object[0]);
            z4 = false;
            Log.d("PostProcessor", O.b("[1] onCaptureDataAvailable: isAlgoBypassRequired ", z4), new Object[0]);
            if (z4) {
            }
        }

        public final void b(Image image) {
            if (image != null) {
                Log.d("PostProcessor", "onOriginalImageClosed: " + image, new Object[0]);
                ImagePool.getHalPoolInstance().releaseImage(image);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x0153  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(@NonNull v9.b bVar, @NonNull String str) {
            long j10;
            int i10;
            r rVar;
            String str2;
            String str3;
            Iterator it;
            v9.h hVarA = bVar.a();
            String str4 = "PostProcessor";
            if (hVarA == null) {
                Locale locale = Locale.ENGLISH;
                Log.w("PostProcessor", Q.e("[1] ", str, ": no more data to process!"), new Object[0]);
                return;
            }
            ArrayList arrayList = hVarA.f29240a;
            if (arrayList == null || arrayList.isEmpty()) {
                Locale locale2 = Locale.ENGLISH;
                Log.e("PostProcessor", Q.e("[1] ", str, ": no result to process!"), new Object[0]);
                return;
            }
            Iterator it2 = arrayList.iterator();
            boolean z4 = false;
            while (true) {
                boolean zHasNext = it2.hasNext();
                j10 = bVar.d;
                i10 = bVar.f29150a;
                rVar = r.this;
                if (!zHasNext) {
                    str2 = str4;
                    break;
                }
                b.a aVar = (b.a) it2.next();
                if (bVar.f29165s) {
                    str3 = str4;
                    Locale locale3 = Locale.ENGLISH;
                    long j11 = aVar.f29183o;
                    StringBuilder sb2 = new StringBuilder("[1] ");
                    sb2.append(str);
                    it = it2;
                    sb2.append(": partial data. ts = ");
                    sb2.append(j11);
                    Log.d(str3, sb2.toString(), new Object[0]);
                    if (bVar.b()) {
                        o oVarU = rVar.u(j10);
                        if (oVarU != null) {
                            Log.d(str3, "partial set result for reprocess", new Object[0]);
                            oVarU.f7766g = r.a(rVar, bVar, i10);
                        } else {
                            Log.e(str3, "[1] " + str + ": no partial task data with timestamp " + j10, new Throwable());
                            z4 = true;
                        }
                    }
                } else if (aVar.f29172a) {
                    str2 = str4;
                    long timeStamp = aVar.f29173c.getTimeStamp();
                    o oVarU2 = rVar.u(timeStamp);
                    if (oVarU2 != null) {
                        Log.d(str2, "[1] %s: set result for reprocess %d", str, Long.valueOf(timeStamp));
                        oVarU2.f7766g = r.a(rVar, bVar, i10);
                    } else {
                        Locale locale4 = Locale.ENGLISH;
                        Log.e(str2, "[1] " + str + ": no task data with timestamp " + timeStamp, new Throwable());
                        z4 = true;
                    }
                } else {
                    str3 = str4;
                    it = it2;
                }
                str4 = str3;
                it2 = it;
            }
            if (z4) {
                Locale locale5 = Locale.ENGLISH;
                Log.w(str2, "[1] " + str + ": no task found for " + j10, new Object[0]);
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    r.h(rVar, (b.a) it3.next(), this);
                }
                return;
            }
            l lVar = bVar.f29164r;
            if (bVar.f29165s && hVarA.b) {
                lVar.b.getAndIncrement();
            }
            if (lVar != rVar.b) {
                Locale locale6 = Locale.ENGLISH;
                Log.w(str2, Q.e("[1] ", str, ": image processor switched"), new Object[0]);
            }
            if (C3232c.d(i10)) {
                Locale locale7 = Locale.ENGLISH;
                Log.d(str2, Q.e("[1] ", str, ": resend to algoengine"), new Object[0]);
                hVarA.d = 1;
            } else {
                if (28 == i10) {
                }
            }
            if (lVar == null) {
                Log.d(str2, "[1] %s: imageProcessor NULL.", str);
                return;
            }
            int iE = lVar.e(hVarA);
            Locale locale8 = Locale.ENGLISH;
            Log.d(str2, "[1] " + str + ": dispatchTask status is " + iE, new Object[0]);
        }
    }

    public class d implements ReprocessData.DataStatusCallback {
        public d() {
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.DataStatusCallback
        public final void onImageClosed(List<Image> list) {
            Iterator<Image> it = list.iterator();
            while (it.hasNext()) {
                r.this.f7869C.b(it.next());
            }
        }
    }

    public class e {
        public e() {
        }

        public final boolean a(AbstractC1038b abstractC1038b) {
            for (v9.b bVar : n.e.f7730a.d.values()) {
                l lVar = bVar.f29164r;
                if (lVar == null) {
                    Log.w("ParallelDataZipper", "WARNING: isAnyFrontProcessingByProcessor: ImageProcessor is null! captureData = " + bVar, new Object[0]);
                } else if (!bVar.e && lVar.equals(abstractC1038b)) {
                    return true;
                }
            }
            return false;
        }

        public final void b(int i10, long j10) {
            o oVarU;
            r rVar = r.this;
            if (rVar.f7877h == null || (oVarU = rVar.u(j10)) == null || 2 == oVarU.f7747Q) {
                return;
            }
            LogK.i("PostProcessor", "onImageProcessStart: get parallelTaskData: " + j10);
            if (oVarU.f7732A == 4) {
                L3.l.g().c("algo_device_multi_capture_" + j10);
            } else {
                L3.l.g().c("algo_device_capture");
            }
            L3.l.g().m("algo_process_" + j10);
            b.a aVar = rVar.f7877h;
            aVar.getClass();
            u uVar = oVarU.f7800x;
            if (uVar != null) {
                uVar.a(oVarU, i10);
                return;
            }
            com.android.camera.b bVar = com.android.camera.b.this;
            WeakReference<u> weakReference = bVar.b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            bVar.b.get().a(oVarU, i10);
        }

        public final void c(Image image, int i10, boolean z4) {
            Image imageK;
            long timestamp = image.getTimestamp();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(timestamp);
            String strG = A.M.g(sb2, File.separator, i10);
            LogK.i("PostProcessor", "[2] onImageProcessed: " + image + " | " + strG);
            r rVar = r.this;
            if (i10 == 2) {
                byte[] bArrH = r9.e.h(image);
                if (bArrH != null) {
                    rVar.f7872F.onJpegAvailable(bArrH, strG);
                    return;
                }
                return;
            }
            o oVarU = rVar.u(timestamp);
            if (oVarU == null) {
                Log.w("PostProcessor", V1.A.c(timestamp, "[2] onImageProcessed: no parallelTaskData with timestamp "), new Object[0]);
                if (z4) {
                    ImagePool.getInstance().releaseImage(image);
                }
                image.close();
                return;
            }
            LogK.i("PostProcessor", "jpeg process start, timestamp: " + timestamp);
            ICustomCaptureResult iCustomCaptureResult = oVarU.f7766g;
            if (iCustomCaptureResult == null) {
                Log.w("PostProcessor", "[2] onImageProcessed: null capture result", new Object[0]);
                return;
            }
            Log.d("PostProcessor", "[2] onImageProcessed: captureResult = " + iCustomCaptureResult.getResults(), new Object[0]);
            p pVar = oVarU.f7788r;
            boolean z7 = 1212500294 == pVar.f7813J;
            int i11 = oVarU.f7732A;
            f fVar = rVar.f7872F;
            if (z7 && C3594c.f29863i && !C3232c.c(i11) && !C3232c.b(i11) && !pVar.f7829a) {
                boolean z10 = pVar.f7828Z;
                LogK.i("PostProcessor", "isSupportIspHeif = " + z10);
                if (z10) {
                    try {
                        rVar.z(timestamp, r.this.t(oVarU, image, strG, ReprocessData.REPROCESS_FUNCTION_NONE, z4));
                        return;
                    } catch (Exception e) {
                        fVar.onError(e.getMessage(), strG);
                        return;
                    }
                }
                LogK.i("PostProcessor", "heif imagewriter");
                if (z4) {
                    imageK = image;
                } else {
                    imageK = r9.e.k(ImagePool.getInstance(), image, 1, true);
                    rVar.f7869C.b(image);
                }
                TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult, -1);
                f.a aVar = new f.a();
                aVar.e = imageK;
                aVar.f23559r = totalCaptureResult;
                aVar.b = oVarU;
                aVar.f23521p = rVar.f7888s;
                l4.f fVar2 = new l4.f(aVar);
                fVar2.f23557u = aVar.f23559r;
                fVar2.f23558w = null;
                Size size = fVar2.d.f7788r.f7812I;
                if (size.getWidth() == size.getHeight()) {
                    fVar2.f23497i = size.getWidth();
                    fVar2.f23498j = size.getHeight();
                } else {
                    fVar2.f23497i = fVar2.f23495g.getWidth();
                    fVar2.f23498j = fVar2.f23495g.getHeight();
                }
                fVar2.f23496h = ((fVar2.f23497i * fVar2.f23498j) * 3) / 2;
                LogC.v("HeifSaveRequest", "HeifSaveRequest: size = " + fVar2.f23497i + "x" + fVar2.f23498j, new Object[0]);
                l4.j jVar = rVar.f7878i;
                if (jVar.f23575m == null) {
                    HandlerThread handlerThread = new HandlerThread("HeifSaverThread");
                    jVar.f23575m = handlerThread;
                    handlerThread.start();
                    jVar.f23576n = new Handler(jVar.f23575m.getLooper());
                    Log.v("ImageSaver", "HeifSaverThread: id = " + jVar.f23575m.getThreadId());
                }
                fVar2.f23501m = jVar.f23576n;
                jVar.d(fVar2, true);
                if (C3232c.d(i11)) {
                    rVar.f7891v.remove(Long.valueOf(timestamp));
                    return;
                }
                return;
            }
            int i12 = C3232c.f27877a;
            if (i11 == 27) {
                if (image.getFormat() == 32) {
                    Log.d("PostProcessor", "onImageProcessed:do raw2yuv", new Object[0]);
                    iCustomCaptureResult.setTimeStamp(timestamp);
                    ReprocessData reprocessData = new ReprocessData(image, strG, 0, iCustomCaptureResult, pVar.f7810G, pVar.f7844j.getWidth(), pVar.f7844j.getHeight(), 35, rVar.f7872F);
                    reprocessData.setImageFromPool(z4);
                    reprocessData.setRawInputSize(image.getWidth(), image.getHeight());
                    reprocessData.setDataStatusCallback(rVar.f7870D);
                    ReprocessorFactory.getReprocessor(ReprocessorFactory.ReprocessorType.OFFLINE_CAMERA).submit(reprocessData);
                    return;
                }
                if (image.getFormat() == 35) {
                    if (oVarU.f7788r.f7829a && i10 == 0) {
                        Log.d("PostProcessor", "onImageProcessed:do cv watermark", new Object[0]);
                        e(iCustomCaptureResult, image, z4, oVarU, timestamp);
                        return;
                    } else {
                        Log.d("PostProcessor", "onImageProcessed:do yuv2jpeg", new Object[0]);
                        rVar.z(timestamp, r.this.t(oVarU, image, strG, ReprocessData.REPROCESS_FUNCTION_NONE, z4));
                        return;
                    }
                }
                return;
            }
            if (C3232c.c(i11)) {
                iCustomCaptureResult.setTimeStamp(timestamp);
                ReprocessData reprocessDataT = r.this.t(oVarU, image, strG, ReprocessData.REPROCESS_FUNCTION_RAW_SUPERNIGHT, z4);
                if (rVar.f7890u == null) {
                    rVar.f7890u = new HashMap(4);
                }
                rVar.f7890u.put(Long.valueOf(timestamp), reprocessDataT);
                if (rVar.f7889t == null) {
                    rVar.f7889t = new HashMap(4);
                }
                if (!rVar.f7889t.containsKey(Long.valueOf(timestamp))) {
                    Log.d("PostProcessor", "[2] onImageProcessed: crop region not ready, should wait", new Object[0]);
                    return;
                }
                Log.d("PostProcessor", "[2] onImageProcessed: both reprocessData and cropRegion are ready", new Object[0]);
                Rect rect = (Rect) rVar.f7889t.get(Long.valueOf(timestamp));
                r.i(rect, oVarU.f7748R, oVarU.f7749S, oVarU.f7750T, oVarU.f7751U);
                int i13 = rect.left;
                int i14 = rect.top;
                reprocessDataT.setCropRegion(new int[]{i13, i14, rect.right - i13, rect.bottom - i14});
                try {
                    try {
                        rVar.z(timestamp, reprocessDataT);
                        rVar.f7889t.remove(Long.valueOf(timestamp));
                    } catch (Exception e2) {
                        fVar.onError(e2.getMessage(), strG);
                        rVar.f7889t.remove(Long.valueOf(timestamp));
                    }
                    rVar.f7890u.remove(Long.valueOf(timestamp));
                    return;
                } finally {
                }
            }
            if (i11 == 13 || C3232c.d(i11)) {
                Log.d("PostProcessor", "[2] onImageProcessed: raw algo 2nd, try to encode jpeg", new Object[0]);
                if (oVarU.f7788r.f7829a && i10 == 0) {
                    e(iCustomCaptureResult, image, z4, oVarU, timestamp);
                    return;
                } else {
                    if (z4) {
                        rVar.r(timestamp, image);
                        return;
                    }
                    Image imageK2 = r9.e.k(ImagePool.getInstance(), image, 1, true);
                    rVar.f7869C.b(image);
                    rVar.r(timestamp, imageK2);
                    return;
                }
            }
            if (!C3232c.b(i11)) {
                if (oVarU.f7788r.f7829a && i10 == 0) {
                    e(iCustomCaptureResult, image, z4, oVarU, timestamp);
                    return;
                }
                try {
                    rVar.z(timestamp, r.this.t(oVarU, image, strG, ReprocessData.REPROCESS_FUNCTION_NONE, z4));
                    return;
                } catch (Exception e4) {
                    fVar.onError(e4.getMessage(), strG);
                    return;
                }
            }
            iCustomCaptureResult.setTimeStamp(timestamp);
            ReprocessData reprocessDataT2 = r.this.t(oVarU, image, strG, ReprocessData.REPROCESS_FUNCTION_RAW_SUPERNIGHT, z4);
            if (rVar.f7890u == null) {
                rVar.f7890u = new HashMap(4);
            }
            rVar.f7890u.put(Long.valueOf(timestamp), reprocessDataT2);
            if (rVar.f7889t == null) {
                rVar.f7889t = new HashMap(4);
            }
            if (!rVar.f7889t.containsKey(Long.valueOf(timestamp))) {
                Log.d("PostProcessor", "[2] onImageProcessed: crop region not ready, should wait", new Object[0]);
                return;
            }
            Log.d("PostProcessor", "[2] onImageProcessed: both reprocessData and cropRegion are ready", new Object[0]);
            Rect rect2 = (Rect) rVar.f7889t.get(Long.valueOf(timestamp));
            r.i(rect2, oVarU.f7748R, oVarU.f7749S, oVarU.f7750T, oVarU.f7751U);
            int i15 = rect2.left;
            int i16 = rect2.top;
            reprocessDataT2.setCropRegion(new int[]{i15, i16, rect2.right - i15, rect2.bottom - i16});
            try {
                try {
                    rVar.z(timestamp, reprocessDataT2);
                    rVar.f7889t.remove(Long.valueOf(timestamp));
                } catch (Exception e7) {
                    fVar.onError(e7.getMessage(), strG);
                    rVar.f7889t.remove(Long.valueOf(timestamp));
                }
                rVar.f7890u.remove(Long.valueOf(timestamp));
            } finally {
            }
        }

        public final void d(Image image) {
            Log.d("PostProcessor", "ImageProcessor onOriginalImageClosed: " + image, new Object[0]);
            r.this.f7869C.b(image);
        }

        public final void e(ICustomCaptureResult iCustomCaptureResult, Image image, boolean z4, o oVar, long j10) {
            b.a aVar;
            TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrG = r9.e.g(image, r9.e.j());
            if (z4) {
                ImagePool.getInstance().releaseImage(image);
            }
            image.close();
            Log.d("PostProcessor", W.a(jCurrentTimeMillis, "ms", new StringBuilder("onImageProcessed: processCvWatermark getYuvData cost=")), new Object[0]);
            oVar.a(0, bArrG);
            if (!oVar.g("JPEG") && !C2797b.f22959B) {
                Log.d("PostProcessor", "[2] onImageProcessed: yuv data isn't ready, save action has been ignored.", new Object[0]);
                return;
            }
            oVar.f7744N = C2797b.f22959B;
            Log.d("PostProcessor", "[2] onImageProcessed: save yuv nv21 start. dataLen=" + bArrG.length, new Object[0]);
            r rVar = r.this;
            rVar.f7878i.p(oVar, totalCaptureResult, null, null, null);
            r.b(rVar, oVar.f7742K);
            if (r.d(rVar, oVar) && (aVar = rVar.f7877h) != null) {
                aVar.a(oVar);
            }
            Log.d("PostProcessor", V1.A.c(j10, "[2] onImageProcessed: parallelTaskHashMap remove "), new Object[0]);
            rVar.f7894y++;
            if (r.e(rVar, rVar.y(j10), rVar.f7894y)) {
                r.c(rVar);
                rVar.f7894y = 0;
            }
            if (rVar.v()) {
                P9.c.b().i(rVar.f7895z);
            }
            rVar.A();
        }
    }

    public class f implements ReprocessData.OnDataAvailableListener {
        public f() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
        public final void a(long j10, o oVar) {
            LogK.i("PostProcessor", "startRaw2YuvBottomHalf: E. timestamp = " + j10);
            oVar.f7747Q = 2;
            v9.b bVar = new v9.b(0, 1, 1, j10, oVar.f7758a0, false, (l) oVar.f7746P);
            bVar.f29170x = oVar.f7775k0;
            bVar.f29163q = r.this.f7868B;
            bVar.f29158l = true;
            bVar.f29171y = true;
            n nVar = n.e.f7730a;
            nVar.g(bVar);
            nVar.e(oVar.f7766g, true);
            Log.d("PostProcessor", "startRaw2YuvBottomHalf: X", new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
        public final void onEarlyMetaAvailable(ISPResult iSPResult) {
            r rVar = r.this;
            if (rVar.f7892w != null && iSPResult != null) {
                long anchorTimestamp = iSPResult.getAnchorTimestamp();
                ResultData resultData = new ResultData();
                resultData.setTimeStamp(anchorTimestamp);
                j jVar = rVar.f7892w.get();
                if (jVar != null) {
                    jVar.a(10, resultData);
                }
            }
            Log.d("PostProcessor", "onResultDataCallback received", new Object[0]);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoForceIgnore
        public final void onError(String str, String str2) {
            String[] strArrSplit = str2.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            int i10 = Integer.parseInt(strArrSplit[1]);
            StringBuilder sb2 = new StringBuilder("[3] onError: ");
            sb2.append(j10);
            sb2.append(" | ");
            sb2.append(i10);
            Log.e("PostProcessor", W.h(sb2, " | ", str), new Object[0]);
            r rVar = r.this;
            o oVarU = rVar.u(j10);
            if (oVarU != null) {
                r.b(rVar, oVarU.f7742K);
                oVarU.k();
                rVar.y(j10);
                Log.e("PostProcessor", "[3] onError: remove task " + j10 + " | " + i10, new Object[0]);
            }
            rVar.A();
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        public final void onJpegAvailable(byte[] bArr, String str) {
            b.a aVar;
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            r rVar = r.this;
            synchronized (rVar.f7883n) {
                rVar.f7881l.remove(Long.valueOf(j10));
            }
            int i10 = Integer.parseInt(strArrSplit[1]);
            Log.d("PostProcessor", "[3] onJpegAvailable: " + j10 + " | " + i10, new Object[0]);
            if (i10 == 0) {
                L3.l.g().c("algo_reprocess_" + j10);
                L3.l.g().m("algo_image_save_" + j10);
            }
            o oVarU = r.this.u(j10);
            if (oVarU != null) {
                Log.d("PostProcessor", "shotType= " + oVarU.f7760c, new Object[0]);
                oVarU.a(i10, bArr);
                if (oVarU.g("JPEG") || C2797b.f22959B) {
                    synchronized (r.this.f7882m) {
                        try {
                            if (r.this.f7880k.containsKey(Long.valueOf(j10))) {
                                r.this.y(j10);
                                oVarU.f7744N = C2797b.f22959B;
                                TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(oVarU.f7766g, -1);
                                LogK.d("PostProcessor", "[3] onJpegAvailable: save image start. dataLen=" + bArr.length);
                                r.this.f7878i.p(oVarU, totalCaptureResult, null, null, null);
                                r.b(r.this, oVarU.f7742K);
                                if (r.d(r.this, oVarU) && (aVar = r.this.f7877h) != null) {
                                    aVar.a(oVarU);
                                }
                                Log.d("PostProcessor", V1.A.c(j10, "[3] onJpegAvailable: parallelTaskHashMap remove "), new Object[0]);
                                r rVar2 = r.this;
                                int i11 = rVar2.f7894y + 1;
                                rVar2.f7894y = i11;
                                if (r.e(rVar2, oVarU, i11)) {
                                    r.c(r.this);
                                    r.this.f7894y = 0;
                                }
                            } else {
                                Log.d("PostProcessor", "[3] onJpegAvailable: check again, save request is already launched.", new Object[0]);
                            }
                        } finally {
                        }
                    }
                } else {
                    Log.d("PostProcessor", "[3] onJpegAvailable: jpeg data isn't ready, save action has been ignored.", new Object[0]);
                }
            } else {
                Log.w("PostProcessor", V1.A.c(j10, "[3] onJpegAvailable: null task data. timestamp="), new Object[0]);
            }
            r rVar3 = r.this;
            if (rVar3.v()) {
                P9.c.b().i(rVar3.f7895z);
            }
            r.this.A();
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        public final void onJpegImageAvailable(Image image, String str, boolean z4) {
            b.a aVar;
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            r rVar = r.this;
            synchronized (rVar.f7883n) {
                rVar.f7881l.remove(Long.valueOf(j10));
            }
            int i10 = Integer.parseInt(strArrSplit[1]);
            LogK.i("PostProcessor", "[3] onJpegImageAvailable: " + j10 + " | " + i10);
            if (i10 == 0) {
                L3.l.g().c("algo_reprocess_" + j10);
                L3.l.g().m("algo_image_save_" + j10);
            }
            o oVarU = rVar.u(j10);
            if (oVarU != null) {
                byte[] bArrH = r9.e.h(image);
                oVarU.a(i10, bArrH);
                if (oVarU.g("JPEG") || C2797b.f22959B) {
                    oVarU.f7744N = C2797b.f22959B;
                    TotalCaptureResult totalCaptureResult = ICustomCaptureResult.toTotalCaptureResult(oVarU.f7766g, -1);
                    StringBuilder sbJ = N.j("PostProcessor", "[3] onJpegImageAvailable: save image start. dataLen=" + bArrH.length, new Object[0], "start save image, timestamp: ");
                    sbJ.append(j10);
                    LogK.i("PostProcessor", sbJ.toString());
                    if (oVarU.f7760c == 14) {
                        rVar.f7878i.p(oVarU, totalCaptureResult, null, "JPEG", null);
                    } else {
                        rVar.f7878i.p(oVarU, totalCaptureResult, null, null, null);
                    }
                    r.b(rVar, oVarU.f7742K);
                    if (r.d(rVar, oVarU) && (aVar = rVar.f7877h) != null) {
                        aVar.a(oVarU);
                    }
                    Log.d("PostProcessor", V1.A.c(j10, "[3] onJpegImageAvailable: parallelTaskHashMap remove "), new Object[0]);
                    rVar.f7894y++;
                    if (r.e(rVar, rVar.y(j10), rVar.f7894y)) {
                        r.c(rVar);
                        rVar.f7894y = 0;
                    }
                } else {
                    Log.d("PostProcessor", "[3] onJpegImageAvailable: jpeg data isn't ready, save action has been ignored.", new Object[0]);
                }
            } else {
                Log.w("PostProcessor", V1.A.c(j10, "[3] onJpegImageAvailable: null task data. timestamp="), new Object[0]);
            }
            if (rVar.v()) {
                P9.c.b().i(rVar.f7895z);
            }
            rVar.A();
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
        public final void onTuningImageAvailable(Image image, String str, boolean z4) {
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            LogK.i("PostProcessor", "[z] onTuningAvailable: " + j10 + " | " + Integer.parseInt(strArrSplit[1]) + " | " + image.getTimestamp());
            o oVarU = r.this.u(j10);
            if (oVarU == null) {
                throw new RuntimeException("[z] onTuningAvailable: could not get parallel data");
            }
            if (j10 != image.getTimestamp()) {
                image.setTimestamp(j10);
            }
            int i10 = oVarU.f7732A;
            if (C3232c.c(i10) || C3232c.b(i10)) {
                r.g(r.this, oVarU, image, str, 2, z4);
                return;
            }
            if (2 != oVarU.f7747Q) {
                a(j10, oVarU);
            }
            n.e.f7730a.d(image, 2, 1, z4);
        }

        @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
        public final void onYuvAvailable(Image image, String str, boolean z4) {
            String[] strArrSplit = str.split(File.separator);
            long j10 = Long.parseLong(strArrSplit[0]);
            int i10 = Integer.parseInt(strArrSplit[1]);
            LogK.i("PostProcessor", "[z] onYuvAvailable: " + j10 + " | " + i10 + " | " + image.getTimestamp());
            if (j10 != image.getTimestamp()) {
                image.setTimestamp(j10);
            }
            o oVarU = r.this.u(j10);
            if (oVarU == null) {
                throw new RuntimeException("[z] onYuvAvailable: could not get parallel data");
            }
            int i11 = oVarU.f7732A;
            if (C3232c.c(i11) || C3232c.b(i11) || i11 == 27) {
                r.g(r.this, oVarU, image, str, 0, z4);
                return;
            }
            if (2 != oVarU.f7747Q) {
                a(j10, oVarU);
            }
            n.e.f7730a.d(image, i10, 1, z4);
        }
    }

    public class g {
        public g() {
        }
    }

    public static class h implements ImageReader.OnImageAvailableListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7903a;
        public int b;

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            if (imageReader == null) {
                LogK.e("PostProcessor", "[0] onImageAvailable: null imageReader!");
                return;
            }
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            StringBuilder sb2 = new StringBuilder("[0] onImageAvailable: timestamp = ");
            sb2.append(imageAcquireNextImage.getTimestamp());
            sb2.append(", target = ");
            int i10 = this.f7903a;
            sb2.append(i10);
            sb2.append(", type = ");
            int i11 = this.b;
            sb2.append(i11);
            sb2.append(", format = ");
            sb2.append(imageReader.getImageFormat());
            LogK.i("PostProcessor", sb2.toString());
            Log.i("PostProcessor", "onImageAvailable, queueImageToPool E", new Object[0]);
            Image imageK = null;
            try {
                imageK = r9.e.k(ImagePool.getHalPoolInstance(), imageAcquireNextImage, 4, true);
                Log.i("PostProcessor", "onImageAvailable, queueImageToPool X: image " + imageK, new Object[0]);
            } catch (Exception e) {
                Log.e("PostProcessor", W.d(e, "onImageAvailable, queueImageToPool X: "), new Object[0]);
            }
            imageAcquireNextImage.close();
            if (imageK != null) {
                if (r9.e.f27880c && r9.e.i()) {
                    r9.e.c(imageK, "hal");
                }
                n.e.f7730a.d(imageK, i10, i11, false);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSuperNightHidlNeedYuv2AlgoEngine", type = 0)
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ReprocessData f7904a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7905c;
    }

    public r(b.a aVar) {
        Looper looper;
        this.f7875f = null;
        L3.i iVarE = L3.l.g().e("CallbackHandleThread");
        if (iVarE == null) {
            HandlerThread handlerThread = new HandlerThread("CallbackHandleThread");
            this.f7875f = handlerThread;
            handlerThread.start();
            looper = this.f7875f.getLooper();
        } else {
            this.f7875f = iVarE.f4726a;
            looper = iVarE.b;
        }
        this.f7876g = new Handler(looper);
        this.f7877h = aVar;
        if (C3594c.f29863i && com.android.camera.data.data.h.w0()) {
            this.f7888s = new Ja.a(this, 2);
        }
    }

    public static ICustomCaptureResult a(r rVar, v9.b bVar, int i10) {
        rVar.getClass();
        final boolean z4 = true;
        if (i10 != 1 && i10 != 20 && i10 != 10 && i10 != 19 && i10 != 17 && i10 != 24 && i10 != 27 && !C3232c.a(i10)) {
            return ((b.a) bVar.f29152f.get(0)).f29173c;
        }
        ArrayList arrayList = bVar.f29152f;
        if (arrayList.size() > 0) {
            ICustomCaptureResult iCustomCaptureResult = ((b.a) arrayList.get(0)).f29173c;
            Integer num = (Integer) K.j(ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult, 0), I.f20718G1, 47806);
            if (num != null && num.intValue() > 0 && num.intValue() <= arrayList.size()) {
                Log.d("PostProcessor", W.e("chooseCaptureResult : Anchor meta id = ", num), new Object[0]);
                return ((b.a) arrayList.get(num.intValue() - 1)).f29173c;
            }
            Integer num2 = (Integer) iCustomCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
            if (num2 == null || num2.intValue() != 0) {
                Log.d("PostProcessor", "need find first meta", new Object[0]);
            } else {
                Log.d("PostProcessor", "need find last meta", new Object[0]);
                z4 = false;
            }
        }
        b.a aVar = (b.a) arrayList.stream().filter(new C0709m1(2)).reduce(new BinaryOperator() { // from class: P9.q
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return z4 ? (b.a) obj : (b.a) obj2;
            }
        }).orElse(null);
        if (aVar != null) {
            return aVar.f29173c;
        }
        Log.d("PostProcessor", "could not find desired meta", new Object[0]);
        return ((b.a) arrayList.get(0)).f29173c;
    }

    public static void b(r rVar, Image image) {
        rVar.getClass();
        if (image != null) {
            image.close();
            ImagePool.getInstance().releaseImage(image);
            ImagePool.getHalPoolInstance().releaseImage(image);
        }
    }

    public static void c(r rVar) {
        rVar.q();
        ImagePool.getInstance().trimPoolBuffer();
        ImagePool.getHalPoolInstance().trimPoolBuffer();
    }

    public static boolean d(r rVar, o oVar) {
        int i10;
        rVar.getClass();
        if (oVar == null) {
            return false;
        }
        int i11 = oVar.f7760c;
        return i11 == -7 || i11 == -5 || i11 == -6 || (i10 = oVar.f7732A) == 10 || i10 == 17 || C3232c.a(i10) || oVar.f7732A == 27;
    }

    public static boolean e(r rVar, o oVar, int i10) {
        rVar.getClass();
        if ((oVar == null || oVar.f7733B <= 1) && i10 % 7 != 0) {
            return rVar.v();
        }
        return true;
    }

    public static void f(r rVar, long j10, o oVar) {
        synchronized (rVar.f7882m) {
            try {
                if (rVar.f7880k.containsKey(Long.valueOf(j10))) {
                    Log.e("PostProcessor", "putParallelTaskData : data for " + j10 + " already existed !!!", new Object[0]);
                }
                rVar.f7880k.put(Long.valueOf(j10), oVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r21v0, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: P9.n */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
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
    public static void g(r rVar, o oVar, Image image, String str, int i10, boolean z4) {
        Image image2;
        String str2;
        b bVar;
        Integer num;
        long j10;
        String str3;
        ?? r52;
        int i11;
        rVar.getClass();
        long j11 = Long.parseLong(str.split(File.separator)[0]);
        if (z4) {
            image2 = image;
        } else {
            Image imageK = r9.e.k(ImagePool.getInstance(), image, 1, true);
            rVar.f7869C.b(image);
            image2 = imageK;
        }
        image2.setTimestamp(j11);
        boolean z7 = C3594c.f29863i;
        b bVar2 = rVar.f7868B;
        if (z7) {
            boolean zB = C3232c.b(oVar.f7732A);
            int i12 = oVar.f7732A;
            int i13 = oVar.f7739H;
            boolean z10 = (i12 == 12 && i13 == F3.f.T().A()) || (oVar.f7732A == 12 && i13 == F3.f.T().m() && C0998h.Y0(F3.f.T().P())) || oVar.f7732A == 15;
            boolean z11 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.G2() && (zB || z10)) {
                rVar.j(oVar, image2, str, i10, true);
                if (C3232c.d(oVar.f7732A)) {
                    v9.b bVar3 = new v9.b(oVar.f7732A, 1, 1, j11, oVar.f7758a0, false, (l) oVar.f7746P);
                    bVar3.f29170x = oVar.f7775k0;
                    bVar3.f29163q = bVar2;
                    n nVar = n.e.f7730a;
                    nVar.g(bVar3);
                    rVar.m(oVar, zB);
                    ICustomCaptureResult iCustomCaptureResult = oVar.f7766g;
                    K.f(iCustomCaptureResult.getParcelRequest(), d6.s.f21270O1, 1);
                    CameraMetadataNative results = iCustomCaptureResult.getResults();
                    CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
                    try {
                        results.set(key, Long.valueOf(j11));
                    } catch (Exception e2) {
                        K.a(e2, key, 47806);
                    }
                    nVar.e(iCustomCaptureResult, true);
                    nVar.d(((i) rVar.f7891v.get(Long.valueOf(j11))).f7904a.getMainImage().get(0), 0, zB ? 3 : 1, true);
                    Log.d("PostProcessor", "resend captureData to algo", new Object[0]);
                    return;
                }
                return;
            }
            str2 = "resend captureData to algo";
            bVar = bVar2;
            num = 1;
            j10 = j11;
            str3 = "PostProcessor";
            r52 = 1;
        } else {
            str2 = "resend captureData to algo";
            bVar = bVar2;
            num = 1;
            j10 = j11;
            str3 = "PostProcessor";
            r52 = 1;
        }
        if (C3594c.f29864j) {
            int iA = F3.f.T().A();
            int i14 = oVar.f7739H;
            if (i14 == iA || i14 == F3.f.T().x() || oVar.f7788r.f7810G) {
                int i15 = oVar.f7732A;
                int i16 = C3232c.f27877a;
                if (i15 == 27) {
                    oVar.f7732A = 28;
                    p pVar = oVar.f7788r;
                    int width = image.getWidth();
                    int height = image.getHeight();
                    pVar.getClass();
                    pVar.f7844j = new Size(width, height);
                    v9.b bVar4 = new v9.b(oVar.f7732A, 1, 1, j10, oVar.f7758a0, false, (l) oVar.f7746P);
                    bVar4.f29170x = oVar.f7775k0;
                    bVar4.f29163q = bVar;
                    n nVar2 = n.e.f7730a;
                    nVar2.g(bVar4);
                    rVar.m(oVar, r52);
                    ICustomCaptureResult iCustomCaptureResult2 = oVar.f7766g;
                    K.f(iCustomCaptureResult2.getParcelRequest(), d6.s.f21270O1, num);
                    CameraMetadataNative results2 = iCustomCaptureResult2.getResults();
                    CaptureResult.Key key2 = CaptureResult.SENSOR_TIMESTAMP;
                    try {
                        results2.set(key2, Long.valueOf(j10));
                    } catch (Exception e4) {
                        K.a(e4, key2, 47806);
                    }
                    nVar2.e(iCustomCaptureResult2, r52);
                    nVar2.d(image, 0, r52, r52);
                    Log.d(str3, str2, new Object[0]);
                    return;
                }
            }
        }
        String str4 = str3;
        rVar.j(oVar, image2, str, i10, false);
        int i17 = oVar.f7732A;
        if (i17 != 13 && i17 != 27) {
            Log.d(str4, "[z] doFilterAndWatermark: waiting image", new Object[0]);
            return;
        }
        if (i10 == 0) {
            i11 = 0;
        } else {
            i11 = 0;
            image2 = ((i) rVar.f7891v.get(Long.valueOf(j10))).f7904a.getMainImage().get(0);
        }
        if (oVar.f7746P != 0) {
            Log.d(str4, "[z] doFilterAndWatermark: try to do filter for raw", new Object[i11]);
            ((l) oVar.f7746P).d(new v9.c(image2, i11, r9.e.j(), c.a.f8872a.a()));
        } else {
            Log.d(str4, "[z] doFilterAndWatermark: could not do filter for image processor null", new Object[i11]);
            rVar.r(j10, image2);
        }
    }

    public static void h(r rVar, b.a aVar, c cVar) {
        rVar.getClass();
        Log.d("PostProcessor", "releaseCaptureDataBean: dataBean = " + aVar, new Object[0]);
        x(aVar.d, aVar.f29178j, cVar);
        x(aVar.e, aVar.f29179k, cVar);
        x(aVar.f29175g, aVar.f29180l, cVar);
        ArrayList arrayList = aVar.f29186r;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                v9.e eVar = (v9.e) it.next();
                x(eVar.f29191a, eVar.d, cVar);
                it.remove();
            }
        }
    }

    public static void i(Rect rect, int i10, int i11, Rect rect2, float f10) {
        int i12 = rect.left;
        int i13 = i10 - rect.right;
        if (i12 > i13) {
            rect.right = i10 - i12;
        } else if (i12 < i13) {
            rect.left = i13;
        }
        int i14 = rect.top;
        int i15 = i11 - rect.bottom;
        if (i14 > i15) {
            rect.bottom = i11 - i14;
        } else if (i14 < i15) {
            rect.top = i15;
        }
        int iWidth = rect.width() * i11;
        int iHeight = rect.height() * i10;
        if (iWidth > iHeight) {
            int i16 = (int) ((iHeight * 0.5f) / i11);
            rect.left = rect.centerX() - i16;
            rect.right = rect.centerX() + i16;
        } else if (iWidth < iHeight) {
            int i17 = (int) ((iWidth * 0.5f) / i10);
            rect.top = rect.centerY() - i17;
            rect.bottom = rect.centerY() + i17;
        }
        float fWidth = rect2.width() / i10;
        float fHeight = rect2.height() / i11;
        int i18 = (int) (rect.left * fWidth);
        rect.left = i18;
        int i19 = (int) (rect.top * fHeight);
        rect.top = i19;
        int i20 = rect2.right - i18;
        rect.right = i20;
        int i21 = rect2.bottom - i19;
        rect.bottom = i21;
        if (i18 % 2 != 0) {
            rect.left = i18 + 1;
        }
        if (i19 % 2 != 0) {
            rect.top = i19 + 1;
        }
        if (i20 % 2 != 0) {
            rect.right = i20 - 1;
        }
        if (i21 % 2 != 0) {
            rect.bottom = i21 - 1;
        }
        rect.intersect(Ch.j.g(rect2, f10));
    }

    public static void x(@Nullable Image image, boolean z4, @NonNull c cVar) {
        if (image != null) {
            image.close();
            cVar.b(image);
            if (z4) {
                ImagePool.getInstance().releaseImage(image);
            }
        }
    }

    public final void A() {
        boolean z4;
        n.a aVar;
        b.C0201b c0201b;
        Log.i("PostProcessor", "tryToCloseSession: E. processor: " + this, new Object[0]);
        synchronized (this.f7882m) {
            try {
                int size = this.f7880k.size();
                if (size > 0) {
                    Log.d("PostProcessor", "tryToCloseSession: X. ignored. taskNum = " + size, new Object[0]);
                    return;
                }
                synchronized (this.f7879j) {
                    try {
                        synchronized (this.f7879j) {
                            z4 = 2 == this.f7893x;
                        }
                        if (!z4) {
                            Log.d("PostProcessor", "tryToCloseSession: X. ignored. state = " + this.f7893x, new Object[0]);
                            return;
                        }
                        this.f7893x = 3;
                        Log.i("PostProcessor", "tryToCloseSession: STATE_STOPPED", new Object[0]);
                        b.a aVar2 = this.f7877h;
                        if (aVar2 != null && (c0201b = com.android.camera.b.this.f12757a) != null) {
                            synchronized (c0201b) {
                                Log.i("LocalParallelService", "onPostProcessorClosed: processor: " + this, new Object[0]);
                                c0201b.f12760a.remove(this);
                            }
                        }
                        s();
                        o();
                        HashMap map = this.f7889t;
                        if (map != null) {
                            map.clear();
                            this.f7889t = null;
                        }
                        HashMap map2 = this.f7890u;
                        if (map2 != null) {
                            map2.clear();
                            this.f7890u = null;
                        }
                        HashMap map3 = this.f7891v;
                        if (map3 != null) {
                            map3.clear();
                            this.f7891v = null;
                        }
                        P9.c.b().i(this.f7895z);
                        Log.i("PostProcessor", "tryToCloseSession: X. closed", new Object[0]);
                        n nVar = n.e.f7730a;
                        nVar.getClass();
                        if (LogUtil.isDebugOsBuild() && nVar.f7722a.isAlive() && (aVar = nVar.b) != null) {
                            aVar.post(new RunnableC0567h0(nVar, 9));
                        }
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final void j(o oVar, Image image, String str, int i10, boolean z4) {
        ReprocessData reprocessDataT;
        if (this.f7891v == null) {
            this.f7891v = new HashMap(2);
        }
        long j10 = Long.parseLong(str.split(File.separator)[0]);
        Log.d("PostProcessor", "process yuv timestamp " + j10 + " for flag " + i10, new Object[0]);
        i iVar = (i) this.f7891v.get(Long.valueOf(j10));
        if (iVar == null) {
            Log.d("PostProcessor", "create super night data", new Object[0]);
            i iVar2 = new i();
            if (i10 == 0) {
                reprocessDataT = t(oVar, image, str, ReprocessData.REPROCESS_FUNCTION_NONE, true);
                iVar2.b = true;
            } else {
                reprocessDataT = t(oVar, null, str, ReprocessData.REPROCESS_FUNCTION_NONE, true);
                reprocessDataT.setTuningImage(image);
                Image image2 = oVar.f7742K;
                if (image2 != null) {
                    ImagePool.getInstance().releaseImage(image2);
                    image2.close();
                }
                oVar.f7742K = image;
                iVar2.f7905c = true;
            }
            iVar2.f7904a = reprocessDataT;
            this.f7891v.put(Long.valueOf(j10), iVar2);
            return;
        }
        Log.d("PostProcessor", "another yuv image received", new Object[0]);
        ReprocessData reprocessData = iVar.f7904a;
        if (i10 == 0) {
            reprocessData.setMainImage(image);
            iVar.b = true;
        } else {
            reprocessData.setTuningImage(image);
            Image image3 = oVar.f7742K;
            if (image3 != null) {
                ImagePool.getInstance().releaseImage(image3);
                image3.close();
            }
            oVar.f7742K = image;
            iVar.f7905c = true;
        }
        if (iVar.b && iVar.f7905c) {
            if (!z4) {
                oVar.f7732A = 13;
                return;
            }
            int i11 = oVar.f7732A;
            if (12 == i11 || C3232c.b(i11)) {
                oVar.f7732A = 14;
            } else if (15 == oVar.f7732A) {
                oVar.f7732A = 16;
            }
        }
    }

    @JacocoForceIgnore
    public final boolean k() {
        synchronized (this.f7879j) {
            try {
                if (3 == this.f7893x) {
                    return false;
                }
                if (this.e.size() <= 0) {
                    return false;
                }
                this.f7893x = 1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public final void l() {
        Log.d("PostProcessor", "E: clearParallelTaskData", new Object[0]);
        synchronized (this.f7882m) {
            try {
                HashMap<Long, o> map = this.f7880k;
                if (map != null && map.size() > 0) {
                    Log.d("PostProcessor", "clear ParallelTaskHashMap", new Object[0]);
                    this.f7880k.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("PostProcessor", "X: clearParallelTaskData", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSuperNightHidlNeedYuv2AlgoEngine", type = 0)
    public final void m(o<l> oVar, boolean z4) {
        int iA = C3231b.a(oVar.f7739H);
        int i10 = z4 ? Z.a.f().K() ? 32773 : 32769 : oVar.f7732A == 14 ? CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT_YUV2ENGINE : 0;
        Log.d("PostProcessor", String.format("second op mode is 0x%x", Integer.valueOf(i10)), new Object[0]);
        BufferFormat bufferFormat = new BufferFormat(oVar.f7788r.f7844j.getWidth(), oVar.f7788r.f7844j.getHeight(), 35, new GraphDescriptorBean(i10, 1, true, iA));
        if (oVar.f7746P.j() == null || !bufferFormat.equals(oVar.f7746P.j().b)) {
            TaskSession taskSessionCreateSessionByOutputConfigurations = MiCameraAlgo.createSessionByOutputConfigurations(bufferFormat, oVar.f7746P.c(bufferFormat), this.f7867A);
            v9.j jVar = new v9.j();
            jVar.f29246a = taskSessionCreateSessionByOutputConfigurations;
            jVar.b = bufferFormat;
            oVar.f7746P.u(jVar);
        }
    }

    public final SparseArray<Y5.e> n(@NonNull SparseArray<Y5.e> sparseArray) {
        int i10;
        SparseArray<Y5.e> sparseArray2;
        ImageReader imageReader;
        Log.d("PostProcessor", "configHALOutputSurface: E", new Object[0]);
        synchronized (this.f7879j) {
            try {
                if (this.e.size() != 0) {
                    Log.d("PostProcessor", "configHALOutputSurface: save obsolete image readers", new Object[0]);
                    ArrayList<Y5.e> arrayListD = Y5.d.d(this.e);
                    if (arrayListD.size() > 0) {
                        for (Y5.e eVar : arrayListD) {
                            if (eVar.f10253c && (imageReader = eVar.e) != null) {
                                this.d.add(imageReader);
                            }
                        }
                    }
                    Log.d("PostProcessor", "configHALOutputSurface: clear obsolete surfaces: " + this.e, new Object[0]);
                    this.e.clear();
                }
                Log.d("PostProcessor", "configHALOutputSurface: paramsNum=" + sparseArray.size(), new Object[0]);
                if (sparseArray.size() == 0) {
                    Log.e("PostProcessor", "getMinHoldImageNum: empty param", new Object[0]);
                    i10 = 0;
                } else {
                    i10 = 0;
                    for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                        IImageReaderParameterSets iImageReaderParameterSets = sparseArray.valueAt(i11).f10254f;
                        if (i10 == 0 || iImageReaderParameterSets.maxImages < i10) {
                            i10 = iImageReaderParameterSets.maxImages;
                        }
                    }
                }
                Log.d("PostProcessor", "configHALOutputSurface: holdNum=" + i10, new Object[0]);
                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                    Y5.e eVarValueAt = sparseArray.valueAt(i12);
                    if (eVarValueAt.f10253c) {
                        IImageReaderParameterSets iImageReaderParameterSets2 = eVarValueAt.f10254f;
                        ImageReader imageReaderNewInstance = ImageReader.newInstance(iImageReaderParameterSets2.width, iImageReaderParameterSets2.height, iImageReaderParameterSets2.format, iImageReaderParameterSets2.maxImages);
                        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.ORIGINAL, false);
                        int i13 = iImageReaderParameterSets2.imageType;
                        int i14 = iImageReaderParameterSets2.cameraType;
                        h hVar = new h();
                        hVar.f7903a = i13;
                        hVar.b = i14;
                        imageReaderNewInstance.setOnImageAvailableListener(hVar, this.f7876g);
                        eVarValueAt.e = imageReaderNewInstance;
                        int i15 = eVarValueAt.b;
                        if (i15 != -1) {
                            sparseArray.get(i15).e = imageReaderNewInstance;
                        }
                    }
                    this.e.append(sparseArray.keyAt(i12), eVarValueAt);
                }
                Log.d("PostProcessor", "configHALOutputSurface: X", new Object[0]);
                sparseArray2 = this.e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sparseArray2;
    }

    public final void o() {
        ImageReader imageReader;
        Log.d("PostProcessor", "deInit: E", new Object[0]);
        synchronized (this.f7879j) {
            try {
                if (this.e.size() != 0) {
                    for (int i10 = 0; i10 < this.e.size(); i10++) {
                        Y5.e eVarValueAt = this.e.valueAt(i10);
                        if (eVarValueAt.f10253c && (imageReader = eVarValueAt.e) != null) {
                            imageReader.close();
                        }
                    }
                    this.e.clear();
                }
                if (!this.d.isEmpty()) {
                    Iterator it = this.d.iterator();
                    while (it.hasNext()) {
                        ((ImageReader) it.next()).close();
                    }
                    this.d.clear();
                }
                this.f7888s = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("PostProcessor", "deInit: X", new Object[0]);
    }

    public final void p() {
        if (w()) {
            Log.w("PostProcessor", "destroyWhenTasksFinished: STATE_STOPPED. " + this, new Object[0]);
            return;
        }
        Log.i("PostProcessor", "destroyWhenTasksFinished: " + this, new Object[0]);
        synchronized (this.f7879j) {
            try {
                if (this.f7893x == 1) {
                    this.f7893x = 2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        A();
    }

    public final void q() {
        Log.d("PostProcessor", "discardFreeBuffers: E", new Object[0]);
        synchronized (this.f7879j) {
            try {
                if (!this.d.isEmpty()) {
                    for (ImageReader imageReader : this.d) {
                        Locale locale = Locale.ENGLISH;
                        Log.d("PostProcessor", "discardFreeBuffers: imageReader_" + imageReader.getWidth() + "x" + imageReader.getHeight() + "_f" + imageReader.getImageFormat() + "_m" + imageReader.getMaxImages(), new Object[0]);
                        imageReader.discardFreeBuffers();
                    }
                }
                for (int i10 = 0; i10 < this.e.size(); i10++) {
                    Y5.e eVarValueAt = this.e.valueAt(i10);
                    ImageReader imageReader2 = eVarValueAt.f10253c ? eVarValueAt.e : null;
                    if (imageReader2 != null) {
                        Locale locale2 = Locale.ENGLISH;
                        Log.d("PostProcessor", "discardFreeBuffers: imageReader_" + imageReader2.getWidth() + "x" + imageReader2.getHeight() + "_f" + imageReader2.getImageFormat() + "_m" + imageReader2.getMaxImages(), new Object[0]);
                        imageReader2.discardFreeBuffers();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("PostProcessor", "discardFreeBuffers: X", new Object[0]);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0013 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: P9.r */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: long */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: long */
    /* JADX WARN: Multi-variable type inference failed */
    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final void r(long j10, Image image) {
        i iVar = (i) this.f7891v.get(Long.valueOf(j10));
        try {
            if (iVar == null) {
                Log.d("PostProcessor", "could not encode jpeg for null super night data", new Object[0]);
                return;
            }
            try {
                Log.d("PostProcessor", "doEncodeJpeg: E", new Object[0]);
                iVar.f7904a.setMainImage(image);
                z(j10, iVar.f7904a);
                HashMap map = this.f7891v;
                Long lValueOf = Long.valueOf(j10);
                map.remove(lValueOf);
                Object[] objArr = new Object[0];
                Log.d("PostProcessor", "doEncodeJpeg: X", objArr);
                this = objArr;
                j10 = lValueOf;
            } catch (Exception e2) {
                this.f7872F.onError(e2.getMessage(), "could not reprocess image with timestamp " + j10);
                HashMap map2 = this.f7891v;
                Long lValueOf2 = Long.valueOf(j10);
                map2.remove(lValueOf2);
                Object[] objArr2 = new Object[0];
                Log.d("PostProcessor", "doEncodeJpeg: X", objArr2);
                this = objArr2;
                j10 = lValueOf2;
            }
        } catch (Throwable th2) {
            this.f7891v.remove(Long.valueOf(j10));
            Log.d("PostProcessor", "doEncodeJpeg: X", new Object[0]);
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        Log.d("PostProcessor", "finish: E", new Object[0]);
        boolean zV = v();
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7879j) {
            try {
                if (!this.f7874c.isEmpty() && zV) {
                    arrayList.addAll(this.f7874c.values());
                    this.f7874c.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((l) it.next()).v();
        }
        HandlerThread handlerThread = this.f7875f;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                try {
                    Log.d("PostProcessor", "E: mWorkerThread", new Object[0]);
                    this.f7875f.join(5000L);
                    Log.d("PostProcessor", "X: mWorkerThread", new Object[0]);
                } catch (IllegalArgumentException | InterruptedException e2) {
                    Log.w("PostProcessor", "finish: failed!", e2);
                    if (this.f7875f.isAlive()) {
                    }
                }
            } finally {
                if (this.f7875f.isAlive()) {
                    this.f7875f.quit();
                }
                this.f7875f = null;
                this.f7876g = null;
            }
        }
        Log.d("PostProcessor", "finish: X", new Object[0]);
    }

    public final ReprocessData t(o oVar, Image image, String str, int i10, boolean z4) {
        p pVar = oVar.f7788r;
        ICustomCaptureResult iCustomCaptureResult = oVar.f7766g;
        boolean z7 = oVar.f7773j0;
        Log.d("PostProcessor", "generateReprocessData = " + iCustomCaptureResult.getResults() + " image|tag = " + image + "|" + str + " reprocessFunction = " + i10 + " isRemosaic = " + (z7 ? 1 : 0), new Object[0]);
        ReprocessData reprocessData = new ReprocessData(image, str, z7 ? 1 : 0, iCustomCaptureResult, pVar.f7810G, pVar.f7812I.getWidth(), pVar.f7812I.getHeight(), pVar.f7813J, this.f7872F);
        reprocessData.setReprocessFunctionType(i10);
        reprocessData.setJpegQuality(pVar.f7819Q);
        reprocessData.setImageFromPool(z4);
        if (oVar.f7741J) {
            reprocessData.setTuningImage(oVar.f7742K);
            reprocessData.setKeepTuningImage(true);
            reprocessData.setTuningImageFromPool(true);
        }
        if (1212500294 == reprocessData.getOutputFormat()) {
            if (pVar.f7804A) {
                reprocessData.setRotateOrientationToZero(true);
            }
            if (pVar.f7828Z) {
                reprocessData.setOrientation(pVar.f7862w);
            }
        }
        reprocessData.setSiqeType(pVar.f7830a0);
        reprocessData.setYuvInputSize(pVar.f7844j.getWidth(), pVar.f7844j.getHeight());
        reprocessData.setRawInputSize(oVar.f7748R, oVar.f7749S);
        reprocessData.setDataStatusCallback(this.f7870D);
        reprocessData.setImageName(oVar.f7753W);
        return reprocessData;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{mCameraToken=");
        sb2.append(this.f7885p);
        sb2.append(", mOwnerToken=");
        sb2.append(this.f7886q);
        sb2.append(", mState=");
        return N.h(sb2, this.f7893x, '}');
    }

    public final o u(long j10) {
        o oVar;
        synchronized (this.f7882m) {
            oVar = this.f7880k.get(Long.valueOf(j10));
        }
        return oVar;
    }

    public final boolean v() {
        boolean zIsEmpty;
        synchronized (this.f7882m) {
            Log.d("PostProcessor", "isIdle: processor = " + this + ", taskNum = " + this.f7880k.size(), new Object[0]);
            zIsEmpty = this.f7880k.isEmpty();
        }
        return zIsEmpty;
    }

    @JacocoForceIgnore
    public final boolean w() {
        boolean z4;
        synchronized (this.f7879j) {
            z4 = 3 == this.f7893x;
        }
        return z4;
    }

    public final o y(long j10) {
        o oVarRemove;
        b.a aVar;
        b.C0201b c0201b;
        synchronized (this.f7882m) {
            oVarRemove = this.f7880k.remove(Long.valueOf(j10));
        }
        if (oVarRemove != null && (aVar = this.f7877h) != null && (c0201b = com.android.camera.b.this.f12757a) != null && c0201b.i()) {
            N9.f.a(800, 0);
        }
        return oVarRemove;
    }

    public final void z(long j10, ReprocessData reprocessData) {
        synchronized (this.f7883n) {
            this.f7881l.put(Long.valueOf(j10), reprocessData);
        }
        com.android.camera.b.b().submit(reprocessData);
    }
}
