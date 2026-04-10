package wj;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import vj.u;

/* JADX INFO: loaded from: classes8.dex */
public final class a<T> extends Observable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Observable<u<T>> f29961a;

    /* JADX INFO: renamed from: wj.a$a, reason: collision with other inner class name */
    public static class C0442a<R> implements Observer<u<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Observer<? super R> f29962a;
        public boolean b;

        public C0442a(Observer<? super R> observer) {
            this.f29962a = observer;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.b) {
                return;
            }
            this.f29962a.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th2) {
            if (!this.b) {
                this.f29962a.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th2);
            RxJavaPlugins.onError(assertionError);
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            u uVar = (u) obj;
            boolean zIsSuccessful = uVar.f29770a.isSuccessful();
            Observer<? super R> observer = this.f29962a;
            if (zIsSuccessful) {
                observer.onNext(uVar.b);
                return;
            }
            this.b = true;
            c cVar = new c(uVar);
            try {
                observer.onError(cVar);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                RxJavaPlugins.onError(new CompositeException(cVar, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            this.f29962a.onSubscribe(disposable);
        }
    }

    public a(Observable<u<T>> observable) {
        this.f29961a = observable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.f29961a.subscribe(new C0442a(observer));
    }
}
