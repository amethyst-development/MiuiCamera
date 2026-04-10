package com.android.camera.data.observeable;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnLifecycleEvent;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import io.reactivex.subjects.PublishSubject;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class RxData<T> {
    public Serializable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12829c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublishSubject f12828a = PublishSubject.create();

    public static class DataObservable<T> extends Observable<T> implements LifecycleObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Observable<T> f12830a;
        public final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b<T> f12831c;

        @SuppressLint({"ClassSimpleName"})
        public DataObservable(Observable<T> observable, a aVar) {
            this.f12830a = observable;
            this.b = aVar;
            LifecycleOwner lifecycleOwner = aVar.f12832a;
            if (lifecycleOwner != null) {
                boolean z4 = lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED;
                LifecycleOwner lifecycleOwner2 = aVar.f12832a;
                if (z4) {
                    Log.d("RxLiveData", "DataObservable skip:".concat(lifecycleOwner2.getClass().getSimpleName()), new Object[0]);
                } else {
                    Log.d("RxLiveData", "DataObservable add:".concat(lifecycleOwner2.getClass().getSimpleName()), new Object[0]);
                    lifecycleOwner2.getLifecycle().addObserver(this);
                }
            }
        }

        @SuppressLint({"ClassSimpleName"})
        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onLifecycleDestroy() {
            b<T> bVar = this.f12831c;
            if (bVar != null && !bVar.isDisposed()) {
                this.f12831c.dispose();
            }
            a aVar = this.b;
            LifecycleOwner lifecycleOwner = aVar.f12832a;
            if (lifecycleOwner != null) {
                Log.d("RxLiveData", "removeObserver: ".concat(lifecycleOwner.getClass().getSimpleName()), new Object[0]);
                aVar.f12832a.getLifecycle().removeObserver(this);
            }
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super T> observer) {
            b<T> bVar;
            b<T> bVar2 = new b<>(observer);
            this.f12831c = bVar2;
            this.f12830a.subscribe(bVar2);
            LifecycleOwner lifecycleOwner = this.b.f12832a;
            Lifecycle.State state = Lifecycle.State.DESTROYED;
            if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() != state || (bVar = this.f12831c) == null || bVar.isDisposed()) {
                return;
            }
            this.f12831c.dispose();
        }
    }

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LifecycleOwner f12832a;
        public final C0202a b = new C0202a();

        /* JADX INFO: renamed from: com.android.camera.data.observeable.RxData$a$a, reason: collision with other inner class name */
        public class C0202a implements Predicate<T> {
            public C0202a() {
            }

            @Override // io.reactivex.functions.Predicate
            public final boolean test(T t10) {
                LifecycleOwner lifecycleOwner = a.this.f12832a;
                return lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED;
            }
        }

        public a(LifecycleOwner lifecycleOwner) {
            this.f12832a = lifecycleOwner;
        }
    }

    public static class b<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<Disposable> f12834a = new AtomicReference<>();
        public final Observer<? super T> b;

        public b(Observer<? super T> observer) {
            this.b = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.dispose(this.f12834a);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.f12834a.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.b.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th2) {
            this.b.onError(th2);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t10) {
            this.b.onNext(t10);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(@NonNull Disposable disposable) {
            EndConsumerHelper.setOnce(this.f12834a, disposable, (Class<?>) b.class);
            this.b.onSubscribe(disposable);
        }
    }

    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Serializable f12835a;

        public c(Serializable serializable) {
            this.f12835a = serializable;
        }
    }

    public RxData(Serializable serializable) {
        this.b = serializable;
    }

    public final DataObservable<c<T>> a(LifecycleOwner lifecycleOwner) {
        a aVar = new a(lifecycleOwner);
        return (DataObservable) this.f12828a.startWith(new c(this.b)).filter(aVar.b).to(new com.android.camera.data.observeable.c(aVar));
    }

    public final void b(Serializable serializable) {
        synchronized (this.f12829c) {
            this.b = serializable;
            this.f12828a.onNext(new c(serializable));
        }
    }

    public final void c(Integer num) {
        synchronized (this.f12829c) {
            this.b = num;
        }
    }
}
