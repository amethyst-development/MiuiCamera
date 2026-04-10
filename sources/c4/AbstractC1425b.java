package c4;

import A.W;
import P5.X;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;

/* JADX INFO: renamed from: c4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1425b<T> implements n<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableEmitter<T> f11659a;
    public boolean b;

    @NonNull
    @JacocoForceIgnore
    public static Object b(@NonNull Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException unused) {
            Log.e("newInstanceError", W.c(cls, "Cannot create an instance of "), new Object[0]);
            return null;
        } catch (InstantiationException unused2) {
            Log.e("newInstanceError", W.c(cls, "Cannot create an instance of "), new Object[0]);
            return null;
        }
    }

    @Override // c4.n
    public void a(long j10, long j11) {
    }

    @CallSuper
    public void c() {
        this.b = true;
    }

    public final void d(T t10, boolean z4) {
        ObservableEmitter<T> observableEmitter = this.f11659a;
        if (observableEmitter != null) {
            if (!z4) {
                observableEmitter.onNext(t10);
            }
            this.f11659a.onComplete();
        }
    }

    @JacocoForceIgnore
    public final void e(int i10, String str) {
        if (this.b || this.f11659a.isDisposed()) {
            return;
        }
        ObservableEmitter<T> observableEmitter = this.f11659a;
        c cVar = new c(str);
        cVar.f11660a = i10;
        observableEmitter.onError(cVar);
    }

    public abstract void f(n<T> nVar, T t10);

    public final Observable<T> g(@NonNull Class<T> cls) {
        return Observable.create(new Qc.e(this, cls)).onTerminateDetach();
    }

    public final Observable<T> h(@NonNull T t10) {
        if (t10 != null) {
            return Observable.create(new X(this, t10)).doOnDispose(new C1424a(this, 0)).onTerminateDetach();
        }
        throw new IllegalArgumentException("no null!");
    }
}
