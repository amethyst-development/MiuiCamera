package L0;

import A.N0;
import A.RunnableC0616r0;
import A3.C0693i0;
import L0.X;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import f6.C2341f;
import io.reactivex.CompletableEmitter;
import java.util.Optional;

/* JADX INFO: renamed from: L0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0910b implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0.g f4562a;
    public C2341f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SurfaceTexture f4563c;
    public Surface d;
    public Size e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f4564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public X.a f4565g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4567i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CompletableEmitter f4569k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4566h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4568j = false;

    public C0910b(M0.g gVar, Handler handler, CompletableEmitter completableEmitter) {
        this.f4562a = gVar;
        this.f4564f = handler;
        this.f4569k = completableEmitter;
        e();
    }

    @Override // L0.Y
    public final M0.g a() {
        return this.f4562a;
    }

    @Override // L0.Y
    public final Surface b() {
        return this.d;
    }

    @Override // L0.Y
    public final void c(Size size) {
        Size size2 = this.e;
        if (size2 != null) {
            if (size2.equals(size)) {
                return;
            }
            this.e = size;
            this.f4563c.setDefaultBufferSize(size.getWidth(), size.getHeight());
            return;
        }
        this.e = size;
        if (this.f4563c == null) {
            this.f4563c = new SurfaceTexture(0);
        }
        this.f4563c.setDefaultBufferSize(this.e.getWidth(), this.e.getHeight());
        this.d = new Surface(this.f4563c);
        this.f4563c.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: L0.a
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
                C0910b c0910b = this.f4560a;
                if (!c0910b.f4568j) {
                    if (c0910b.f4566h > 0) {
                        Log.d("RenderSource", "frame skipped: ", new Object[0]);
                        c0910b.f4566h--;
                    } else {
                        Log.d("RenderSource", "subFrameReady", new Object[0]);
                        c0910b.f4568j = true;
                        Optional.ofNullable(c0910b.f4565g).ifPresent(new C0693i0(c0910b, 4));
                    }
                }
                c0910b.f4567i = true;
                Optional.ofNullable(c0910b.f4565g).ifPresent(new N0(c0910b, 6));
            }
        }, this.f4564f);
    }

    @Override // L0.Y
    public final C2341f d() {
        return this.b;
    }

    @Override // L0.Y
    public final void e() {
        this.f4566h = 0;
        this.f4567i = false;
        this.f4568j = this.f4562a == M0.g.REMOTE_SOURCE;
    }

    @Override // L0.Y
    public final boolean f() {
        return this.f4568j;
    }

    @Override // L0.Y
    public final void g() {
        if (this.b != null) {
            return;
        }
        Log.d("RenderSource", "attachToGL: ", new Object[0]);
        int[] iArr = new int[1];
        Ge.i.d(36197, iArr);
        C2341f c2341f = new C2341f(iArr[0]);
        this.b = c2341f;
        int width = this.e.getWidth();
        int height = this.e.getHeight();
        c2341f.f22005c = width;
        c2341f.d = height;
        this.f4563c.detachFromGLContext();
        this.f4563c.attachToGLContext(this.b.b());
        CompletableEmitter completableEmitter = this.f4569k;
        if (completableEmitter == null || completableEmitter.isDisposed()) {
            this.f4569k = null;
        } else {
            this.f4569k.onComplete();
        }
    }

    @Override // L0.Y
    @JacocoForceIgnore
    public final void h() {
        this.f4568j = true;
    }

    @Override // L0.Y
    @JacocoForceIgnore
    public final boolean i() {
        return this.f4567i;
    }

    @Override // L0.Y
    public final void j() {
        this.f4563c.updateTexImage();
    }

    @Override // L0.Y
    public final void release() {
        if (this.f4563c == null) {
            return;
        }
        this.f4568j = false;
        this.f4564f = null;
        this.f4565g = null;
        Bg.l.v(CameraSchedulers.sCameraWorkScheduler, new RunnableC0616r0(this, 5), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        C2341f c2341f = this.b;
        if (c2341f != null) {
            c2341f.h();
            this.b = null;
        }
    }
}
