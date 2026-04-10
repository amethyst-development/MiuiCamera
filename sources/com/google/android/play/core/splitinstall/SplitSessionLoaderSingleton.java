package com.google.android.play.core.splitinstall;

import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SplitSessionLoaderSingleton {
    private static final AtomicReference<SplitSessionLoader> sSplitLoaderHolder = new AtomicReference<>();

    public static SplitSessionLoader get() {
        return sSplitLoaderHolder.get();
    }

    public static void set(SplitSessionLoader splitSessionLoader) {
        AtomicReference<SplitSessionLoader> atomicReference = sSplitLoaderHolder;
        while (!atomicReference.compareAndSet(null, splitSessionLoader) && atomicReference.get() == null) {
        }
    }
}
