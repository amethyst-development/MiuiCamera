package wj;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import vj.u;

/* JADX INFO: loaded from: classes8.dex */
public final class e<T> extends Observable<d<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Observable<u<T>> f29965a;

    public static class a<R> implements Observer<u<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Observer<? super d<R>> f29966a;

        public a(Observer<? super d<R>> observer) {
            this.f29966a = observer;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.f29966a.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th2) {
            Observer<? super d<R>> observer = this.f29966a;
            try {
                if (th2 == null) {
                    throw new NullPointerException("error == null");
                }
                observer.onNext(new d());
                observer.onComplete();
            } catch (Throwable th3) {
                try {
                    observer.onError(th3);
                } catch (Throwable th4) {
                    Exceptions.throwIfFatal(th4);
                    RxJavaPlugins.onError(new CompositeException(th3, th4));
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            if (((u) obj) == null) {
                throw new NullPointerException("response == null");
            }
            this.f29966a.onNext(new d());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            this.f29966a.onSubscribe(disposable);
        }
    }

    public e(Observable<u<T>> observable) {
        this.f29965a = observable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super d<T>> observer) {
        this.f29965a.subscribe(new a(observer));
    }
}
