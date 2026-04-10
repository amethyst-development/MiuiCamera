package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface MaybeSource<T> {
    void subscribe(@NonNull MaybeObserver<? super T> maybeObserver);
}
