package io.reactivex;

import io.reactivex.annotations.NonNull;
import tj.c;

/* JADX INFO: loaded from: classes6.dex */
public interface FlowableOperator<Downstream, Upstream> {
    @NonNull
    c<? super Upstream> apply(@NonNull c<? super Downstream> cVar) throws Exception;
}
