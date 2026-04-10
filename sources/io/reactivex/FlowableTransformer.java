package io.reactivex;

import io.reactivex.annotations.NonNull;
import tj.b;

/* JADX INFO: loaded from: classes6.dex */
public interface FlowableTransformer<Upstream, Downstream> {
    @NonNull
    b<Downstream> apply(@NonNull Flowable<Upstream> flowable);
}
