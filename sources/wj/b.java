package wj;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import vj.m;
import vj.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b<T> extends Observable<u<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f29963a;

    public static final class a implements Disposable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final vj.b<?> f29964a;
        public volatile boolean b;

        public a(vj.b<?> bVar) {
            this.f29964a = bVar;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.b = true;
            this.f29964a.cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.b;
        }
    }

    public b(m mVar) {
        this.f29963a = mVar;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super u<T>> observer) {
        vj.b bVarClone = this.f29963a.clone();
        a aVar = new a(bVarClone);
        observer.onSubscribe(aVar);
        if (aVar.b) {
            return;
        }
        boolean z4 = false;
        try {
            u<T> uVarExecute = ((m) bVarClone).execute();
            if (!aVar.b) {
                observer.onNext(uVarExecute);
            }
            if (aVar.b) {
                return;
            }
            try {
                observer.onComplete();
            } catch (Throwable th2) {
                th = th2;
                z4 = true;
                Exceptions.throwIfFatal(th);
                if (z4) {
                    RxJavaPlugins.onError(th);
                    return;
                }
                if (aVar.b) {
                    return;
                }
                try {
                    observer.onError(th);
                } catch (Throwable th3) {
                    Exceptions.throwIfFatal(th3);
                    RxJavaPlugins.onError(new CompositeException(th, th3));
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
