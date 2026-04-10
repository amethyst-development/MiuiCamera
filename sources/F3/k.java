package F3;

import A.N;
import A.N1;
import A3.C0737w0;
import P5.C0996g;
import Xb.F;
import Xb.G;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Handler;
import android.util.LogPrinter;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.J;
import d6.K;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import io.reactivex.observables.ConnectableObservable;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"MissingPermission"})
public final class k implements ObservableOnSubscribe<m> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f2686i = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap<M0.g, Integer> f2688c;
    public ObservableEmitter<m> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConnectableObservable<m> f2689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public N1 f2690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N f2691h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2687a = -1;
    public int b = 160;
    public final CompositeDisposable d = new CompositeDisposable();

    public class a extends Wb.d<k> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Wb.d
        public final k a() {
            return new k();
        }
    }

    public static k c() {
        return f2686i.b();
    }

    public final void a() {
        Log.d("Camera2OpenManager", "abandonCameraResultObservable: E", new Object[0]);
        ObservableEmitter<m> observableEmitter = this.e;
        if (observableEmitter != null && !observableEmitter.isDisposed()) {
            Log.d("Camera2OpenManager", "abandonCameraResultObservable: fire", new Object[0]);
            this.e.onNext(new m(225, null));
            this.e.onComplete();
            this.e = null;
        }
        Log.d("Camera2OpenManager", "abandonCameraResultObservable: X", new Object[0]);
    }

    public final void b(m mVar) {
        CameraSchedulers.assertCameraSetupThread();
        Log.d("Camera2OpenManager", "fire: result = " + mVar + ", requested cid = " + this.f2687a, new Object[0]);
        ObservableEmitter<m> observableEmitter = this.e;
        if (observableEmitter == null || observableEmitter.isDisposed()) {
            Log.d("Camera2OpenManager", "fire: skipped: " + this.e, new Object[0]);
        } else {
            Log.d("Camera2OpenManager", "fire: emitted", new Object[0]);
            this.e.onNext(mVar);
            this.e.onComplete();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i10, int i11, Observer<m> observer, String[] strArr) {
        String strValueOf;
        final String strValueOf2;
        final boolean z4;
        int i12 = 0;
        CameraSchedulers.assertCameraSetupThread();
        f.T().g0(i10);
        L3.l.g().f4746n = i10;
        StringBuilder sb2 = new StringBuilder("openCamera: cid: ");
        androidx.concurrent.futures.a.h(sb2, this.f2687a, " -> ", i10, ", mid: ");
        androidx.concurrent.futures.a.h(sb2, this.b, " -> ", i11, ", exclusions: ");
        sb2.append(strArr == null ? "null" : Arrays.asList(strArr));
        LogK.i("Camera2OpenManager", sb2.toString());
        if (this.f2687a != i10 || this.b != i11) {
            this.f2687a = i10;
            this.b = i11;
            a();
        }
        CompositeDisposable compositeDisposable = this.d;
        compositeDisposable.clear();
        Log.d("Camera2OpenManager", "removeCameraCallables", new Object[0]);
        ca.d.d().f11754a.removeMessages(1);
        ca.d.b(strArr);
        Log.d("Camera2OpenManager", "subscribeCameraResultObservable: E", new Object[0]);
        ObservableEmitter<m> observableEmitter = this.e;
        if (observableEmitter == null || observableEmitter.isDisposed()) {
            ConnectableObservable<m> connectableObservablePublish = Observable.create(this).timeout(((Long) T3.a.impl().map(new C0737w0(3)).orElse(0L)).longValue() + WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).onErrorResumeNext(new i()).observeOn(CameraSchedulers.sCameraSetupScheduler).publish();
            this.f2689f = connectableObservablePublish;
            connectableObservablePublish.subscribe(observer);
            compositeDisposable.add(this.f2689f.connect());
        } else {
            this.f2689f.subscribe(observer);
        }
        Log.d("Camera2OpenManager", "subscribeCameraResultObservable: X", new Object[0]);
        if (i11 != 204) {
            if (i11 == 226) {
                b(new m(224, null));
                return;
            } else {
                compositeDisposable.add(new Ab.a(String.valueOf(i10), strArr, false).subscribe(new h(this, i12)));
                return;
            }
        }
        ConcurrentHashMap<M0.g, Integer> concurrentHashMap = this.f2688c;
        Log.d("Camera2OpenManager", "dual video openCamera: " + concurrentHashMap.toString(), new Object[0]);
        boolean z7 = C3593b.f29847h;
        boolean zV1 = C3593b.C0436b.f29857a.e.v1();
        M0.g gVar = M0.g.SUB_SOURCE;
        M0.g gVar2 = M0.g.MAIN_SOURCE;
        if (zV1) {
            strValueOf = String.valueOf(concurrentHashMap.get(gVar2));
            strValueOf2 = String.valueOf(concurrentHashMap.get(gVar));
        } else {
            strValueOf = String.valueOf(concurrentHashMap.get(gVar));
            strValueOf2 = String.valueOf(concurrentHashMap.get(gVar2));
        }
        C0996g c0996gP = f.T().P();
        if (c0996gP == null) {
            z4 = false;
        } else {
            if (c0996gP.f7169P == null) {
                J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21059k1;
                if (c0996gP.B0(j10.b())) {
                    Boolean bool = (Boolean) K.g(c0996gP.d, j10, K.f20871a);
                    c0996gP.f7169P = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996gP.f7169P = Boolean.FALSE;
                }
            }
            if (c0996gP.f7169P.booleanValue()) {
                z4 = true;
            }
        }
        if (concurrentHashMap.size() == 2) {
            final String[] strArr2 = {strValueOf, strValueOf2};
            compositeDisposable.add(new Ab.a(strValueOf, strArr2, z4).flatMap(new Function() { // from class: F3.j
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    m mVar = (m) obj;
                    if (mVar.b != 224) {
                        return Single.just(mVar);
                    }
                    return new Ab.a(strValueOf2, strArr2, z4);
                }
            }).subscribe(new h(this, i12)));
        } else if (concurrentHashMap.size() == 1) {
            compositeDisposable.add(new Ab.a(String.valueOf(i10), strArr, false).subscribe(new h(this, i12)));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(N1 n12) {
        Object objA;
        CameraSchedulers.assertCameraSetupThread();
        this.f2690g = n12;
        this.f2687a = -1;
        this.d.clear();
        this.f2689f = null;
        ca.d.d().f11754a.removeMessages(1);
        a();
        Log.d("Camera2OpenManager", "E: releaseAllCamerasAndWait", new Object[0]);
        da.f fVar = new da.f(null, null);
        Handler handler = ca.d.d().f11754a;
        if (C3594c.b && !handler.getLooper().getQueue().isPolling()) {
            Log.d("CameraService", "CameraService is being stuck...", new Object[0]);
            handler.getLooper().dump(new LogPrinter(3, "CAM_CameraService"), "CameraService");
        }
        ca.c cVar = new ca.c(fVar, 0);
        if (handler.getLooper().getThread() == Thread.currentThread()) {
            try {
                objA = fVar.a();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            G.a aVar = new G.a();
            G.a aVar2 = new G.a();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            handler.post(new F(aVar, cVar, aVar2, countDownLatch));
            boolean z4 = false;
            while (true) {
                try {
                    countDownLatch.await();
                    break;
                } catch (InterruptedException unused) {
                    z4 = true;
                }
            }
            if (z4) {
                Thread.currentThread().interrupt();
            }
            if (aVar2.f10115a != 0) {
                RuntimeException runtimeException = new RuntimeException((Throwable) aVar2.f10115a);
                StackTraceElement[] stackTrace = ((Exception) aVar2.f10115a).getStackTrace();
                StackTraceElement[] stackTrace2 = runtimeException.getStackTrace();
                StackTraceElement[] stackTraceElementArr = new StackTraceElement[stackTrace.length + stackTrace2.length];
                System.arraycopy(stackTrace, 0, stackTraceElementArr, 0, stackTrace.length);
                System.arraycopy(stackTrace2, 0, stackTraceElementArr, stackTrace.length, stackTrace2.length);
                runtimeException.setStackTrace(stackTraceElementArr);
                throw runtimeException;
            }
            objA = aVar.f10115a;
        }
        Log.d("Camera2OpenManager", "X: releaseAllCamerasAndWait", new Object[0]);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(@NonNull ObservableEmitter<m> observableEmitter) throws Exception {
        this.e = observableEmitter;
    }
}
