package z8;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z8.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3765e implements Function<Observable<Throwable>, ObservableSource<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30662a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30663c;

    public C3765e(int i10, long j10) {
        this.f30662a = i10;
        this.b = j10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // io.reactivex.functions.Function
    public final ObservableSource<?> apply(Observable<Throwable> observable) {
        Observable<Throwable> t10 = observable;
        l.f(t10, "t");
        ObservableSource observableSourceFlatMap = t10.flatMap(new G3.b(this, 4));
        l.e(observableSourceFlatMap, "t.flatMap {\n            …<Throwable>(it)\n        }");
        return observableSourceFlatMap;
    }
}
