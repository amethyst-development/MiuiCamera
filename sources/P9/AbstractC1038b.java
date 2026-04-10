package P9;

import A.C0644w3;
import A.Q;
import P9.l;
import P9.r;
import V0.c;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ImageReaderHelper;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.TaskSession;
import ia.C2767a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import l0.C2862b;
import o0.C3074b;
import v9.b;

/* JADX INFO: renamed from: P9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1038b extends l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Object f7676A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LongSparseArray<v9.i> f7677B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicInteger f7678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HandlerThread f7679s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Handler f7680t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TaskSession f7681u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v9.j f7682v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ImageReader f7683w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ImageReader f7684x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ImageReader f7685y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ImageReader f7686z;

    public AbstractC1038b(r.e eVar, BufferFormat bufferFormat) {
        super(eVar, bufferFormat);
        this.f7678r = new AtomicInteger(0);
        this.f7676A = new Object();
        this.f7677B = new LongSparseArray<>();
        this.f7679s = new HandlerThread("ReaderThread" + this.f7715l);
        Log.i("BaseImageProcessor", "create ImageProcessor " + this.f7715l, new Object[0]);
    }

    public static void E(Image image, r.e eVar) {
        if (image != null) {
            image.close();
            if (eVar != null) {
                eVar.d(image);
            }
            ImagePool.getInstance().releaseImage(image);
        }
    }

    @JacocoForceIgnore
    public final void A(long j10, boolean z4) {
        TaskSession taskSession;
        synchronized (this.f7676A) {
            try {
                if (z4) {
                    v9.j jVar = this.f7682v;
                    taskSession = jVar != null ? jVar.f29246a : null;
                } else {
                    taskSession = this.f7681u;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (taskSession != null) {
            if (j10 > 0) {
                taskSession.quickFinish(j10);
            } else {
                taskSession.flushCurrentTask();
            }
        }
    }

    public final void B(long j10) {
        Log.d("BaseImageProcessor", "onProcessImageDone: E", new Object[0]);
        this.f7678r.getAndDecrement();
        G();
        synchronized (this.f7717n) {
            try {
                Log.i("BaseImageProcessor", "onProcessImageDone: timestamp = " + j10, new Object[0]);
                this.f7677B.remove(j10);
                int size = this.f7718o.size();
                if (size > 0 && !k()) {
                    Log.v("BaseImageProcessor", "onProcessImageDone: taskSize = " + size);
                    H();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("BaseImageProcessor", "onProcessImageDone: X", new Object[0]);
    }

    public abstract void C(v9.h hVar);

    public final void D(b.a aVar) {
        if (aVar != null) {
            Log.i("BaseImageProcessor", "releaseCaptureDataBean: " + aVar, new Object[0]);
            E(aVar.d, this.f7713j);
            E(aVar.e, this.f7713j);
            E(aVar.f29175g, this.f7713j);
        }
    }

    public final void F(v9.i iVar) {
        ArrayList arrayList;
        if (iVar == null || (arrayList = iVar.f29245c) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((v9.h) it.next()).f29240a.iterator();
            while (it2.hasNext()) {
                D((b.a) it2.next());
            }
        }
    }

    public final void G() {
        Log.d("BaseImageProcessor", "E: sendCheckTimeoutTaskMessage", new Object[0]);
        synchronized (this.f7710g) {
            try {
                if (this.f7712i == null || n()) {
                    Log.w("BaseImageProcessor", "sendCheckTimeoutTaskMessage: worker thread is dead", new Object[0]);
                } else {
                    this.f7712i.removeMessages(3);
                    this.f7712i.sendEmptyMessageDelayed(3, C2797b.f22994j ? 40000L : 30000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("BaseImageProcessor", "X: sendCheckTimeoutTaskMessage", new Object[0]);
    }

    public final void H() {
        Log.d("BaseImageProcessor", "E: sendProcessImageMessage", new Object[0]);
        synchronized (this.f7710g) {
            try {
                if (this.f7712i == null || n()) {
                    HandlerThread handlerThread = this.f7711h;
                    Log.e("BaseImageProcessor", "sendProcessImageMessage: failed. " + (handlerThread == null ? "WorkThread" : handlerThread.getName()) + " has died!", new Object[0]);
                } else {
                    Message messageObtainMessage = this.f7712i.obtainMessage();
                    messageObtainMessage.what = 1;
                    this.f7712i.sendMessage(messageObtainMessage);
                    LogC.v("BaseImageProcessor", "sendProcessImageMessage", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("BaseImageProcessor", "X: sendProcessImageMessage", new Object[0]);
    }

    public final void I(@NonNull TaskSession taskSession) {
        int size;
        synchronized (this.f7676A) {
            Log.i("BaseImageProcessor", "setTaskSession: " + taskSession, new Object[0]);
            this.f7681u = taskSession;
        }
        HandlerThread handlerThread = this.f7711h;
        if (handlerThread == null || !handlerThread.isAlive()) {
            Log.e("BaseImageProcessor", "setTaskSession: worker thread has died", new Object[0]);
            return;
        }
        synchronized (this.f7717n) {
            size = this.f7718o.size();
        }
        if (size > 0) {
            H();
        }
    }

    public final void J() {
        Log.i("BaseImageProcessor", "startWork: E", new Object[0]);
        this.f7711h.start();
        Log.d("ImageProcessor", "E: init WorkerHandler", new Object[0]);
        synchronized (this.f7710g) {
            this.f7712i = new l.a(this.f7711h.getLooper(), this);
        }
        Log.d("ImageProcessor", "X: init WorkerHandler", new Object[0]);
        t(1);
        HandlerThread handlerThread = this.f7679s;
        handlerThread.start();
        this.f7680t = new Handler(handlerThread.getLooper());
        Locale locale = Locale.ENGLISH;
        Log.i("BaseImageProcessor", Q.e("startWork: X. ", this.f7711h.getName(), " started"), new Object[0]);
    }

    @Override // P9.l
    @JacocoForceIgnore
    public final void a(long j10) {
        boolean z4;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f7717n) {
            try {
                z4 = false;
                for (int size = this.f7677B.size() - 1; size >= 0; size--) {
                    v9.i iVarValueAt = this.f7677B.valueAt(size);
                    if (j10 - iVarValueAt.b > (C2797b.f22994j ? 40000L : 30000L)) {
                        arrayList.add(iVarValueAt);
                        this.f7677B.removeAt(size);
                        Log.e("BaseImageProcessor", "task %d is timeout. cost: %dms", Long.valueOf(iVarValueAt.f29244a), Long.valueOf(j10 - iVarValueAt.b));
                        z4 = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            z((v9.i) it.next(), "engine timeout");
        }
        if (z4) {
            C2767a.b();
            H();
        }
    }

    @Override // P9.l
    @JacocoIgnore(ignore = false, key = "isSuperNightHidlNeedYuv2AlgoEngine", type = 0)
    public final ArrayList c(BufferFormat bufferFormat) {
        ArrayList arrayList = new ArrayList();
        ImageReader imageReaderNewInstance = ImageReader.newInstance(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight(), bufferFormat.getBufferFormat(), this.e);
        this.f7686z = imageReaderNewInstance;
        ImageReaderHelper.setImageReaderNameDepends(imageReaderNewInstance, ImageReaderHelper.ImageReaderType.EFFECT, true);
        this.f7686z.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: P9.a
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                AbstractC1038b abstractC1038b = this.f7675a;
                abstractC1038b.getClass();
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                long timestamp = imageAcquireNextImage.getTimestamp();
                LogK.i("BaseImageProcessor", "onImageAvailable: effectImage2 received: " + timestamp);
                Image imageK = r9.e.k(ImagePool.getInstance(), imageAcquireNextImage, 2, true);
                imageAcquireNextImage.close();
                abstractC1038b.d(new v9.c(imageK, 0, r9.e.j(), c.a.f8872a.a()));
                abstractC1038b.B(timestamp);
            }
        }, this.f7680t);
        arrayList.add(new OutputConfiguration(0, this.f7686z.getSurface()));
        return arrayList;
    }

    @Override // P9.l
    public final int e(@NonNull v9.h hVar) {
        int size;
        Log.d("BaseImageProcessor", "dispatchTask: E. processor: " + this, new Object[0]);
        synchronized (this.f7717n) {
            this.f7718o.add(hVar);
            size = this.f7718o.size();
        }
        this.f7709f = false;
        synchronized (this.f7676A) {
            try {
                if (this.f7681u == null) {
                    Log.w("BaseImageProcessor", "dispatchTask: task session has died", new Object[0]);
                    return -1;
                }
                if (!k()) {
                    Log.i("BaseImageProcessor", C0644w3.i("dispatchTask: send image to engine. taskNum = ", size), new Object[0]);
                    H();
                } else if (!hVar.e || hVar.b) {
                    Log.d("BaseImageProcessor", C0644w3.i("dispatchTask: skip. taskNum = ", size), new Object[0]);
                } else {
                    Log.i("BaseImageProcessor", C0644w3.i("dispatchTask: send partial to busy engine. taskNum = ", size), new Object[0]);
                    H();
                }
                Log.d("BaseImageProcessor", "dispatchTask: X", new Object[0]);
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // P9.l
    @JacocoForceIgnore
    public final void f(long j10) {
        Log.i("BaseImageProcessor", V1.A.c(j10, "flushTaskSession: E, ts: "), new Object[0]);
        A(j10, false);
        A(j10, true);
        Log.i("BaseImageProcessor", "flushTaskSession: X", new Object[0]);
    }

    @Override // P9.l
    public final TaskSession i() {
        TaskSession taskSession;
        synchronized (this.f7676A) {
            Log.i("BaseImageProcessor", "getTaskSession: " + this.f7681u, new Object[0]);
            taskSession = this.f7681u;
        }
        return taskSession;
    }

    @Override // P9.l
    @JacocoIgnore(ignore = false, key = "isSuperNightHidlNeedYuv2AlgoEngine", type = 0)
    public final v9.j j() {
        v9.j jVar;
        synchronized (this.f7676A) {
            Log.i("BaseImageProcessor", "getTaskSession2: " + this.f7682v, new Object[0]);
            jVar = this.f7682v;
        }
        return jVar;
    }

    @Override // P9.l
    public final boolean k() {
        return this.f7678r.get() >= this.f7707a;
    }

    @Override // P9.l
    public final boolean o(int i10) {
        int size;
        synchronized (this.f7717n) {
            size = this.f7718o.size();
        }
        if (this.f7709f) {
            size++;
        }
        int i11 = this.f7678r.get();
        if (i11 + size + i10 <= this.f7707a) {
            return false;
        }
        Log.d("BaseImageProcessor", "slow down. processingTaskNum = %d, pendingTaskNum = %d, inFlightTaskNum = %d", Integer.valueOf(i11), Integer.valueOf(size), Integer.valueOf(i10));
        return true;
    }

    @Override // P9.l
    @JacocoForceIgnore
    public final ArrayList p() {
        Log.i("BaseImageProcessor", "onTaskSessionDied: E. processor = " + this, new Object[0]);
        v();
        synchronized (this.f7676A) {
            this.f7681u = null;
            this.f7682v = null;
        }
        ArrayList arrayList = new ArrayList(this.f7677B.size());
        synchronized (this.f7717n) {
            try {
                for (int size = this.f7677B.size() - 1; size >= 0; size += -1) {
                    v9.i iVarValueAt = this.f7677B.valueAt(size);
                    this.f7677B.removeAt(size);
                    arrayList.add(Long.valueOf(iVarValueAt.f29244a));
                    F(iVarValueAt);
                    this.f7678r.getAndDecrement();
                    Log.d("BaseImageProcessor", "onTaskSessionDied: remove in flight task " + iVarValueAt.f29244a, new Object[0]);
                }
                Iterator<v9.h> it = this.f7718o.iterator();
                while (it.hasNext()) {
                    v9.h next = it.next();
                    if (next.b) {
                        arrayList.add(Long.valueOf(next.f29241c));
                    }
                    Iterator it2 = next.f29240a.iterator();
                    while (it2.hasNext()) {
                        D((b.a) it2.next());
                    }
                    it.remove();
                    Log.d("BaseImageProcessor", "onTaskSessionDied: remove pending task " + next.f29241c, new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.i("BaseImageProcessor", "onTaskSessionDied: X", new Object[0]);
        return arrayList;
    }

    @Override // P9.l
    @JacocoForceIgnore
    public final boolean q(long j10) {
        v9.i iVarValueAt;
        synchronized (this.f7717n) {
            try {
                int iIndexOfKey = this.f7677B.indexOfKey(j10);
                if (iIndexOfKey > -1) {
                    iVarValueAt = this.f7677B.valueAt(iIndexOfKey);
                    this.f7677B.removeAt(iIndexOfKey);
                } else {
                    iVarValueAt = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (iVarValueAt == null) {
            return false;
        }
        Log.d("BaseImageProcessor", "onTaskSessionError: processor = " + this, new Object[0]);
        z(iVarValueAt, "engine error");
        return true;
    }

    @Override // P9.l
    @JacocoForceIgnore
    public final void r(long j10) {
        Message messageObtainMessage;
        Log.d("BaseImageProcessor", V1.A.c(j10, "E: postFlushTaskSession, ts: "), new Object[0]);
        synchronized (this.f7710g) {
            try {
                if (this.f7712i == null || n()) {
                    HandlerThread handlerThread = this.f7711h;
                    Log.e("BaseImageProcessor", "postFlushTaskSession: failed. " + (handlerThread == null ? "WorkThread" : handlerThread.getName()) + " has died!", new Object[0]);
                } else {
                    if (j10 > 0) {
                        messageObtainMessage = this.f7712i.obtainMessage(5);
                        messageObtainMessage.obj = Long.valueOf(j10);
                    } else {
                        this.f7712i.obtainMessage(4);
                        messageObtainMessage = null;
                    }
                    this.f7712i.sendMessage(messageObtainMessage);
                    LogC.v("BaseImageProcessor", "postFlushTaskSession", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("BaseImageProcessor", "X: postFlushTaskSession", new Object[0]);
    }

    @Override // P9.l
    public final void s() {
        v9.h hVarPoll;
        synchronized (this.f7676A) {
            try {
                if (this.f7681u == null) {
                    Log.w("BaseImageProcessor", "processImage: task session has died", new Object[0]);
                    return;
                }
                synchronized (this.f7717n) {
                    hVarPoll = this.f7718o.poll();
                }
                if (hVarPoll != null) {
                    LogC.v("BaseImageProcessor", "processImage: timestamp = " + hVarPoll.f29241c, new Object[0]);
                    if (C2797b.f22959B) {
                        Log.d("BaseImageProcessor", "mockProcessImage: skip image processor", new Object[0]);
                        ArrayList arrayList = hVarPoll.f29240a;
                        if (arrayList.size() == 0) {
                            Log.w("BaseImageProcessor", "mockProcessImage: dataBeans is empty!", new Object[0]);
                            return;
                        }
                        if (hVarPoll.b) {
                            this.f7678r.getAndIncrement();
                        }
                        b.a aVar = (b.a) arrayList.get(0);
                        for (int i10 = 1; i10 < arrayList.size(); i10++) {
                            D((b.a) arrayList.get(i10));
                        }
                        Image image = aVar.d;
                        long timestamp = image.getTimestamp();
                        Image imageK = r9.e.k(ImagePool.getInstance(), image, 2, true);
                        D(aVar);
                        d(new v9.c(imageK, 0, r9.e.j(), c.a.f8872a.a()));
                        B(timestamp);
                        return;
                    }
                    Log.d("BaseImageProcessor", "onPreProcessImage: E", new Object[0]);
                    synchronized (this.f7717n) {
                        try {
                            long j10 = hVarPoll.f29241c;
                            if (hVarPoll.b) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Log.i("BaseImageProcessor", "onPreProcessImage: timestamp=%d, startTime=%d", Long.valueOf(j10), Long.valueOf(jCurrentTimeMillis));
                                v9.i iVar = new v9.i();
                                iVar.f29244a = j10;
                                iVar.b = jCurrentTimeMillis;
                                ArrayList arrayList2 = new ArrayList();
                                iVar.f29245c = arrayList2;
                                arrayList2.add(hVarPoll);
                                this.f7677B.put(j10, iVar);
                            } else {
                                v9.i iVar2 = this.f7677B.get(j10);
                                if (iVar2 != null) {
                                    iVar2.f29245c.add(hVarPoll);
                                    Log.i("BaseImageProcessor", "onPreProcessImage: timestamp=%d, taskDataNum=%d", Long.valueOf(j10), Integer.valueOf(iVar2.f29245c.size()));
                                } else {
                                    Log.e("BaseImageProcessor", "onPreProcessImage: no record found with timestamp " + j10, new Object[0]);
                                }
                            }
                        } finally {
                        }
                    }
                    if (hVarPoll.b) {
                        G();
                    }
                    Log.d("BaseImageProcessor", "onPreProcessImage: X", new Object[0]);
                    C(hVarPoll);
                }
            } finally {
            }
        }
    }

    @Override // P9.l
    @JacocoIgnore(ignore = false, key = "isSuperNightHidlNeedYuv2AlgoEngine", type = 0)
    public final void u(@NonNull v9.j jVar) {
        int size;
        synchronized (this.f7676A) {
            Log.i("BaseImageProcessor", "setTaskSession2: " + jVar, new Object[0]);
            this.f7682v = jVar;
        }
        HandlerThread handlerThread = this.f7711h;
        if (handlerThread == null || !handlerThread.isAlive()) {
            Log.e("BaseImageProcessor", "setTaskSession2: worker thread has died", new Object[0]);
            return;
        }
        synchronized (this.f7717n) {
            size = this.f7718o.size();
        }
        if (size > 0) {
            H();
        }
    }

    @Override // P9.l
    public final void v() {
        TaskSession taskSession;
        TaskSession taskSession2;
        Log.i("BaseImageProcessor", "stopWork: E. processor: " + this, new Object[0]);
        super.v();
        if (this.f7714k != null) {
            this.f7714k = null;
        }
        synchronized (this.f7676A) {
            taskSession = this.f7681u;
            this.f7681u = null;
        }
        if (taskSession != null) {
            taskSession.close();
        }
        synchronized (this.f7676A) {
            v9.j jVar = this.f7682v;
            taskSession2 = jVar != null ? jVar.f29246a : null;
            this.f7682v = null;
        }
        if (taskSession2 != null) {
            taskSession2.close();
        }
        this.f7714k = null;
        this.f7713j = null;
        ImageReader imageReader = this.f7683w;
        if (imageReader != null) {
            imageReader.close();
            this.f7683w = null;
        }
        ImageReader imageReader2 = this.f7684x;
        if (imageReader2 != null) {
            imageReader2.close();
            this.f7684x = null;
        }
        ImageReader imageReader3 = this.f7685y;
        if (imageReader3 != null) {
            imageReader3.close();
            this.f7685y = null;
        }
        ImageReader imageReader4 = this.f7686z;
        if (imageReader4 != null) {
            imageReader4.close();
            this.f7686z = null;
        }
        if (this.f7679s != null) {
            Log.d("BaseImageProcessor", "E: mImageReaderThread", new Object[0]);
            this.f7679s.quitSafely();
            Log.d("BaseImageProcessor", "X: mImageReaderThread", new Object[0]);
        }
        Handler handler = this.f7680t;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f7680t = null;
        }
        Log.i("BaseImageProcessor", "stopWork: X", new Object[0]);
    }

    @Override // P9.l
    public final boolean x() {
        if (n()) {
            Log.w("BaseImageProcessor", "tryToReuse: failed! processor: " + this, new Object[0]);
            return false;
        }
        synchronized (this.f7676A) {
            try {
                if (this.f7681u == null) {
                    Log.w("BaseImageProcessor", String.format(Locale.ENGLISH, "tryToReuse: failed. TaskSession is null! processor: %s", this), new Object[0]);
                    return false;
                }
                Log.i("BaseImageProcessor", "tryToReuse: state = %d, processor: %s", Integer.valueOf(h()), this);
                t(1);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z(@NonNull v9.i iVar, @NonNull String str) {
        long j10;
        o oVarU;
        Log.d("BaseImageProcessor", "clearAbnormalInFlightTask: E. timestamp = " + iVar.f29244a, new Object[0]);
        F(iVar);
        this.f7678r.getAndDecrement();
        r.e eVar = this.f7713j;
        if (eVar != null && (oVarU = r.this.u((j10 = iVar.f29244a))) != null) {
            r.e eVar2 = this.f7713j;
            eVar2.getClass();
            Locale locale = Locale.ENGLISH;
            Log.w("PostProcessor", "onImageProcessFailed: timestamp=" + j10 + ", reason=" + str, new Object[0]);
            r.this.y(j10);
            C3074b c3074bB = C2862b.b();
            String str2 = oVarU.f7786q;
            int iB = r9.d.b();
            c3074bB.getClass();
            C3074b.C(iB, str2, str);
        }
        Log.d("BaseImageProcessor", "clearAbnormalInFlightTask: X", new Object[0]);
    }
}
