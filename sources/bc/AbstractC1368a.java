package bc;

import A.N2;
import We.s;
import android.os.Looper;
import bc.AbstractC1368a.AbstractC0189a;
import bc.AbstractC1368a.b;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.disposables.Disposables;
import lf.l;

/* JADX INFO: renamed from: bc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1368a<T extends b, U extends AbstractC0189a<T>> extends Observable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<T, Boolean> f11481a;

    /* JADX INFO: renamed from: bc.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0189a<V extends b> extends MainThreadDisposable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Observer<? super V> f11482a;
        public final l<V, Boolean> b;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l<? super V extends bc.a$b, java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        public AbstractC0189a(Observer<? super V> observer, l<? super V, Boolean> lVar) {
            kotlin.jvm.internal.l.f(observer, "observer");
            this.f11482a = observer;
            this.b = lVar;
        }

        public final boolean a(V callbackParams) {
            Observer<? super V> observer = this.f11482a;
            kotlin.jvm.internal.l.f(callbackParams, "callbackParams");
            try {
                if (isDisposed()) {
                    return false;
                }
                l<V, Boolean> lVar = this.b;
                if (lVar != null && !lVar.invoke(callbackParams).booleanValue()) {
                    return false;
                }
                observer.onNext(callbackParams);
                return true;
            } catch (Exception e) {
                observer.onError(e);
                dispose();
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: bc.a$b */
    public interface b {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.l<? super T extends bc.a$b, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1368a(l<? super T, Boolean> lVar) {
        this.f11481a = lVar;
    }

    public abstract U a(Observer<? super T> observer, l<? super T, Boolean> lVar);

    public abstract void b(U u10);

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        kotlin.jvm.internal.l.f(observer, "observer");
        AbstractC0189a abstractC0189aA = a(observer, this.f11481a);
        if (!kotlin.jvm.internal.l.a(Looper.myLooper(), Looper.getMainLooper())) {
            observer.onSubscribe(Disposables.empty());
            observer.onError(new IllegalStateException(N2.g("Expected to be called on the main thread but was ", Thread.currentThread().getName())));
        } else {
            observer.onSubscribe(abstractC0189aA);
            b(abstractC0189aA);
            s sVar = s.f9920a;
        }
    }
}
