package v3;

import V3.InterfaceC1064d;
import V3.O0;
import V3.c1;
import b0.C1293d0;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import l2.C2863a;
import l5.C2883c;
import w7.C3593b;

/* JADX INFO: renamed from: v3.H, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3456H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Camera2Module> f28939a;
    public Disposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3454F f28940c;
    public boolean d;
    public final e6.y e;

    public C3456H(Camera2Module camera2Module, e6.y yVar) {
        this.f28939a = new WeakReference<>(camera2Module);
        this.e = yVar;
    }

    public final void a() {
        b();
        if (!Z.a.i().f21932B) {
            c1.impl().ifPresent(new C2863a(5));
        }
        Camera2Module camera2Module = this.f28939a.get();
        if (camera2Module == null) {
            return;
        }
        e6.y yVar = this.e;
        if (yVar != null && yVar.b > 0) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.o1()) {
                camera2Module.playCameraSound(0);
            }
        }
        InterfaceC1064d.impl().ifPresent(new C2883c(6));
        camera2Module.lockScreenOrientation(false);
    }

    public final void b() {
        WeakReference<Camera2Module> weakReference = this.f28939a;
        if (weakReference.get() == null) {
            return;
        }
        e6.y yVar = ((C1293d0) Z.a.a().v(C1293d0.class)).f11281n;
        if (yVar != null) {
            yVar.f21653f = false;
        }
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
            this.b = null;
        }
        if (!this.d) {
            Log.d("UltraPixelManager", "SuperNight: force trigger shutter animation, sound and post saving", new Object[0]);
        }
        if (weakReference.get() == null) {
            return;
        }
        e6.y yVar2 = ((C1293d0) Z.a.a().v(C1293d0.class)).f11281n;
        if (yVar2 != null) {
            yVar2.f21653f = false;
        }
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
        }
    }

    public final boolean c() {
        Disposable disposable = this.b;
        return disposable == null || disposable.isDisposed();
    }

    public final void d() {
        Camera2Module camera2Module = this.f28939a.get();
        if (camera2Module == null) {
            return;
        }
        camera2Module.getCameraManager();
        this.d = false;
        C3454F c3454f = this.f28940c;
        e6.y yVar = this.e;
        if (c3454f == null) {
            this.f28940c = new C3454F(camera2Module, yVar);
        }
        e6.y yVar2 = ((C1293d0) Z.a.a().v(C1293d0.class)).f11281n;
        if (yVar2 != null) {
            yVar2.f21653f = true;
        }
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.ga();
            o0A.vg();
        }
        this.b = Observable.just(50, Integer.valueOf(yVar.b), Integer.valueOf(yVar.b + yVar.f21652c)).flatMap(new C3455G()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(this.f28940c);
    }
}
