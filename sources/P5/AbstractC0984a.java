package P5;

import A.G2;
import B.b;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.os.Handler;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.C1556t;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.loader.camera2.FocusTask;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import io.reactivex.Completable;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import v9.C3497a;
import x3.C3619e;
import x9.C3627b;

/* JADX INFO: renamed from: P5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0984a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final CopyOnWriteArrayList f6949q = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6950a;
    public G2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f6951c;
    public j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G3.a f6952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference<f> f6953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<l> f6954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<k> f6955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l4.j f6956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3497a f6957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<c> f6958l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C1556t f6961o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference<h> f6962p;
    public final Object d = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f6959m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f6960n = false;

    /* JADX INFO: renamed from: P5.a$a, reason: collision with other inner class name */
    public interface InterfaceC0086a {
        void a(long j10);

        void b(byte[] bArr, int i10, int i11, boolean z4, C3497a c3497a);

        void c(Bitmap bitmap, int i10, int i11, boolean z4);
    }

    /* JADX INFO: renamed from: P5.a$b */
    public interface b {
        void a(long j10, int i10, int i11, String str, C3497a c3497a);
    }

    /* JADX INFO: renamed from: P5.a$c */
    public interface c {
        void onPreviewMetaDataUpdate(CaptureResult captureResult);
    }

    /* JADX INFO: renamed from: P5.a$d */
    public interface d {
        void onPreviewSessionClosed(CameraCaptureSession cameraCaptureSession);

        void onPreviewSessionFailed(CameraCaptureSession cameraCaptureSession);

        void onPreviewSessionSuccess(CameraCaptureSession cameraCaptureSession);
    }

    /* JADX INFO: renamed from: P5.a$e */
    public interface e {
        void a(J[] jArr, C3619e c3619e, Rect rect);

        boolean b();
    }

    /* JADX INFO: renamed from: P5.a$f */
    public interface f {
        void onFocusStateChanged(FocusTask focusTask);
    }

    /* JADX INFO: renamed from: P5.a$g */
    public interface g {
        void a(boolean z4);

        boolean b();

        boolean c(int i10);

        void d(boolean z4);

        void onHdrSceneChanged(boolean z4);
    }

    /* JADX INFO: renamed from: P5.a$h */
    public interface h {
        boolean H();

        boolean m();
    }

    /* JADX INFO: renamed from: P5.a$i */
    @JacocoForceIgnore
    public interface i {
        default void onAllHalFrameReceived() {
        }

        default void onButtonStatusFocused(C3497a c3497a) {
        }

        default void onCaptureCompleted(boolean z4) {
        }

        default void onCaptureProgress(W0 w02, CaptureResult captureResult) {
        }

        @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
        default void onCaptureShutter(W0 w02) {
        }

        default P9.o onCaptureStart(P9.o oVar, N n5) {
            return oVar;
        }

        default void onFlashReady() {
        }

        default void onMtkNotifyNextCaptureReady() {
        }

        default void onPictureTaken(byte[] bArr, CaptureResult captureResult) {
        }

        default void onPictureTakenFinished(boolean z4, long j10, int i10) {
        }

        default boolean onPictureTakenImageConsumed(Image image, TotalCaptureResult totalCaptureResult) {
            return false;
        }

        default void onSprdNotifyNextCaptureReady() {
        }
    }

    /* JADX INFO: renamed from: P5.a$j */
    public interface j {
        boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10);
    }

    /* JADX INFO: renamed from: P5.a$k */
    public interface k {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: P5.a$l */
    public interface l {
        void a(int i10, int i11);

        void b();
    }

    public AbstractC0984a(int i10) {
        this.f6950a = i10;
    }

    public abstract CaptureResult A();

    public abstract void A0(int i10, int i11);

    public abstract CaptureRequest.Builder B();

    public abstract void B0(long j10);

    public abstract int C();

    public abstract void C0(int i10);

    public abstract int[] D();

    public final void D0(f fVar) {
        synchronized (this.d) {
            this.f6953g = new WeakReference<>(fVar);
        }
    }

    public abstract v9.d E();

    public abstract void E0(Integer num);

    public abstract C0996g F();

    public abstract void F0(Integer num);

    public abstract int G();

    public abstract void G0(Integer num);

    public abstract int H();

    public abstract void H0(String str, Integer num);

    public final l I() {
        l lVar;
        synchronized (this.d) {
            try {
                WeakReference<l> weakReference = this.f6954h;
                lVar = weakReference != null ? weakReference.get() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    public abstract void I0(int i10);

    public abstract a1 J();

    public final void J0(c cVar) {
        synchronized (this.d) {
            this.f6958l = new WeakReference<>(cVar);
        }
    }

    public abstract float K();

    public abstract void K0(int i10, int i11);

    public abstract void L();

    public abstract void L0(boolean z4);

    public abstract boolean M();

    public abstract void M0(int i10);

    public abstract boolean N(boolean z4);

    public abstract void N0(int i10);

    public abstract boolean O();

    public abstract void O0(Size size);

    public abstract boolean P();

    public final void P0(l lVar) {
        synchronized (this.d) {
            this.f6954h = new WeakReference<>(lVar);
        }
    }

    public abstract boolean Q();

    public abstract void Q0(a1 a1Var);

    public abstract boolean R();

    public abstract void R0(boolean z4);

    public abstract boolean S(long j10);

    public abstract void S0(int i10);

    public abstract boolean T();

    public abstract void T0(boolean z4);

    public abstract boolean U();

    public abstract void U0(int i10, Rect rect);

    public abstract boolean V(int i10, Integer num);

    public abstract void V0(Rect rect, int i10, byte b4);

    public abstract boolean W();

    public abstract void W0(FocusTask focusTask, int i10);

    public abstract boolean X();

    public abstract void X0();

    public abstract boolean Y(long j10);

    public abstract void Y0(@NonNull Surface surface, @NonNull Surface surface2, int i10, Range range, d dVar);

    public abstract boolean Z();

    public abstract void Z0();

    public abstract void a(int i10);

    public abstract boolean a0();

    public abstract void a1(Surface surface, Ka.q qVar, Handler handler);

    public abstract void b(int i10);

    public abstract void b0(boolean z4);

    public abstract void b1(j jVar, G3.a aVar);

    public abstract void c(boolean z4);

    public final void c0(int i10) {
        G2 g2 = this.b;
        if (g2 != null) {
            if (i10 == 5) {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: camera service error");
            } else if (i10 == 4) {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: camera device error");
            } else if (i10 == 3) {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: camera disabled");
            } else if (i10 == 2) {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: max camera in use");
            } else if (i10 == 1) {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: camera in use");
            } else {
                LogK.e("CameraDeviceCallbackImpl", "onCameraError: other error 0x" + Integer.toHexString(i10));
            }
            com.android.camera.module.K k10 = g2.f41a.get();
            if (k10 == null) {
                Log.d("CameraDeviceCallbackImpl", "mActivity has been collected.", new Object[0]);
                return;
            }
            com.android.camera.module.J jX0 = k10.x0();
            if (jX0 == null || !jX0.getModuleState().isCreated()) {
                return;
            }
            String str = B.b.e;
            b.C0005b.f1035a.a(5, p().q(), jX0.getModuleIndex(), System.currentTimeMillis());
            jX0.onCameraError(i10);
        }
    }

    public abstract void c1(Surface surface, int i10, int i11, Surface surface2, Surface surface3, int i12, boolean z4, Camera2Module camera2Module);

    public abstract void d(int i10);

    public abstract void d0();

    public abstract void d1(Surface surface, int i10, Surface surface2, int i11, boolean z4, d dVar);

    public abstract void e();

    public abstract void e0();

    public abstract void e1();

    public abstract void f(int i10, @NonNull i iVar, @NonNull l4.j jVar);

    public abstract void f0(C0996g c0996g);

    public abstract void f1(@NonNull Surface surface, @NonNull Surface surface2, boolean z4, int i10, d dVar);

    public abstract void g(int i10, boolean z4, @NonNull i iVar, @NonNull l4.j jVar);

    public abstract void g0();

    public abstract void g1(boolean z4);

    public abstract void h(com.android.camera.module.video.q qVar);

    public abstract void h0();

    public abstract int h1(int i10, Rect rect);

    public abstract void i();

    public abstract void i0(int i10);

    public abstract void i1(Surface surface, int i10, DualVideoModuleBase dualVideoModuleBase);

    public abstract void j();

    public abstract void j0();

    public abstract void j1();

    public abstract int k();

    public abstract void k0();

    public abstract void k1();

    public abstract CopyOnWriteArrayList l();

    public abstract void l0();

    public abstract void l1(boolean z4);

    public final C3497a m() {
        C3497a c3497a;
        synchronized (this.d) {
            c3497a = this.f6957k;
        }
        return c3497a;
    }

    public abstract void m0();

    public abstract void m1();

    public abstract b n();

    public abstract void n0(int i10);

    public abstract Completable n1(boolean z4);

    public abstract C3627b o();

    public abstract void o0(Surface surface);

    public abstract void o1(@NonNull i iVar, l4.j jVar, C3497a c3497a);

    public abstract C0996g p();

    public abstract void p0();

    public abstract void p1(@NonNull i iVar);

    public abstract CameraCaptureSession q();

    public abstract int q0();

    public abstract void q1(String str);

    public abstract G r();

    public abstract void r0();

    public abstract void r1();

    public abstract H s();

    public abstract void s0(boolean z4);

    public abstract boolean s1(Surface surface);

    public abstract Float t();

    public abstract int t0(int i10);

    public abstract void t1();

    @NonNull
    public final String toString() {
        return super.toString() + " - cid: " + this.f6950a;
    }

    public final f u() {
        f fVar;
        synchronized (this.d) {
            try {
                WeakReference<f> weakReference = this.f6953g;
                fVar = weakReference != null ? weakReference.get() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public abstract void u0(int i10);

    public abstract boolean u1(C0996g c0996g);

    public abstract int v();

    public abstract void v0(Size size);

    public abstract int w();

    public abstract void w0(boolean z4);

    public abstract int x();

    public final void x0(C3497a c3497a) {
        synchronized (this.d) {
            this.f6957k = c3497a;
        }
    }

    public final i y() {
        i iVar;
        synchronized (this.d) {
            iVar = this.f6951c;
        }
        return iVar;
    }

    public abstract void y0(C1556t c1556t);

    public int z() {
        return 0;
    }

    public abstract void z0(G g2);
}
