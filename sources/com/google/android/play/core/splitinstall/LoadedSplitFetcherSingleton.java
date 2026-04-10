package com.google.android.play.core.splitinstall;

import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class LoadedSplitFetcherSingleton {
    private static final AtomicReference<LoadedSplitFetcher> sInstalledSplitsFetcherRef = new AtomicReference<>(null);

    public static LoadedSplitFetcher get() {
        return sInstalledSplitsFetcherRef.get();
    }

    public static void set(LoadedSplitFetcher loadedSplitFetcher) {
        AtomicReference<LoadedSplitFetcher> atomicReference = sInstalledSplitsFetcherRef;
        while (!atomicReference.compareAndSet(null, loadedSplitFetcher) && atomicReference.get() == null) {
        }
    }
}
