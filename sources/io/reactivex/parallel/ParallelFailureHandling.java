package io.reactivex.parallel;

import io.reactivex.functions.BiFunction;

/* JADX INFO: loaded from: classes6.dex */
public enum ParallelFailureHandling implements BiFunction<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // io.reactivex.functions.BiFunction
    public ParallelFailureHandling apply(Long l8, Throwable th2) {
        return this;
    }
}
