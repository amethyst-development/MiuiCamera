package z8;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z8.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3763c<T> implements ObservableSource<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Observable<T> f30651a;

    public C3763c(Observable<T> observable) {
        this.f30651a = observable;
    }

    @Override // io.reactivex.ObservableSource
    public final void subscribe(Observer<? super T> observer) {
        l.f(observer, "observer");
        this.f30651a.subscribe(observer);
    }
}
