package io.reactivex.internal.fuseable;

import io.reactivex.FlowableSubscriber;

/* JADX INFO: loaded from: classes6.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.FlowableSubscriber, tj.c
    /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, tj.c
    /* synthetic */ void onError(Throwable th2);

    @Override // io.reactivex.FlowableSubscriber, tj.c
    /* synthetic */ void onNext(Object obj);

    boolean tryOnNext(T t10);
}
