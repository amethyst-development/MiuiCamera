package v3;

import A.C0597n0;
import A.RunnableC0615q3;
import A3.U;
import P5.AbstractC0984a;
import S3.g;
import V3.V;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.lang.ref.WeakReference;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: renamed from: v3.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3449A implements AbstractC0984a.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f28929a;
    public int b = -1;

    public C3449A(Camera2Module camera2Module) {
        this.f28929a = new WeakReference<>(camera2Module);
    }

    @Override // P5.AbstractC0984a.l
    public final void a(final int i10, final int i11) {
        final J j10 = this.f28929a.get();
        if (j10 == null || j10.getModuleState().isPaused()) {
            return;
        }
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: v3.y
            @Override // java.lang.Runnable
            public final void run() {
                final C3449A c3449a = this.f29084a;
                c3449a.getClass();
                Optional optionalD = g.a.f8386a.d(V.class);
                final J j11 = j10;
                final int i12 = i11;
                final int i13 = i10;
                optionalD.ifPresent(new Consumer() { // from class: v3.z
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        V v2 = (V) obj;
                        C3449A c3449a2 = c3449a;
                        c3449a2.getClass();
                        v2.Y7(i13);
                        if (v2.hg()) {
                            j11.getCameraManager().N().d(true);
                            Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).filter(new C3.C(6)).map(new U(18)).ifPresent(new N0.f(c3449a2, i12, 4));
                        }
                    }
                });
            }
        });
    }

    @Override // P5.AbstractC0984a.l
    public final void b() {
        J j10 = this.f28929a.get();
        if (j10 == null) {
            return;
        }
        j10.getCameraManager().N().d(false);
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0615q3(13, this, j10));
    }
}
