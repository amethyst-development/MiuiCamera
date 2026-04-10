package F3;

import A.RunnableC0571i;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.loader.base.StartControl;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import k0.C2825a;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements CompletableOnSubscribe, Observer<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f2698a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CompletableEmitter f2699c;
    public final boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2701g;

    public o(J j10, StartControl startControl, int i10, int i11, boolean z4, boolean z7) {
        this.f2698a = j10;
        this.d = startControl == null || j10 == null || startControl.getTargetMode() != j10.getModuleIndex();
        this.f2700f = i10;
        this.f2701g = i11;
        this.b = z4;
        this.e = z7;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    @JacocoForceIgnore
    public final void onError(@NonNull Throwable th2) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(@NonNull m mVar) {
        this.f2699c.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(@NonNull Disposable disposable) {
    }

    @Override // io.reactivex.CompletableOnSubscribe
    @WorkerThread
    public final void subscribe(@NonNull CompletableEmitter completableEmitter) {
        int iB;
        J j10;
        int i10;
        StringBuilder sb2 = new StringBuilder("mModuleChanged ");
        sb2.append(this.d);
        sb2.append(" LastMode is ");
        J j11 = this.f2698a;
        sb2.append(j11 == null ? "null" : Integer.valueOf(j11.getModuleIndex()));
        Log.d("PreFixCamera2Setup", sb2.toString(), new Object[0]);
        L3.l.g().m("switch_prefix_camera_setup");
        e0.q qVarF = Z.a.f();
        if (this.d) {
            J j12 = this.f2698a;
            if (j12 != null) {
                j12.unRegisterModulePersistProtocol();
                this.f2698a.onRenderEngineDestroy();
            }
            if ((this.b || (i10 = qVarF.f21573r) == 1 || i10 == 9 || i10 == 2) && this.f2698a != null) {
                v.j0();
            }
        }
        J j13 = this.f2698a;
        if (j13 != null && j13.getModuleState().isCreated() && (j10 = this.f2698a) != null) {
            j10.release(false);
        }
        this.f2699c = completableEmitter;
        int i11 = this.f2700f;
        int i12 = this.f2701g;
        synchronized (C2825a.class) {
            iB = C2825a.b(i11, i12, false);
        }
        boolean zJ = C2825a.j(iB, this.f2701g, f.T().f2680a.f2662a, k.c().b);
        StringBuilder sb3 = new StringBuilder("subscribe: mPendingOpenId = ");
        sb3.append(this.f2700f);
        sb3.append(" mPendingOpenModule = ");
        androidx.concurrent.futures.a.h(sb3, this.f2701g, ", actualCameraId: ", iB, ", reusable: ");
        sb3.append(zJ);
        Log.d("PreFixCamera2Setup", sb3.toString(), new Object[0]);
        if (!zJ) {
            N9.f.i(2, Integer.valueOf(k.c().b), Integer.valueOf(this.f2701g), Integer.valueOf(this.f2700f), Integer.valueOf(iB), Boolean.valueOf(this.e), "");
        }
        if (this.f2701g == 204) {
            k.c().f2688c = v.g().h();
        }
        k.c().d(iB, this.f2701g, this, zJ ? new String[]{String.valueOf(iB)} : null);
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0571i(this, 2));
        L3.l.g().c("switch_prefix_camera_setup");
    }
}
