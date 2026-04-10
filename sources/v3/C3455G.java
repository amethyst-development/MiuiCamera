package v3;

import androidx.annotation.NonNull;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: v3.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3455G implements Function<Integer, ObservableSource<Integer>> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // io.reactivex.functions.Function
    public final ObservableSource<Integer> apply(@NonNull Integer num) throws Exception {
        return Observable.just(num).delaySubscription(r3.intValue(), TimeUnit.MILLISECONDS);
    }
}
