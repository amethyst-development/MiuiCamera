package io.reactivex;

import io.reactivex.annotations.NonNull;
import tj.c;
import tj.d;

/* JADX INFO: loaded from: classes6.dex */
public interface FlowableSubscriber<T> extends c<T> {
    @Override // tj.c
    /* synthetic */ void onComplete();

    @Override // tj.c
    /* synthetic */ void onError(Throwable th2);

    @Override // tj.c
    /* synthetic */ void onNext(Object obj);

    @Override // tj.c
    void onSubscribe(@NonNull d dVar);
}
