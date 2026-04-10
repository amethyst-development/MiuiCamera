package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.module.loader.base.StartControl;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28a;
    public final /* synthetic */ Camera b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29c;

    public /* synthetic */ F0(Camera camera, int i10, int i11) {
        this.f28a = i11;
        this.b = camera;
        this.f29c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        switch (this.f28a) {
            case 0:
                Camera camera = this.b;
                int i11 = this.f29c;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.Dj();
                if (camera.Zi()) {
                    camera.Si().f18266i.release(false);
                }
                Completable.create(new F3.n(camera, i11, 2, camera.f11988k0, camera.getIntent())).subscribe();
                E3.g gVar = new E3.g(i11);
                Single singleJust = Single.just(new E3.l(224, camera.Si().f18266i));
                Scheduler scheduler = CameraSchedulers.sCameraSetupScheduler;
                Single map = singleJust.observeOn(scheduler).map(new W0(camera, 0));
                camera.f12122r1.d = camera.Si().f18266i;
                Single singleObserveOn = Single.create(camera.f12122r1).subscribeOn(scheduler).observeOn(scheduler);
                Log.d(camera.f12097W0, "resumeCurrentMode: CameraSetupDisposable: E", new Object[0]);
                camera.l1 = map.zipWith(singleObserveOn, new C0559f2(camera, i10)).map(new X0(camera, i10)).map(gVar).onTerminateDetach().observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0569h2(camera, 0), new C0574i2(camera, 0));
                break;
            default:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                Camera camera2 = this.b;
                camera2.getClass();
                camera2.ac(StartControl.create(this.f29c).setViewConfigType(1).setNeedBlurAnimation(false));
                break;
        }
    }
}
