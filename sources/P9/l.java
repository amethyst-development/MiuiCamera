package P9;

import A.C0644w3;
import A.M;
import A.N2;
import A.O;
import P9.r;
import android.media.Image;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Size;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.gl.texture.CameraNativeTool;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import r9.C3232c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7709f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HandlerThread f7711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f7712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public r.e f7713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f7714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f7716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f7717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final LinkedList<v9.h> f7718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f7719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7720q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7707a = 10;
    public final AtomicInteger b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f7708c = new AtomicInteger(0);
    public final AtomicInteger d = new AtomicInteger(0);
    public int e = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f7710g = new Object();

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<l> f7721a;

        public a(@NonNull Looper looper, @NonNull AbstractC1038b abstractC1038b) {
            super(looper);
            this.f7721a = new WeakReference<>(abstractC1038b);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z4;
            int i10 = message.what;
            WeakReference<l> weakReference = this.f7721a;
            if (i10 == 1) {
                if (weakReference.get() != null) {
                    weakReference.get().s();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    if (weakReference.get() != null) {
                        weakReference.get().a(System.currentTimeMillis());
                        return;
                    }
                    return;
                } else if (i10 == 4) {
                    if (weakReference.get() != null) {
                        weakReference.get().f(0L);
                        return;
                    }
                    return;
                } else if (i10 != 5) {
                    Log.w("ImageProcessor", "handleMessage: unknown message: " + message.what, new Object[0]);
                    return;
                } else {
                    long jLongValue = ((Long) message.obj).longValue();
                    if (weakReference.get() != null) {
                        weakReference.get().f(jLongValue);
                        return;
                    }
                    return;
                }
            }
            if (weakReference.get() != null) {
                l lVar = weakReference.get();
                v9.c cVar = (v9.c) message.obj;
                lVar.getClass();
                Image image = cVar.f29188a;
                long timestamp = image.getTimestamp();
                r.e eVar = lVar.f7713j;
                int i11 = cVar.b;
                if (eVar != null) {
                    o oVarU = r.this.u(timestamp);
                    if (oVarU == null || !(i11 == 0 || 1 == i11)) {
                        if (oVarU == null) {
                            Log.w("ImageProcessor", V1.A.c(timestamp, "doFilter: no task data found for image "), new Object[0]);
                        }
                        z4 = true;
                    } else {
                        boolean z7 = C3232c.b(oVarU.f7732A) || C3232c.c(oVarU.f7732A);
                        if (C2797b.f22960C || z7) {
                            Log.d("ImageProcessor", "prop skip render", new Object[0]);
                        } else {
                            Log.i("ImageProcessor", "doFilter: " + timestamp + "/" + i11, new Object[0]);
                            lVar.f7714k.a(oVarU, image, i11, cVar.f29189c != CameraNativeTool.isNv21(image.getHardwareBuffer()), cVar.d);
                        }
                        z4 = !z7;
                    }
                    lVar.f7713j.c(image, i11, true);
                } else {
                    Log.w("ImageProcessor", V1.A.c(timestamp, "doFilter: release pool image "), new Object[0]);
                    image.close();
                    ImagePool.getInstance().releaseImage(image);
                    z4 = true;
                }
                if (!C2797b.f22959B && z4) {
                    if (i11 == 0) {
                        lVar.b.getAndDecrement();
                    } else if (i11 == 1) {
                        lVar.f7708c.getAndDecrement();
                    } else if (i11 != 2) {
                        Log.e("ImageProcessor", C0644w3.i("invalid target: ", i11), new Object[0]);
                    } else {
                        lVar.d.getAndDecrement();
                    }
                }
                lVar.y();
            }
        }
    }

    public l(r.e eVar, BufferFormat bufferFormat) {
        new ConditionVariable();
        this.f7717n = new Object();
        this.f7718o = new LinkedList<>();
        this.f7719p = new Object();
        this.f7720q = 0;
        Log.i("ImageProcessor", "init: E", new Object[0]);
        this.f7713j = eVar;
        this.f7716m = bufferFormat.getGraphDescriptor().getOperationModeID() == 32770;
        Locale locale = Locale.ENGLISH;
        String strC = O.c(M.h("_", g(), "_", bufferFormat.getBufferWidth(), "x"), bufferFormat.getBufferHeight(), hashCode(), "_");
        this.f7715l = strC;
        this.f7711h = new HandlerThread(N2.g("WorkerThread", strC));
        i iVar = new i();
        this.f7714k = iVar;
        iVar.f7706a = new Size(bufferFormat.getBufferWidth(), bufferFormat.getBufferHeight());
        Log.i("ImageProcessor", "init: X", new Object[0]);
    }

    public static boolean m(Image image) {
        if (image != null) {
            try {
                image.getCropRect();
                return true;
            } catch (IllegalArgumentException | IllegalStateException e) {
                Log.e("ImageProcessor", e.getMessage(), e);
            }
        }
        return false;
    }

    public void a(long j10) {
    }

    public abstract ArrayList b(BufferFormat bufferFormat);

    public abstract ArrayList c(BufferFormat bufferFormat);

    public final void d(@NonNull v9.c cVar) {
        Log.d("ImageProcessor", "E: dispatchFilterTask", new Object[0]);
        synchronized (this.f7710g) {
            try {
                if (this.f7712i == null || n()) {
                    HandlerThread handlerThread = this.f7711h;
                    Log.e("ImageProcessor", "dispatchFilterTask: failed. " + (handlerThread == null ? "WorkThread" : handlerThread.getName()) + " has died!", new Object[0]);
                } else {
                    Message messageObtainMessage = this.f7712i.obtainMessage();
                    messageObtainMessage.what = 2;
                    messageObtainMessage.obj = cVar;
                    this.f7712i.sendMessage(messageObtainMessage);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("ImageProcessor", "X: dispatchFilterTask", new Object[0]);
    }

    public abstract int e(@NonNull v9.h hVar);

    public void f(long j10) {
    }

    public abstract String g();

    public final int h() {
        int i10;
        synchronized (this.f7719p) {
            i10 = this.f7720q;
        }
        return i10;
    }

    @JacocoForceIgnore
    public TaskSession i() {
        return null;
    }

    public v9.j j() {
        return null;
    }

    public boolean k() {
        return false;
    }

    public abstract boolean l();

    public final boolean n() {
        return 3 == h();
    }

    public boolean o(int i10) {
        return false;
    }

    @JacocoForceIgnore
    public ArrayList p() {
        return new ArrayList(0);
    }

    public boolean q(long j10) {
        return false;
    }

    public void r(long j10) {
    }

    public abstract void s();

    public final void t(int i10) {
        synchronized (this.f7719p) {
            this.f7720q = i10;
        }
    }

    public void u(@NonNull v9.j jVar) {
    }

    @CallSuper
    public void v() {
        t(3);
        this.f7711h.quitSafely();
        Log.d("ImageProcessor", "stopWork: E. release WorkerHandler", new Object[0]);
        synchronized (this.f7710g) {
            try {
                a aVar = this.f7712i;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                    this.f7712i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.d("ImageProcessor", "stopWork: X. release WorkerHandler", new Object[0]);
    }

    public final void w() {
        Log.i("ImageProcessor", "stopWorkWhenIdle: state = " + h(), new Object[0]);
        if (n()) {
            return;
        }
        t(2);
        y();
    }

    @JacocoForceIgnore
    public boolean x() {
        if (!n()) {
            Log.i("ImageProcessor", "tryToReuse: state = %d, processor: %s", Integer.valueOf(h()), this);
            t(1);
            return true;
        }
        Log.w("ImageProcessor", "tryToReuse: failed! processor: " + this, new Object[0]);
        return false;
    }

    public final void y() {
        Log.i("ImageProcessor", "tryToStopWork: state = " + h(), new Object[0]);
        if (2 == h() && l()) {
            v();
        }
    }
}
