package P9;

import A.C0589l2;
import A.C0594m2;
import A.C0597n0;
import A.C0611q;
import A.C0644w3;
import A.M;
import A.N;
import A3.C0714o0;
import L0.D;
import P9.r;
import android.annotation.SuppressLint;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.protocol.ICustomCaptureResult;
import io.reactivex.android.schedulers.AndroidSchedulers;
import j6.C2797b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import jb.C2812a;
import r9.C3232c;
import v9.C3497a;
import v9.b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f7722a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LongSparseArray<b.a> f7723c = new LongSparseArray<>(4);

    @SuppressLint({"UseSparseArrays"})
    public final ConcurrentHashMap d = new ConcurrentHashMap(4);

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10;
            int i11 = message.what;
            n nVar = n.this;
            if (i11 == 1 || i11 == 2) {
                Object obj = message.obj;
                if (obj != null) {
                    nVar.h((s) obj);
                    return;
                }
                return;
            }
            if (i11 == 3) {
                Object obj2 = message.obj;
                if (obj2 != null) {
                    nVar.j((v9.b) obj2);
                    return;
                }
                return;
            }
            if (i11 != 4) {
                Log.d("ParallelDataZipper", "unexpected msg: " + message.what, new Object[0]);
                return;
            }
            Object obj3 = message.obj;
            if (obj3 != null) {
                nVar.getClass();
                long j10 = ((b.C0417b) obj3).f29187a;
                ConcurrentHashMap concurrentHashMap = nVar.d;
                v9.b bVar = (v9.b) concurrentHashMap.get(Long.valueOf(j10));
                if (bVar == null || bVar.b()) {
                    return;
                }
                Log.d("ParallelDataZipper", V1.A.c(j10, "release timeout task: "), new Object[0]);
                concurrentHashMap.remove(Long.valueOf(j10));
                ArrayList arrayListB = nVar.b(j10, bVar, true);
                if (bVar.f29165s) {
                    int i12 = bVar.f29166t;
                    v9.h hVarA = bVar.a();
                    if (hVarA != null) {
                        arrayListB.addAll(hVarA.f29240a);
                    }
                    i10 = i12;
                } else {
                    arrayListB.addAll(bVar.f29152f);
                    i10 = 0;
                }
                r.b bVar2 = bVar.f29163q;
                if (bVar2 != null) {
                    l lVar = bVar.f29164r;
                    Log.d("PostProcessor", "[z] onParallelDataTimeout: firstTimestamp = " + j10 + ", dispatchedNum = " + i10, new Object[0]);
                    bVar2.b(j10, i10, arrayListB, lVar);
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ICustomCaptureResult f7725a;
        public final /* synthetic */ boolean b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b(ICustomCaptureResult iCustomCaptureResult, boolean z4) {
            this.f7725a = iCustomCaptureResult;
            this.b = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jA;
            int i10;
            boolean z4;
            v9.d dVar;
            boolean z7;
            long j10;
            boolean z10;
            ICustomCaptureResult iCustomCaptureResult;
            n nVar;
            ICustomCaptureResult iCustomCaptureResult2 = this.f7725a;
            long timeStamp = iCustomCaptureResult2.getTimeStamp();
            int sequenceId = iCustomCaptureResult2.getSequenceId();
            String captureId = iCustomCaptureResult2.getCaptureId();
            v9.d dVar2 = v9.d.b;
            n nVar2 = n.this;
            v9.b bVar = (v9.b) nVar2.d.get(Long.valueOf(timeStamp));
            if (bVar == null) {
                ConcurrentHashMap concurrentHashMap = nVar2.d;
                v9.b bVar2 = (v9.b) concurrentHashMap.entrySet().stream().filter(new G1.g(captureId, 2)).map(new C0611q(10)).findFirst().orElse(null);
                if (bVar2 == null) {
                    jA = n.a(nVar2, timeStamp);
                    Locale locale = Locale.ENGLISH;
                    Log.w("ParallelDataZipper", "setResult: no capture data with captureId: " + captureId + ", try timestamp: " + jA, new Object[0]);
                    bVar = (v9.b) concurrentHashMap.get(Long.valueOf(jA));
                } else {
                    bVar = bVar2;
                    jA = timeStamp;
                }
            } else {
                jA = timeStamp;
            }
            if (bVar == null) {
                Log.e("ParallelDataZipper", V1.A.c(jA, "setResult: no capture data with timestamp: "), new Object[0]);
                z10 = false;
                z7 = false;
                j10 = jA;
                dVar = dVar2;
                i10 = 0;
                z4 = false;
            } else {
                i10 = bVar.b;
                z4 = bVar.f29158l;
                dVar = bVar.f29161o;
                z7 = bVar.f29159m;
                j10 = bVar.d;
                z10 = true;
            }
            b.a aVar = nVar2.f7723c.get(timeStamp);
            if (aVar == null) {
                aVar = new b.a(i10, z4, dVar, z10, z7);
                aVar.f29184p = captureId;
                nVar2.f7723c.append(timeStamp, aVar);
                iCustomCaptureResult = iCustomCaptureResult2;
                nVar = nVar2;
            } else {
                aVar.f29184p = captureId;
                if (aVar.b == i10 || i10 == 0) {
                    iCustomCaptureResult = iCustomCaptureResult2;
                    nVar = nVar2;
                } else {
                    iCustomCaptureResult = iCustomCaptureResult2;
                    nVar = nVar2;
                    Log.d("ParallelDataZipper", C0644w3.i("setResult: update stream number with: ", i10), new Object[0]);
                    aVar.b = i10;
                }
                if (aVar.f29174f != z4) {
                    aVar.f29174f = z4;
                }
                if (aVar.f29176h != dVar) {
                    aVar.f29176h = dVar;
                }
                if (aVar.f29177i != z7) {
                    aVar.f29177i = z7;
                }
            }
            aVar.f29182n = j10;
            StringBuilder sbC = C0589l2.c(timeStamp, "setResult: timestamp = ", ", firstTimestamp = ");
            sbC.append(j10);
            sbC.append(", sequenceId = ");
            sbC.append(sequenceId);
            sbC.append(", streamNum = ");
            sbC.append(aVar.b);
            sbC.append(", isFirst = ");
            boolean z11 = this.b;
            sbC.append(z11);
            sbC.append(", fusionType = ");
            sbC.append(dVar);
            sbC.append(", hasCaptureData = ");
            sbC.append(z10);
            sbC.append(", isHdrSr = ");
            sbC.append(z7);
            Log.d("ParallelDataZipper", sbC.toString(), new Object[0]);
            if (!aVar.f29181m) {
                aVar.f29181m = z10;
            }
            aVar.d(iCustomCaptureResult, z11);
            nVar.c(aVar);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f7727a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f7728c;
        public final /* synthetic */ boolean d;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(Image image, int i10, int i11, boolean z4) {
            this.f7727a = image;
            this.b = i10;
            this.f7728c = i11;
            this.d = z4;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x007e A[PHI: r9
          0x007e: PHI (r9v3 v9.b) = (r9v2 v9.b), (r9v10 v9.b) binds: [B:5:0x0023, B:12:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            long j10;
            boolean z4;
            int i10;
            boolean z7;
            boolean z10;
            String str;
            Image image = this.f7727a;
            try {
                long timestamp = image.getTimestamp();
                n nVar = n.this;
                b.a aVar = nVar.f7723c.get(timestamp);
                v9.d dVar = v9.d.b;
                ConcurrentHashMap concurrentHashMap = nVar.d;
                v9.b bVar = (v9.b) concurrentHashMap.get(Long.valueOf(timestamp));
                if (bVar != null) {
                    j10 = timestamp;
                } else {
                    if (aVar != null && (str = aVar.f29184p) != null && (bVar = (v9.b) concurrentHashMap.entrySet().stream().filter(new D(str, 1)).map(new C0597n0(10)).findFirst().orElse(null)) == null) {
                        Log.w("ParallelDataZipper", "setImage: no capture data with captureId: ".concat(str), new Object[0]);
                    }
                    if (bVar == null) {
                        long jA = n.a(nVar, timestamp);
                        Log.d("ParallelDataZipper", V1.A.c(jA, "setImage: try to find capture data with timestamp: "), new Object[0]);
                        j10 = jA;
                        bVar = (v9.b) concurrentHashMap.get(Long.valueOf(jA));
                    }
                }
                boolean z11 = true;
                if (bVar == null) {
                    Log.w("ParallelDataZipper", V1.A.c(j10, "setImage: no capture data with timestamp: "), new Object[0]);
                    z7 = false;
                    z4 = false;
                    i10 = 0;
                    z10 = false;
                } else {
                    int i11 = bVar.b;
                    boolean z12 = bVar.f29158l;
                    v9.d dVar2 = bVar.f29161o;
                    z4 = bVar.f29159m;
                    long j11 = bVar.d;
                    i10 = i11;
                    z7 = true;
                    z10 = z12;
                    dVar = dVar2;
                    j10 = j11;
                }
                if (aVar == null) {
                    aVar = new b.a(i10, z10, dVar, z7, z4);
                    nVar.f7723c.append(timestamp, aVar);
                    z11 = false;
                }
                if (!z11) {
                    aVar.f29182n = j10;
                    if (!aVar.f29181m) {
                        aVar.f29181m = z7;
                    }
                }
                StringBuilder sbC = C0589l2.c(timestamp, "setImage: timestamp = ", ", firstTimestamp = ");
                sbC.append(j10);
                sbC.append(", streamNum = ");
                sbC.append(aVar.b);
                sbC.append(", fusionType = ");
                sbC.append(dVar);
                sbC.append(", hasCaptureData = ");
                sbC.append(z7);
                sbC.append(", isHdrSr = ");
                sbC.append(z4);
                Log.d("ParallelDataZipper", sbC.toString(), new Object[0]);
                boolean z13 = aVar.f29181m;
                Image image2 = this.f7727a;
                int i12 = this.b;
                int i13 = this.f7728c;
                boolean z14 = this.d;
                if (z13) {
                    aVar.f(image2, i12, i13, z14, aVar.f29176h);
                    aVar.b();
                } else {
                    if (aVar.f29186r == null) {
                        aVar.f29186r = new ArrayList(2);
                    }
                    ArrayList arrayList = aVar.f29186r;
                    v9.e eVar = new v9.e();
                    eVar.f29191a = image2;
                    eVar.b = i12;
                    eVar.f29192c = i13;
                    eVar.d = z14;
                    arrayList.add(eVar);
                    Locale locale = Locale.ENGLISH;
                    StringBuilder sbB = C0589l2.b(i12, i13, "add pending image: cameraType = ", ", imageType = ", ", isPool = ");
                    sbB.append(z14);
                    Log.d("CaptureData", sbB.toString(), new Object[0]);
                }
                nVar.c(aVar);
            } catch (IllegalStateException unused) {
                Log.d("ParallelDataZipper", String.format(Locale.ENGLISH, "setImage: %s is closed!", image), new Object[0]);
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v9.b f7729a;

        public d(v9.b bVar) {
            this.f7729a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.w("ParallelDataZipper", "Cancel Runnable run", new Object[0]);
            n nVar = n.this;
            nVar.getClass();
            v9.b bVar = this.f7729a;
            long j10 = bVar.d;
            Log.w("ParallelDataZipper", V1.A.c(j10, "tryToCancel: "), new Object[0]);
            if (bVar.b()) {
                Log.w("ParallelDataZipper", "tryToCancel: ready", new Object[0]);
                bVar.f29163q.a(j10, bVar.f29152f);
                nVar.d.remove(Long.valueOf(j10));
                nVar.i(bVar.f29169w);
            }
        }
    }

    @JacocoForceIgnore
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f7730a = new n();
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v9.b f7731a;

        public f(v9.b bVar) {
            this.f7731a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.w("ParallelDataZipper", "Confirm Runnable run", new Object[0]);
            n.this.k(this.f7731a);
        }
    }

    public n() {
        Looper looper;
        L3.i iVarE = L3.l.g().e("ParallelDataZipperThread");
        if (iVarE == null) {
            HandlerThread handlerThread = new HandlerThread("ParallelDataZipperThread");
            this.f7722a = handlerThread;
            handlerThread.start();
            looper = handlerThread.getLooper();
        } else {
            this.f7722a = iVarE.f4726a;
            looper = iVarE.b;
        }
        this.b = new a(looper);
    }

    public static long a(n nVar, long j10) {
        ConcurrentHashMap concurrentHashMap = nVar.d;
        if (concurrentHashMap.containsKey(Long.valueOf(j10))) {
            Log.d("ParallelDataZipper", V1.A.c(j10, "getFirstFrameTimestamp: return current timestamp: "), new Object[0]);
            return j10;
        }
        Long[] lArr = (Long[]) concurrentHashMap.keySet().toArray(new Long[0]);
        if (lArr.length != 0) {
            Arrays.sort(lArr);
            if (lArr.length == 1) {
                return lArr[0].longValue();
            }
            for (int i10 = 0; i10 <= lArr.length - 2; i10++) {
                if (((v9.b) concurrentHashMap.get(lArr[i10])).f29151c > 1 && j10 > lArr[i10].longValue() && j10 < lArr[i10 + 1].longValue()) {
                    return lArr[i10].longValue();
                }
            }
            if (j10 > lArr[lArr.length - 1].longValue() && ((v9.b) concurrentHashMap.get(lArr[lArr.length - 1])).f29151c > 1) {
                return lArr[lArr.length - 1].longValue();
            }
        }
        Log.w("ParallelDataZipper", V1.A.c(j10, "getFirstFrameTimestamp: return the owner timestamp: "), new Object[0]);
        return j10;
    }

    public final ArrayList b(long j10, @Nullable v9.b bVar, boolean z4) {
        LongSparseArray<b.a> longSparseArray;
        Log.d("ParallelDataZipper", V1.A.c(j10, "collectAndRemoveUnreadyDataBean: E. firstTimestamp = "), new Object[0]);
        ArrayList arrayList = new ArrayList();
        String str = bVar != null ? bVar.f29167u : null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = 0;
        while (true) {
            longSparseArray = this.f7723c;
            if (i10 >= longSparseArray.size()) {
                break;
            }
            b.a aVarValueAt = longSparseArray.valueAt(i10);
            long j11 = aVarValueAt.f29183o;
            if (j11 != 0 && (j11 == j10 || aVarValueAt.f29182n == j10 || (str != null && str.equals(aVarValueAt.f29184p)))) {
                Log.d("ParallelDataZipper", "collectAndRemoveUnreadyDataBean: frame " + aVarValueAt.f29183o, new Object[0]);
                arrayList.add(aVarValueAt);
            } else if (z4) {
                if (jCurrentTimeMillis - aVarValueAt.f29185q > (C2797b.f22994j ? SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US : C.DEFAULT_SEEK_FORWARD_INCREMENT_MS) / 2) {
                    Log.d("ParallelDataZipper", "collectAndRemoveUnreadyDataBean: timeout frame " + aVarValueAt.f29183o, new Object[0]);
                    arrayList.add(aVarValueAt);
                }
            }
            i10++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            longSparseArray.remove(((b.a) it.next()).f29183o);
        }
        Log.d("ParallelDataZipper", C0594m2.i(arrayList, new StringBuilder("collectAndRemoveUnreadyDataBean: X. num = ")), new Object[0]);
        return arrayList;
    }

    public final void c(b.a aVar) {
        if (aVar.c()) {
            Locale locale = Locale.ENGLISH;
            Log.d("ParallelDataZipper", V1.A.d(aVar.f29183o, "handleDataBeanIfReady: dataBean with timestamp ", " is ready"), new Object[0]);
            this.f7723c.remove(aVar.f29183o);
            int sequenceId = aVar.f29173c.getSequenceId();
            String str = aVar.f29184p;
            long timeStamp = aVar.f29173c.getTimeStamp();
            long j10 = aVar.f29182n;
            v9.b bVar = (v9.b) this.d.get(Long.valueOf(j10));
            if (bVar == null) {
                StringBuilder sbC = C0589l2.c(timeStamp, "No capture data found for timestamp: ", "|");
                sbC.append(j10);
                Log.e("ParallelDataZipper", sbC.toString(), new Object[0]);
                bVar = (v9.b) this.d.entrySet().stream().filter(new Ka.g(str, 1)).map(new C0714o0(8)).findFirst().orElse(null);
                if (bVar != null) {
                    j10 = bVar.d;
                    aVar.f29182n = j10;
                    Log.d("ParallelDataZipper", V1.A.c(j10, "update data bean's first timestamp to "), new Object[0]);
                }
            }
            if (bVar == null) {
                StringBuilder sb2 = new StringBuilder("No task found with sequenceId: ");
                sb2.append(sequenceId);
                sb2.append(", timestamp: ");
                sb2.append(timeStamp);
                String strC = C0594m2.c(j10, "|", sb2);
                Log.e("ParallelDataZipper", strC, new RuntimeException(strC));
                aVar.a();
                return;
            }
            ArrayList arrayList = bVar.f29152f;
            if (bVar.f29150a == 1 && aVar.f29183o == aVar.f29182n) {
                arrayList.add(0, aVar);
            } else {
                arrayList.add(aVar);
            }
            bVar.f29154h++;
            Log.w("ParallelDataZipper", "tryToCallback:", new Object[0]);
            if (bVar.f29168v != null) {
                if (bVar.b()) {
                    Log.w("ParallelDataZipper", "tryToCallback: checkStatus", new Object[0]);
                    r.b bVar2 = bVar.f29163q;
                    bVar2.getClass();
                    if (!C3232c.d(bVar.f29150a)) {
                        StringBuilder sb3 = new StringBuilder("[z] onParallelDataReady: ");
                        long j11 = bVar.d;
                        sb3.append(j11);
                        Log.d("PostProcessor", sb3.toString(), new Object[0]);
                        r.this.f7871E.b(1, j11);
                    }
                    C3497a c3497a = bVar.f29168v;
                    f fVar = new f(bVar);
                    d dVar = new d(bVar);
                    a aVar2 = this.b;
                    synchronized (c3497a) {
                        c3497a.a(fVar, dVar, AndroidSchedulers.from(aVar2.getLooper()));
                    }
                    return;
                }
                return;
            }
            long j12 = bVar.d;
            if (!bVar.f29165s) {
                if (bVar.b()) {
                    k(bVar);
                    return;
                }
                return;
            }
            r.b bVar3 = bVar.f29163q;
            if (bVar3 != null) {
                Log.d("PostProcessor", V1.A.c(j12, "[z] onPartialDataAvailable: timestamp = "), new Object[0]);
                r.this.f7869C.c(bVar, "onPartialDataAvailable");
                if (bVar.b()) {
                    Log.d("PostProcessor", "[z] onPartialDataAvailable: data is ready", new Object[0]);
                    o oVarU = r.this.u(j12);
                    if (oVarU != null) {
                        oVarU.f7803z = false;
                    } else {
                        Log.w("PostProcessor", V1.A.c(j12, "[z] onPartialDataAvailable: no task with timestamp = "), new Object[0]);
                    }
                    r.this.f7871E.b(0, j12);
                    r.this.A();
                }
            }
            if (bVar.b()) {
                this.d.remove(Long.valueOf(j12));
                i(bVar.f29169w);
            }
        }
    }

    public final synchronized void d(Image image, int i10, int i11, boolean z4) {
        a aVar;
        if (this.f7722a.isAlive() && (aVar = this.b) != null) {
            aVar.post(new c(image, i11, i10, z4));
        }
    }

    public final synchronized void e(@NonNull ICustomCaptureResult iCustomCaptureResult, boolean z4) {
        try {
            if (!(this.f7722a.isAlive() && this.b != null)) {
                throw new IllegalStateException("Thread already died!");
            }
            this.b.post(new b(iCustomCaptureResult, z4));
        } finally {
        }
    }

    public final void f(@NonNull s sVar) {
        a aVar;
        Log.d("ParallelDataZipper", "postReleaseData: timestamp = " + sVar.b, new Object[0]);
        if (this.f7722a.isAlive() && (aVar = this.b) != null) {
            aVar.sendMessage(aVar.obtainMessage(1, sVar));
        } else {
            Log.w("ParallelDataZipper", "postReleaseData: worker thread has died", new Object[0]);
            h(sVar);
        }
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final synchronized void g(@NonNull v9.b bVar) {
        a aVar;
        try {
            if (!(this.f7722a.isAlive() && this.b != null)) {
                throw new IllegalStateException("Thread already die!");
            }
            LogK.i("ParallelDataZipper", "postStartTask: " + bVar);
            if (this.f7722a.isAlive() && (aVar = this.b) != null) {
                aVar.sendMessage(aVar.obtainMessage(3, bVar));
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@NonNull s sVar) {
        r.b bVar;
        l lVar;
        int i10;
        r.b bVar2;
        long j10 = sVar.b;
        Log.d("ParallelDataZipper", V1.A.c(j10, "releaseData: E. firstTimestamp = "), new Object[0]);
        ConcurrentHashMap concurrentHashMap = this.d;
        v9.b bVar3 = (v9.b) concurrentHashMap.get(Long.valueOf(j10));
        ArrayList arrayListB = b(j10, bVar3, false);
        boolean z4 = sVar.f7907c;
        if (bVar3 != null) {
            bVar = bVar3.f29163q;
            lVar = bVar3.f29164r;
            ArrayList arrayList = bVar3.f29152f;
            if (z4 && bVar3.f29165s) {
                i10 = bVar3.f29166t;
                v9.h hVarA = bVar3.a();
                if (hVarA != null) {
                    arrayListB.addAll(hVarA.f29240a);
                }
                if (bVar3.f29151c > 1) {
                    concurrentHashMap.remove(Long.valueOf(j10));
                    i(bVar3.f29169w);
                }
            } else {
                arrayListB.addAll(arrayList);
                i10 = 0;
                if (bVar3.f29151c > 1 || bVar3.f29165s) {
                    concurrentHashMap.remove(Long.valueOf(j10));
                    i(bVar3.f29169w);
                }
            }
        } else {
            bVar = null;
            lVar = null;
            i10 = 0;
        }
        if (bVar == null) {
            Log.d("ParallelDataZipper", "releaseData: using default DataListener", new Object[0]);
            bVar2 = sVar.f7906a;
        } else {
            bVar2 = bVar;
        }
        if (z4) {
            bVar2.getClass();
            Log.d("PostProcessor", "[z] onParallelDataFailed: firstTimestamp = " + j10 + ", dispatchedNum = " + i10, new Object[0]);
            bVar2.b(j10, i10, arrayListB, lVar);
        } else {
            bVar2.a(j10, arrayListB);
        }
        Log.d("ParallelDataZipper", "releaseData: X. CaptureDataBeanArray.size = " + this.f7723c.size() + " | CaptureDataArray.size = " + concurrentHashMap.size(), new Object[0]);
    }

    public final void i(b.C0417b c0417b) {
        a aVar;
        if (!this.f7722a.isAlive() || (aVar = this.b) == null) {
            return;
        }
        aVar.removeMessages(4, c0417b);
    }

    public final void j(@NonNull v9.b bVar) {
        long j10;
        a aVar;
        LogK.i("ParallelDataZipper", "startTask: " + bVar);
        this.d.put(Long.valueOf(bVar.d), bVar);
        if (this.f7722a.isAlive() && (aVar = this.b) != null) {
            aVar.sendMessageDelayed(aVar.obtainMessage(4, bVar.f29169w), C2797b.f22994j ? SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US : C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        }
        ArrayList<b.a> arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            LongSparseArray<b.a> longSparseArray = this.f7723c;
            int size = longSparseArray.size();
            j10 = bVar.d;
            if (i10 >= size) {
                break;
            }
            b.a aVarValueAt = longSparseArray.valueAt(i10);
            if (!aVarValueAt.f29181m && (aVarValueAt.f29182n == j10 || Objects.equals(aVarValueAt.f29184p, bVar.f29167u))) {
                arrayList.add(aVarValueAt);
            }
            i10++;
        }
        if (arrayList.size() > 0) {
            Log.d("ParallelDataZipper", "filterCaptureDataBeanWithNoData: " + arrayList.toString(), new Object[0]);
        }
        Log.d("ParallelDataZipper", C0594m2.i(arrayList, new StringBuilder("updateCaptureDataBean: no data beans size = ")), new Object[0]);
        if (arrayList.size() == 0) {
            return;
        }
        for (b.a aVar2 : arrayList) {
            long j11 = aVar2.f29183o;
            if (j11 == 0) {
                j11 = aVar2.f29182n;
            }
            aVar2.f29182n = j10;
            aVar2.b = bVar.b;
            aVar2.f29174f = bVar.f29158l;
            aVar2.f29176h = bVar.f29161o;
            if (!aVar2.f29181m) {
                aVar2.f29181m = true;
            }
            aVar2.f29177i = bVar.f29159m;
            Locale locale = Locale.ENGLISH;
            Log.d("ParallelDataZipper", M.e(j10, "]", C0589l2.c(j11, "updateCaptureDataBean: update CaptureDataBean[", "] with captureData[")), new Object[0]);
            aVar2.b();
            c(aVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0233  */
    /* JADX WARN: Type inference failed for: r0v20, types: [P9.l, T] */
    /* JADX WARN: Type inference failed for: r13v8, types: [P9.l, T] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(v9.b bVar) {
        long j10;
        boolean z4;
        int i10;
        C2812a.d dVar;
        ICustomCaptureResult iCustomCaptureResult;
        boolean z7;
        int i11;
        boolean z10;
        l lVar;
        long j11 = bVar.d;
        Log.w("ParallelDataZipper", V1.A.c(j11, "tryToConfirm: "), new Object[0]);
        r.b bVar2 = bVar.f29163q;
        if (bVar2 != null) {
            try {
                Iterator it = bVar.f29152f.iterator();
                while (it.hasNext()) {
                    Image image = ((b.a) it.next()).d;
                    if (image != null) {
                        image.getWidth();
                    }
                }
                z4 = true;
            } catch (Exception e2) {
                LogK.e("ParallelDataZipper", "Image is invalid ex=" + e2.getMessage());
                z4 = false;
            }
            LogK.i("ParallelDataZipper", "Data ready and all of the images are available=" + z4);
            L3.l.g().c("shot_device_capture");
            if (bVar.e || !z4) {
                j10 = j11;
                bVar2.a(bVar.d, bVar.f29152f);
            } else {
                Log.d("PostProcessor", "[z] onParallelDataAvailable: " + bVar.d, new Object[0]);
                if (C3594c.b) {
                    for (b.a aVar : bVar.f29152f) {
                        StringBuilder sbJ = N.j("PostProcessor", "[z] onParallelDataAvailable: ------------------------", new Object[0], "[z] onParallelDataAvailable: result timestamp: ");
                        sbJ.append(aVar.f29173c.getTimeStamp());
                        Log.d("PostProcessor", sbJ.toString(), new Object[0]);
                    }
                }
                int i12 = bVar.f29150a;
                LogK.i("PostProcessor", "[z] onParallelDataAvailable: algoType = " + i12);
                boolean z11 = 11 == i12 || 20 == i12;
                o oVarU = r.this.u(bVar.d);
                if (oVarU != null) {
                    ?? r13 = bVar.f29164r;
                    if (r13 != 0) {
                        r13.f7709f = true;
                    }
                    oVarU.f7803z = false;
                    if (z11) {
                        oVarU.f7747Q = 1;
                        oVarU.f7746P = r13;
                    }
                }
                if (i12 != 4) {
                    ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(((b.a) bVar.f29152f.get(0)).d);
                    if (ImagePool.getInstance().isImageQueueFull(imageQueueKey, 4)) {
                        Log.w("PostProcessor", "[z] wait image pool>>", new Object[0]);
                        ImagePool.getInstance().waitIfImageQueueFull(imageQueueKey, 4, 0);
                        Log.w("PostProcessor", "[z] wait image pool<<", new Object[0]);
                    }
                    if (!C2797b.f22959B && !C3232c.d(i12) && (lVar = bVar.f29164r) != null && (oVarU == null || 2 != oVarU.f7747Q)) {
                        lVar.b.getAndIncrement();
                        if (lVar.f7716m) {
                            lVar.f7708c.getAndIncrement();
                            lVar.d.getAndIncrement();
                        }
                    }
                    if (!C3232c.d(i12) && bVar.f29168v == null) {
                        r.this.f7871E.b(0, bVar.d);
                    }
                }
                if (C3232c.d(i12)) {
                    j10 = j11;
                    i10 = 2;
                } else {
                    r rVar = r.this;
                    rVar.getClass();
                    boolean z12 = 11 == i12 || 20 == i12 || 24 == i12;
                    if (oVarU != null) {
                        oVarU.f7802y = false;
                    }
                    if (!z12 && oVarU != null && oVarU.f7741J) {
                        ArrayList arrayList = bVar.f29152f;
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z7 = false;
                                i11 = 1;
                                break;
                            }
                            Integer num = (Integer) ((b.a) it2.next()).f29173c.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                            if (num != null && num.intValue() == 0) {
                                i11 = 1;
                                z7 = true;
                                break;
                            }
                        }
                        boolean z13 = (i11 == i12 || 20 == i12 || 10 == i12) ? z7 : false;
                        int i13 = 0;
                        boolean z14 = false;
                        while (i13 < arrayList.size()) {
                            b.a aVar2 = (b.a) arrayList.get(i13);
                            ArrayList arrayList2 = arrayList;
                            Image image2 = aVar2.f29175g;
                            long j12 = j11;
                            boolean z15 = aVar2.f29180l;
                            if (C3232c.c(i12) || z13) {
                                Integer num2 = (Integer) aVar2.f29173c.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                                if (num2 != null) {
                                    if (z7) {
                                        if (z14) {
                                            Locale locale = Locale.ENGLISH;
                                            Log.d("PostProcessor", K2.j.g(i13, "choose tuning buffer: get the ", " frame metadata"), new Object[0]);
                                            if (z15) {
                                                oVarU.f7742K = image2;
                                                z10 = false;
                                            } else {
                                                oVarU.f7742K = r9.e.k(ImagePool.getInstance(), image2, 1, true);
                                                z10 = true;
                                            }
                                            z14 = true;
                                        } else {
                                            z10 = true;
                                        }
                                    } else if (z14) {
                                    }
                                }
                            } else if (i13 == 0) {
                                if (z15) {
                                    oVarU.f7742K = image2;
                                    z10 = false;
                                } else {
                                    oVarU.f7742K = r9.e.k(ImagePool.getInstance(), image2, 1, true);
                                    z10 = true;
                                }
                            }
                            if (z10 && image2 != null) {
                                image2.close();
                                rVar.f7869C.b(image2);
                                if (z15) {
                                    ImagePool.getInstance().releaseImage(image2);
                                }
                            }
                            i13++;
                            arrayList = arrayList2;
                            j11 = j12;
                        }
                    }
                    j10 = j11;
                    i10 = 2;
                }
                if (i10 == i12 || (3 == i12 && r.this.f7887r)) {
                    r rVar2 = r.this;
                    bVar.f29162p = rVar2.f7869C;
                    if (oVarU != null) {
                        p pVar = oVarU.f7788r;
                        bVar.f29157k = pVar.f7820R;
                        bVar.f29159m = oVarU.f7745O;
                        bVar.f29156j = pVar.f7810G;
                        Size size = pVar.f7844j;
                        if (size != null) {
                            bVar.f29160n = new Size(size.getWidth(), size.getHeight());
                        }
                    }
                    C2812a c2812a = C2812a.b.f23053a;
                    TaskSession taskSessionI = rVar2.b.i();
                    c2812a.getClass();
                    ArrayList arrayList3 = bVar.f29152f;
                    int size2 = arrayList3.size();
                    int i14 = bVar.f29151c;
                    if (i14 != size2) {
                        throw new RuntimeException(C0594m2.i(arrayList3, Mf.f.g(i14, "Loss some capture data, burstNum is: ", "; but data bean list size is: ")));
                    }
                    if (!c2812a.d.isAlive() || (dVar = c2812a.e) == null) {
                        Log.w("MultiFrameProcessor", "processData: sync mode", new Object[0]);
                        c2812a.b(bVar, taskSessionI);
                    } else {
                        Log.v("MultiFrameProcessor", "processData: queue task: " + bVar.d);
                        C2812a.c cVar = new C2812a.c();
                        cVar.f23054a = bVar;
                        cVar.b = taskSessionI;
                        dVar.obtainMessage(1, cVar).sendToTarget();
                    }
                } else if (!z11) {
                    if ((C3232c.c(i12) || C3232c.b(i12) || i12 == 27) && oVarU != null) {
                        oVarU.f7746P = bVar.f29164r;
                    }
                    r.this.f7869C.a(bVar);
                } else if (oVarU != null) {
                    r rVar3 = r.this;
                    rVar3.getClass();
                    Log.d("PostProcessor", "processRaw: E", new Object[0]);
                    ArrayList<b.a> arrayList4 = bVar.f29152f;
                    if (arrayList4 == null || arrayList4.size() == 0) {
                        Log.w("PostProcessor", "processRaw: null data bean list", new Object[0]);
                    } else {
                        long timestamp = ((b.a) arrayList4.get(0)).d.getTimestamp();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(timestamp);
                        String strG = M.g(sb2, File.separator, 0);
                        o oVarU2 = rVar3.u(timestamp);
                        if (oVarU2 == null) {
                            throw new RuntimeException(V1.A.c(timestamp, "no raw parallelTaskData with timestamp "));
                        }
                        ArrayList arrayList5 = new ArrayList(arrayList4.size());
                        ArrayList<Image> arrayList6 = new ArrayList<>(arrayList4.size());
                        for (b.a aVar3 : arrayList4) {
                            arrayList5.add(aVar3.d);
                            arrayList6.add(aVar3.f29175g);
                        }
                        Iterator it3 = bVar.f29152f.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                iCustomCaptureResult = null;
                                break;
                            }
                            b.a aVar4 = (b.a) it3.next();
                            if (aVar4.f29172a) {
                                iCustomCaptureResult = aVar4.f29173c;
                                oVarU2.f7766g = iCustomCaptureResult;
                                break;
                            }
                        }
                        ICustomCaptureResult iCustomCaptureResult2 = iCustomCaptureResult;
                        if (iCustomCaptureResult2 == null) {
                            throw new RuntimeException(V1.A.c(timestamp, "no raw CaptureResult with timestamp "));
                        }
                        p pVar2 = oVarU2.f7788r;
                        boolean z16 = pVar2.f7810G;
                        int width = pVar2.f7812I.getWidth();
                        int height = pVar2.f7812I.getHeight();
                        r.f fVar = rVar3.f7872F;
                        ReprocessData reprocessData = new ReprocessData(arrayList5, strG, iCustomCaptureResult2, z16, width, height, pVar2.f7813J, fVar);
                        reprocessData.setReprocessFunctionType(ReprocessData.REPROCESS_FUNCTION_RAW_MFNR);
                        reprocessData.setFrontMirror(pVar2.f7838g);
                        reprocessData.setTuningImage(arrayList6);
                        reprocessData.setYuvInputSize(pVar2.f7844j.getWidth(), pVar2.f7844j.getHeight());
                        reprocessData.setRawInputSize(oVarU2.f7748R, oVarU2.f7749S);
                        reprocessData.setDataStatusCallback(rVar3.f7870D);
                        try {
                            rVar3.z(timestamp, reprocessData);
                        } catch (Exception e4) {
                            Log.e("PostProcessor", "processRaw: " + e4.getMessage(), e4);
                            fVar.onError(e4.getMessage(), strG);
                        }
                        Log.d("PostProcessor", "processRaw: X", new Object[0]);
                    }
                }
                r.this.A();
            }
        } else {
            j10 = j11;
        }
        this.d.remove(Long.valueOf(j10));
        i(bVar.f29169w);
    }
}
