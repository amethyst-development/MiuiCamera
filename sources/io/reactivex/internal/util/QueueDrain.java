package io.reactivex.internal.util;

import tj.c;

/* JADX INFO: loaded from: classes6.dex */
public interface QueueDrain<T, U> {
    boolean accept(c<? super U> cVar, T t10);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i10);

    long produced(long j10);

    long requested();
}
