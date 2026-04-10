package io.reactivex;

import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface CompletableConverter<R> {
    @NonNull
    R apply(@NonNull Completable completable);
}
