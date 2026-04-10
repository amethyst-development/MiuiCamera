package A;

import A3.C0740x0;
import S3.g;
import com.android.camera.AutoLockManager;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.dialog.HibernationFragment;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: renamed from: A.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0572i0 implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f316a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0572i0(Object obj, int i10) {
        this.f316a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        Camera camera;
        int i10 = this.f316a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                AutoLockManager autoLockManager = (AutoLockManager) obj;
                if (autoLockManager.f12062c || (camera = autoLockManager.e) == null) {
                    return;
                }
                Log.d(camera.f12097W0, "onHibernate", new Object[0]);
                if (camera.isDestroyed()) {
                    AutoLockManager.a().c();
                    return;
                }
                camera.f12015y0.post(new C0(0));
                HibernationFragment hibernationFragment = new HibernationFragment();
                hibernationFragment.setStyle(2, R.style.h4v);
                camera.getSupportFragmentManager().beginTransaction().add(hibernationFragment, "Hibernation").commitAllowingStateLoss();
                J2 j2B = camera.B();
                synchronized (j2B.f82x) {
                    try {
                        if (j2B.f60E == 0) {
                            j2B.f60E = 14;
                            synchronized (j2B.f82x) {
                                try {
                                    Iterator it = j2B.f59D.iterator();
                                    while (it.hasNext()) {
                                        ((Be.n) it.next()).z();
                                    }
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                g.a.f8386a.d(V3.U0.class).ifPresent(new A(2));
                Scheduler scheduler = CameraSchedulers.sCameraSetupScheduler;
                com.android.camera.module.J j10 = camera.Si().f18266i;
                Camera.k kVar = new Camera.k();
                kVar.f12140a = new WeakReference<>(j10);
                Bg.l.u(scheduler, kVar);
                return;
            default:
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) obj;
                fragmentLiveMasterReview.getClass();
                Rc.a.impl().ifPresent(new C0740x0(fragmentLiveMasterReview, 8));
                return;
        }
    }
}
