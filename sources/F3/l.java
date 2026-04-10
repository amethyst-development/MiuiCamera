package F3;

import A.B2;
import A.M;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.Camera;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.L;
import io.reactivex.Observer;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import k0.C2825a;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements SingleOnSubscribe<m>, Observer<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2692a;
    public SingleEmitter<m> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f2693c;
    public J d;

    public l(Camera camera) {
        this.f2692a = new WeakReference(camera);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Log.d("Camera2OpenOnSubScribe", "onComplete", new Object[0]);
    }

    @Override // io.reactivex.Observer
    @JacocoForceIgnore
    public final void onError(@NonNull Throwable th2) {
        WeakReference weakReference = this.f2692a;
        if (weakReference.get() == null) {
            Log.d("Camera2OpenOnSubScribe", "onError -> mSurfaceStateListener is null", new Object[0]);
            return;
        }
        Log.d("Camera2OpenOnSubScribe", "onError: hasSurface = " + ((E3.k) weakReference.get()).ud(), new Object[0]);
        m mVar = new m(228, null);
        this.f2693c = mVar;
        SingleEmitter<m> singleEmitter = this.b;
        if (singleEmitter != null) {
            singleEmitter.onSuccess(mVar);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(@NonNull m mVar) {
        boolean zUd;
        SingleEmitter<m> singleEmitter;
        m mVar2 = mVar;
        this.f2693c = mVar2;
        boolean zD = L.d();
        E3.k kVar = (E3.k) this.f2692a.get();
        if (kVar == null) {
            Log.d("Camera2OpenOnSubScribe", "isPreviewSurfacePrepared SurfaceStateListener is null", new Object[0]);
            zUd = false;
        } else {
            zUd = kVar.ud();
        }
        Log.d("Camera2OpenOnSubScribe", M.f("onNext: hasSurface = ", ", isCapture = ", zUd, zD), new Object[0]);
        if ((zD || zUd) && (singleEmitter = this.b) != null) {
            singleEmitter.onSuccess(mVar2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(@NonNull Disposable disposable) {
        Log.d("Camera2OpenOnSubScribe", "onSubscribe", new Object[0]);
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(@NonNull SingleEmitter<m> singleEmitter) throws Exception {
        int iB;
        L3.l.g().m("A3:switch_camera_2_open");
        String[] strArr = null;
        this.f2693c = null;
        this.b = singleEmitter;
        e0.q qVarF = Z.a.f();
        int iZ = qVarF.z();
        int iB2 = qVarF.B(qVarF.f21573r);
        synchronized (C2825a.class) {
            iB = C2825a.b(iZ, iB2, false);
        }
        Log.d("Camera2OpenOnSubScribe", B2.e(iZ, iB, "subscribe: request to open bogusCameraId=", ", actualCameraId="), new Object[0]);
        J j10 = this.d;
        if (j10 != null) {
            j10.setActualCameraId(iB);
        }
        String[] strArr2 = {String.valueOf(iB)};
        if (iB2 == 204) {
            ConcurrentHashMap<M0.g, Integer> concurrentHashMapH = v.g().h();
            k.c().f2688c = concurrentHashMapH;
            String strValueOf = String.valueOf(concurrentHashMapH.get(M0.g.MAIN_SOURCE));
            String strValueOf2 = String.valueOf(concurrentHashMapH.get(M0.g.SUB_SOURCE));
            boolean z4 = false;
            boolean z7 = false;
            for (HandlerThreadC1434a.C0197a c0197a : ca.d.c().b()) {
                if (c0197a.f11750g.equals(strValueOf)) {
                    z4 = (c0197a.e == null || c0197a.f11747a || c0197a.b || c0197a.f11748c) ? false : true;
                } else if (c0197a.f11750g.equals(strValueOf2)) {
                    z7 = (c0197a.e == null || c0197a.f11747a || c0197a.b || c0197a.f11748c) ? false : true;
                }
            }
            if (z4 && z7) {
                strArr = new String[]{strValueOf, strValueOf2};
            }
            Log.d("Camera2OpenOnSubScribe", "check exclusions for dual video: ids: " + concurrentHashMapH + ", main opened: " + z4 + ", sub opened: " + z7 + ", exclusions：" + Arrays.toString(strArr), new Object[0]);
            strArr2 = strArr;
        }
        k.c().d(iB, iB2, this, strArr2);
        L3.l.g().c("A3:switch_camera_2_open");
    }
}
