package io.reactivex.internal.fuseable;

import tj.d;

/* JADX INFO: loaded from: classes6.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, d {
    @Override // tj.d
    /* synthetic */ void cancel();

    @Override // tj.d
    /* synthetic */ void request(long j10);
}
