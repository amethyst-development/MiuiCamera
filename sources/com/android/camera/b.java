package com.android.camera;

import A.E2;
import A.O;
import A.RunnableC0645x;
import Bg.l;
import F3.f;
import P5.C0998h;
import P9.A;
import P9.AbstractC1038b;
import P9.g;
import P9.n;
import P9.o;
import P9.r;
import P9.s;
import P9.u;
import Y5.d;
import Y5.e;
import android.os.RemoteException;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.Reprocessor;
import com.xiaomi.camera.imagecodec.ReprocessorFactory;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.MiCameraAlgo;
import com.xiaomi.protocol.ICustomCaptureResult;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import r9.C3232c;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f12756f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0201b f12757a;
    public WeakReference<u> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12758c;
    public boolean d;
    public final a e = new a();

    public class a {
        public a() {
        }

        public final void a(o oVar) {
            u uVar = oVar.f7800x;
            if (uVar != null) {
                uVar.b(oVar);
                return;
            }
            b bVar = b.this;
            WeakReference<u> weakReference = bVar.b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            bVar.b.get().b(oVar);
        }
    }

    /* JADX INFO: renamed from: com.android.camera.b$b, reason: collision with other inner class name */
    public class C0201b {
        public r b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SparseArray<e> f12761c;
        public boolean e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CopyOnWriteArrayList f12760a = new CopyOnWriteArrayList();
        public final Object d = new Object();

        public C0201b() {
            ReprocessorFactory.init(Global.getApplication());
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.W2()) {
                b.b().setVirtualCameraIds(String.valueOf(f.T().f2680a.N()), String.valueOf(f.T().f2680a.k()));
            }
            b.b().init(Global.getApplication());
            if (c3593b.U()) {
                if (c3593b.e.W2()) {
                    ReprocessorFactory.getReprocessor(ReprocessorFactory.ReprocessorType.OFFLINE_CAMERA).setOfflineCameraIds(String.valueOf(f.T().f2680a.c()), String.valueOf(f.T().f2680a.u()));
                }
                ReprocessorFactory.getReprocessor(ReprocessorFactory.ReprocessorType.OFFLINE_CAMERA).init(Global.getApplication());
            }
            l.u(Schedulers.io(), new E2(this, 1));
        }

        @JacocoForceIgnore
        public static boolean j(SparseArray sparseArray, SparseArray sparseArray2) {
            if (sparseArray == null || sparseArray2 == null || sparseArray.size() == 0 || sparseArray2.size() == 0 || sparseArray.size() != sparseArray2.size()) {
                return false;
            }
            int i10 = 0;
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                if (sparseArray2.indexOfKey(iKeyAt) < 0 || !((e) sparseArray.valueAt(i11)).equals((e) sparseArray2.get(iKeyAt))) {
                    return false;
                }
                i10++;
            }
            return sparseArray.size() == i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x00d1, code lost:
        
            com.android.camera.log.Log.d("LocalParallelService", "configCaptureOutputBuffer: reuse active processor: " + r3, new java.lang.Object[0]);
            r0 = r3.f7879j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00eb, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00ec, code lost:
        
            r3.f7886q = r9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00ee, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00ef, code lost:
        
            r0 = r3.f7879j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00f1, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00f2, code lost:
        
            r3.f7885p = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00f4, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00f5, code lost:
        
            r0 = r7.b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00f7, code lost:
        
            if (r0 == null) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00f9, code lost:
        
            if (r0 == r3) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00fb, code lost:
        
            r1 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00fc, code lost:
        
            r7.f12761c = r8;
            r7.b = r3;
            r0 = r3.f7879j;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0102, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0103, code lost:
        
            r3 = r3.e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0105, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0106, code lost:
        
            r0 = Y5.d.b(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x010a, code lost:
        
            r3 = true;
            r6 = r1;
            r1 = r0;
            r0 = r6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final SparseArray<e> a(@NonNull SparseArray<e> sparseArray, int i10, int i11) throws RemoteException {
            r rVar;
            boolean z4;
            SparseArray<e> sparseArrayN;
            r rVar2;
            SparseArray<e> sparseArray2;
            r rVar3;
            SparseArray<e> sparseArray3;
            if (sparseArray.size() <= 0) {
                throw new RemoteException("List is empty");
            }
            synchronized (this.d) {
                while (!this.e) {
                    Log.i("LocalParallelService", "waiting mivi engine...", new Object[0]);
                    try {
                        this.d.wait(50L);
                    } catch (InterruptedException e) {
                        Log.e("LocalParallelService", e.getMessage(), new Object[0]);
                    }
                }
            }
            synchronized (this) {
                SparseArray<e> sparseArray4 = null;
                rVar2 = null;
                rVar = null;
                r rVar4 = null;
                if (j(sparseArray, this.f12761c) && (rVar3 = this.b) != null && rVar3.k()) {
                    Log.d("LocalParallelService", "configCaptureOutputBuffer: reuse current processor: " + this.b, new Object[0]);
                    r rVar5 = this.b;
                    synchronized (rVar5.f7879j) {
                        rVar5.f7886q = i10;
                    }
                    r rVar6 = this.b;
                    synchronized (rVar6.f7879j) {
                        rVar6.f7885p = i11;
                    }
                    r rVar7 = this.b;
                    synchronized (rVar7.f7879j) {
                        sparseArray3 = rVar7.e;
                    }
                    sparseArrayN = d.b(sparseArray3);
                } else {
                    Log.d("LocalParallelService", "configCaptureOutputBuffer: active PostProcessor size: " + this.f12760a.size(), new Object[0]);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= this.f12760a.size()) {
                            rVar = null;
                            z4 = false;
                            break;
                        }
                        r rVar8 = (r) this.f12760a.get(i12);
                        if (!rVar8.w()) {
                            synchronized (rVar8.f7879j) {
                                sparseArray2 = rVar8.e;
                            }
                            if (j(sparseArray, sparseArray2) && rVar8.k()) {
                                break;
                            }
                        }
                        i12++;
                    }
                    if (z4) {
                        sparseArrayN = sparseArray4;
                        rVar2 = rVar;
                    } else {
                        r rVarF = f();
                        synchronized (rVarF.f7879j) {
                            rVarF.f7886q = i10;
                        }
                        synchronized (rVarF.f7879j) {
                            rVarF.f7885p = i11;
                        }
                        this.f12760a.add(rVarF);
                        Log.d("LocalParallelService", "configCaptureOutputBuffer: new processor: " + rVarF, new Object[0]);
                        r rVar9 = this.b;
                        if (rVar9 == null) {
                            rVar9 = rVar;
                        }
                        this.f12761c = sparseArray;
                        this.b = rVarF;
                        sparseArrayN = rVarF.n(sparseArray);
                        rVar2 = rVar9;
                    }
                }
            }
            if (rVar2 != null) {
                rVar2.p();
            }
            return sparseArrayN;
        }

        public final void b(@NonNull BufferFormat bufferFormat) {
            r rVarC = c();
            if (rVarC == null || rVarC.w()) {
                Log.w("LocalParallelService", "configCaptureSession: null processor or STATE_STOPPED. processor: " + rVarC, new Object[0]);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iF = P9.c.b().f(300, 6);
            Log.i("PostProcessor", "configCaptureSession: E. format = " + bufferFormat, new Object[0]);
            synchronized (rVarC.f7879j) {
                try {
                    P9.l lVar = rVarC.f7874c.get(bufferFormat);
                    if (lVar == null || lVar.n() || !lVar.x()) {
                        P9.l lVar2 = rVarC.b;
                        if (lVar2 != null) {
                            lVar2.w();
                        }
                        if (!rVarC.f7874c.isEmpty()) {
                            rVarC.q();
                        }
                        AbstractC1038b gVar = bufferFormat.getGraphDescriptor().getStreamNumber() == 2 ? new g(rVarC.f7871E, bufferFormat) : new A(rVarC.f7871E, bufferFormat);
                        int i10 = rVarC.f7873a;
                        if (i10 > 0) {
                            gVar.f7707a = i10;
                        }
                        gVar.e = i10;
                        gVar.J();
                        gVar.I(MiCameraAlgo.createSessionByOutputConfigurations(bufferFormat, gVar.b(bufferFormat), rVarC.f7867A));
                        rVarC.f7874c.put(bufferFormat, gVar);
                        rVarC.b = gVar;
                        Log.i("PostProcessor", "configCaptureSession: X. new image processor: " + gVar, new Object[0]);
                    } else {
                        P9.l lVar3 = rVarC.b;
                        if (lVar3 != lVar) {
                            if (lVar3 != null) {
                                lVar3.w();
                            }
                            rVarC.b = lVar;
                        }
                        Log.i("PostProcessor", "configCaptureSession: X. reuse image processor: " + lVar, new Object[0]);
                    }
                } finally {
                }
            }
            P9.c.b().i(iF);
            LogK.i("LocalParallelService", "configCaptureSession: cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }

        public final r c() {
            r rVar;
            synchronized (this) {
                rVar = this.b;
            }
            return rVar;
        }

        @JacocoIgnore(ignore = false, key = "supportHHTAlgo", type = 0)
        public final int d() {
            int size;
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "getParallelTaskNum: null processor", new Object[0]);
                return 0;
            }
            synchronized (rVarC.f7882m) {
                Log.d("PostProcessor", "isIdle: processor = " + rVarC + ", taskNum = " + rVarC.f7880k.size(), new Object[0]);
                size = rVarC.f7880k.size();
            }
            return size;
        }

        public final Iterator<r> e() {
            Iterator<r> it;
            synchronized (this) {
                it = this.f12760a.iterator();
            }
            return it;
        }

        public final r f() {
            Global.getApplication();
            b bVar = b.this;
            r rVar = new r(bVar.e);
            int i10 = bVar.f12758c;
            if (i10 > 0) {
                rVar.f7873a = i10;
            }
            rVar.f7887r = bVar.d;
            Log.d("LocalParallelService", "initPostProcessor: maxParallelRequestNumber = " + bVar.f12758c + ", SRRequireReprocess = " + bVar.d, new Object[0]);
            return rVar;
        }

        public final boolean g() {
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "isAnyRequestBlocked: null processor", new Object[0]);
                return false;
            }
            synchronized (rVarC.f7882m) {
                try {
                    for (o oVar : rVarC.f7880k.values()) {
                        int i10 = oVar.f7732A;
                        if (i10 != 0 && i10 != 1 && i10 != 20 && i10 != 8 && i10 != 10 && i10 != 17 && i10 != 18 && i10 != 24 && !C3232c.a(i10) && oVar.f7803z) {
                            Log.d("PostProcessor", "isAnyRequestBlocked: taskData algoType:" + oVar.f7732A + ", timestamp:" + oVar.e, new Object[0]);
                            return true;
                        }
                    }
                    return false;
                } finally {
                }
            }
        }

        public final boolean h() {
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "isAnyRequestIsHWMFNRProcessing: null processor", new Object[0]);
                return false;
            }
            synchronized (rVarC.f7882m) {
                try {
                    Iterator<o> it = rVarC.f7880k.values().iterator();
                    while (it.hasNext()) {
                        if (it.next().f7802y) {
                            return true;
                        }
                    }
                    return false;
                } finally {
                }
            }
        }

        public final boolean i() {
            Iterator<r> itE = e();
            while (itE.hasNext()) {
                if (!itE.next().v()) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean k() {
            boolean z4;
            int i10;
            boolean z7 = true;
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "needWaitProcess: null processor", new Object[0]);
                return false;
            }
            boolean zIsImageQueueFull = ImagePool.getHalPoolInstance().isImageQueueFull(4);
            if (zIsImageQueueFull) {
                Log.i("PostProcessor", "needWaitImageClose: return true", new Object[0]);
            }
            if (!zIsImageQueueFull) {
                boolean z10 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.I5()) {
                    P9.l lVar = rVarC.b;
                    synchronized (rVarC.f7882m) {
                        try {
                            i10 = 0;
                            for (o oVar : rVarC.f7880k.values()) {
                                if (oVar.f7746P == lVar && (oVar.f7803z || 1 == oVar.f7747Q)) {
                                    i10++;
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    P9.l lVar2 = rVarC.b;
                    z4 = lVar2 != null && lVar2.o(i10);
                } else {
                    P9.l lVar3 = rVarC.b;
                    if (lVar3 == null || !lVar3.k()) {
                    }
                }
                if (z4) {
                    Log.i("PostProcessor", "needWaitAlgorithmEngine: return true", new Object[0]);
                }
                if (!z4) {
                    z7 = false;
                }
            }
            return z7;
        }

        public final void l(ICustomCaptureResult iCustomCaptureResult, boolean z4) {
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "onCaptureCompleted: null processor", new Object[0]);
                return;
            }
            rVarC.f7884o.getClass();
            Log.d("PostProcessor", "[0] onCaptureCompleted: timestamp = " + iCustomCaptureResult.getTimeStamp() + " frameNo = " + iCustomCaptureResult.getFrameNumber(), new Object[0]);
            n.e.f7730a.e(iCustomCaptureResult, z4);
        }

        @JacocoForceIgnore
        public final void m(int i10, long j10) {
            n.a aVar;
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "onCaptureFailed: null processor", new Object[0]);
                return;
            }
            r.g gVar = rVarC.f7884o;
            gVar.getClass();
            Log.w("PostProcessor", "[0] onCaptureFailed: reason = " + i10 + " firstTimestamp = " + j10, new Object[0]);
            n nVar = n.e.f7730a;
            s sVar = new s(j10, r.this.f7868B, true);
            synchronized (nVar) {
                try {
                    Log.d("ParallelDataZipper", "postCaptureFail: timestamp = " + j10, new Object[0]);
                    if (!nVar.f7722a.isAlive() || (aVar = nVar.b) == null) {
                        Log.w("ParallelDataZipper", "postCaptureFail: worker thread has died", new Object[0]);
                        nVar.h(sVar);
                    } else {
                        nVar.b.sendMessage(aVar.obtainMessage(2, sVar));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX WARN: Type inference failed for: r4v19, types: [P9.l, T] */
        public final void n(o oVar) {
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "onCaptureStarted: null processor", new Object[0]);
                return;
            }
            r.g gVar = rVarC.f7884o;
            r rVar = r.this;
            rVar.getClass();
            rVar.f7895z = P9.c.b().f(5000, 2);
            long j10 = oVar.e;
            v9.d dVar = oVar.L;
            LogK.i("PostProcessor", "[0] onCaptureStarted: timestamp = " + j10 + ", savePath = " + oVar.f7786q + ", fusionType = " + dVar);
            if (!oVar.f7738G) {
                r.f(r.this, j10, oVar);
                Camera2Module.d dVar2 = oVar.f7801x0;
                if (dVar2 != null) {
                    dVar2.a();
                }
                if (oVar.f7732A != 4) {
                    oVar.f7803z = true;
                }
                oVar.f7746P = r.this.b;
            }
            P9.l lVar = r.this.b;
            v9.b bVar = new v9.b(oVar.f7732A, lVar instanceof g ? 2 : 1, oVar.f7733B, j10, oVar.f7758a0, oVar.f7738G, lVar);
            bVar.f29170x = oVar.f7775k0;
            bVar.f29163q = r.this.f7868B;
            bVar.f29158l = oVar.f7741J;
            bVar.f29161o = dVar;
            bVar.f29168v = oVar.f7771i0;
            bVar.f29159m = oVar.f7745O;
            if (C0998h.S0(f.T().P())) {
                boolean z4 = 10 == oVar.f7732A;
                Log.d("CaptureData", O.b("setPartialProcess: ", z4), new Object[0]);
                bVar.f29165s = z4;
            }
            n.a aVar = n.e.f7730a.b;
            if (aVar != null) {
                aVar.post(new RunnableC0645x(1, gVar, bVar, oVar));
            } else {
                Log.e("PostProcessor", "error in zipper handler", new Object[0]);
            }
        }

        public final void o() {
            boolean z4;
            r rVarC = c();
            if (rVarC == null) {
                Log.w("LocalParallelService", "onRepeatingCaptureEnd: null processor", new Object[0]);
                return;
            }
            r rVar = r.this;
            synchronized (rVar.f7882m) {
                try {
                    if (rVar.f7880k.isEmpty()) {
                        return;
                    }
                    Iterator<Map.Entry<Long, o>> it = rVar.f7880k.entrySet().iterator();
                    long j10 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            z4 = false;
                            break;
                        }
                        Map.Entry<Long, o> next = it.next();
                        long jLongValue = next.getKey().longValue();
                        o value = next.getValue();
                        if (value.f7760c == 9) {
                            if (jLongValue > j10) {
                                j10 = jLongValue;
                            }
                            if (value.f7734C) {
                                z4 = true;
                                break;
                            }
                        }
                    }
                    if (!z4 && j10 > 0) {
                        Log.d("PostProcessor", "updateParallelTaskData : data for " + j10 + " update isNeedThumbnail", new Object[0]);
                        rVar.f7880k.get(Long.valueOf(j10)).f7734C = true;
                    }
                } finally {
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f12763a = new b();
    }

    public static Reprocessor b() {
        if (f12756f == -1) {
            boolean z4 = C3593b.f29847h;
            f12756f = C3593b.C0436b.f29857a.e.x5();
        }
        return ReprocessorFactory.getReprocessor(ReprocessorFactory.ReprocessorType.values()[f12756f]);
    }

    public final C0201b a() {
        if (this.f12757a == null && !C3593b.P()) {
            Log.d("LocalParallelService", "onCreate", new Object[0]);
            if (C3593b.C0436b.f29857a.e.P5()) {
                this.f12757a = new C0201b();
            } else {
                Log.d("LocalParallelService", "This device does not support Algo up, do nothing.", new Object[0]);
            }
        }
        return this.f12757a;
    }
}
