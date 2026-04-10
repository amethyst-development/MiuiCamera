package A;

import Xb.C1116f;
import android.media.SoundPool;
import com.android.camera.Camera;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f142a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ R0(Camera camera, int i10) {
        this.f142a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f142a) {
            case 0:
                Camera camera = this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                if (!C1116f.j(camera.Zb().f10117a) && !C1116f.t(camera.Zb().f10117a)) {
                    C0624s3 c0624s3A = C0624s3.a();
                    c0624s3A.getClass();
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.y() != c0624s3A.f394i) {
                        Arrays.fill(c0624s3A.f389a, -1);
                        Disposable disposable = c0624s3A.f391f;
                        if (disposable != null && !disposable.isDisposed()) {
                            c0624s3A.f391f.dispose();
                            c0624s3A.f391f = null;
                        }
                        Disposable disposable2 = c0624s3A.f392g;
                        if (disposable2 != null && !disposable2.isDisposed()) {
                            c0624s3A.f392g.dispose();
                            c0624s3A.f392g = null;
                        }
                        SoundPool soundPool = c0624s3A.b;
                        if (soundPool != null) {
                            soundPool.release();
                            c0624s3A.b = null;
                            C0624s3.f388s = null;
                        }
                        SoundPool soundPool2 = c0624s3A.f390c;
                        if (soundPool2 != null) {
                            soundPool2.release();
                            c0624s3A.f390c = null;
                        }
                    }
                    break;
                }
                break;
            default:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                Camera camera2 = this.b;
                camera2.Si().c().ifPresent(new K0(camera2, 0));
                break;
        }
    }
}
