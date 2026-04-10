package La;

import A.C0594m2;
import A.C0644w3;
import A3.C0741x1;
import La.c;
import Xb.E;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class d extends c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Ma.b f4904A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Ma.b f4905B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final EGLContext f4906C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Surface f4907D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final ArrayBlockingQueue<h> f4908E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Surface f4909F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final float f4910G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f4911H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public long f4912I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Size f4913J;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f4914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f4915z;

    @JacocoForceIgnore
    public d(MediaFormat mediaFormat, EGLContext eGLContext, long j10, long j11, LinkedBlockingQueue linkedBlockingQueue, ArrayBlockingQueue arrayBlockingQueue) {
        super(mediaFormat, j10, j11, linkedBlockingQueue);
        this.f4910G = Float.POSITIVE_INFINITY;
        float f10 = this.b.getFloat("i-frame-interval");
        long millis = TimeUnit.MICROSECONDS.toMillis(this.f4861c);
        float f11 = f10 * 1000.0f * 2.0f;
        if (millis < f11) {
            throw new IllegalArgumentException("Requested time span is too short: " + millis + " vs. " + f11);
        }
        if (eGLContext == null) {
            throw new IllegalArgumentException("The shared EGLContext must not be null");
        }
        this.f4906C = eGLContext;
        this.f4914y = this.b.getInteger("width");
        this.f4915z = this.b.getInteger("height");
        this.f4908E = arrayBlockingQueue;
        y(this.b);
        this.f4871o = true;
    }

    public final void A() {
        Log.i("CircularVideoEncoder", "createWKRenderThread ", new Object[0]);
        Ma.b bVar = new Ma.b("CircularVideoEncoderWM", this.f4906C, this.f4909F, this.f4914y, this.f4915z, false);
        this.f4905B = bVar;
        bVar.h(this.f4910G);
        this.f4905B.start();
        this.f4905B.l();
    }

    public void B(c.d dVar) {
        try {
            Log.w("CircularVideoEncoder", "doStopPutEos " + dVar, new Object[0]);
            dVar.d();
        } catch (InterruptedException e) {
            Log.d("CircularVideoEncoder", "Failed to putEos: " + e, new Object[0]);
        }
    }

    public final void C(ArrayList arrayList) {
        Log.w("CircularVideoEncoder", C0594m2.i(arrayList, new StringBuilder("putEosAll E ")), new Object[0]);
        arrayList.forEach(new C0741x1(this, 3));
        Log.w("CircularVideoEncoder", "putEosAll X", new Object[0]);
    }

    public final synchronized void D() {
        try {
            Log.d("CircularVideoEncoder", "stopRendering(): E", new Object[0]);
            Ma.b bVar = this.f4904A;
            if (bVar != null) {
                bVar.f();
                this.f4904A = null;
            }
            Ma.b bVar2 = this.f4905B;
            if (bVar2 != null) {
                bVar2.f();
                this.f4905B = null;
            }
            Log.d("CircularVideoEncoder", "stopRendering(): X", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void E(Size size) {
        Log.i("CircularVideoEncoder", C0644w3.j("updateCodecSize E size = ", size), new Object[0]);
        this.f4913J = size;
        Log.i("CircularVideoEncoder", C0644w3.j("updateCodecSize X size = ", size), new Object[0]);
    }

    @Override // La.c
    public synchronized void f() {
        if (this.f4871o) {
            super.f();
            this.f4873q.clear();
            this.f4871o = false;
        }
    }

    @Override // La.c
    @JacocoForceIgnore
    public synchronized void g() {
        try {
            Log.i("CircularVideoEncoder", "start(): E", new Object[0]);
            if (this.f4871o && !this.f4870n) {
                this.f4869m.a();
                if (this.f4867k == null) {
                    y(this.b);
                }
                w();
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.w0() && !C3593b.x0()) {
                    z();
                }
                A();
                this.f4872p = 0L;
                this.f4911H = 0L;
                this.f4912I = 0L;
                this.f4874r = false;
                this.f4875s = false;
                t();
                this.f4870n = true;
                Log.i("CircularVideoEncoder", "start(): X", new Object[0]);
            }
        } finally {
        }
    }

    @Override // La.c
    public synchronized void h() {
        Log.i("CircularVideoEncoder", "doStop(): E", new Object[0]);
        if (this.f4871o && this.f4870n) {
            this.f4870n = false;
            D();
            String str = this.f4860a;
            Log.i(str, "doStop(): E", new Object[0]);
            v();
            Log.i(str, "doStop(): X", new Object[0]);
            Log.i("CircularVideoEncoder", "clear pending snapshot requests: E", new Object[0]);
            ArrayList arrayList = new ArrayList();
            synchronized (this.f4862f) {
                arrayList.addAll(this.f4862f);
                this.f4862f.clear();
            }
            Log.i("CircularVideoEncoder", "cleared " + arrayList.size() + " snapshot requests.", new Object[0]);
            C(arrayList);
            Log.i("CircularVideoEncoder", "clear pending snapshot requests: X", new Object[0]);
            Log.i("CircularVideoEncoder", "doStop(): X", new Object[0]);
        }
    }

    @Override // La.c
    public long j(long j10) {
        long j11 = this.f4911H;
        if (j11 == 0) {
            this.f4911H = j10;
            return 0L;
        }
        long j12 = j10 - j11;
        long j13 = this.f4912I;
        if (j13 < j12) {
            this.f4912I = j12;
            return j12;
        }
        long j14 = j13 + 9643;
        this.f4912I = j14;
        return j14;
    }

    @Override // La.c
    public void u(boolean z4) {
        D();
        super.u(z4);
    }

    public void w() {
        Log.i("CircularVideoEncoder", "configureMediaCodec : E", new Object[0]);
        try {
            MediaCodec mediaCodec = this.f4867k;
            Na.b bVar = this.f4864h;
            bVar.a();
            mediaCodec.setCallback(this, new Handler(bVar.d));
            this.f4867k.configure(this.b, (Surface) null, (MediaCrypto) null, 1);
            this.f4907D = x();
            Surface surface = this.f4909F;
            if (surface != null) {
                this.f4867k.setInputSurface(surface);
            }
            Log.i("CircularVideoEncoder", "configureMediaCodec : X " + E.d(this.f4909F), new Object[0]);
        } catch (IllegalStateException e) {
            Log.w("CircularVideoEncoder", "configure failed due to codec error: " + e, new Object[0]);
        }
    }

    public Surface x() {
        return this.f4867k.createInputSurface();
    }

    public final void y(MediaFormat mediaFormat) {
        Log.i("CircularVideoEncoder", "createMediaCodec : E " + mediaFormat, new Object[0]);
        if (mediaFormat != null) {
            try {
                this.f4867k = MediaCodec.createEncoderByType(mediaFormat.getString(IMediaFormat.KEY_MIME));
            } catch (IOException e) {
                throw new IllegalStateException("Failed to create MediaCodec: " + e);
            }
        }
        Log.i("CircularVideoEncoder", "createMediaCodec : X", new Object[0]);
    }

    public final void z() {
        Log.i("CircularVideoEncoder", "createRenderThread ", new Object[0]);
        Ma.b bVar = new Ma.b("CircularVideoEncoder", this.f4906C, this.f4907D, this.f4914y, this.f4915z, false);
        this.f4904A = bVar;
        bVar.h(this.f4910G);
        this.f4904A.start();
        this.f4904A.l();
    }
}
