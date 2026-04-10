package com.google.android.play.core.splitcompat;

import android.content.Context;
import com.google.android.play.core.splitinstall.LoadedSplitFetcherSingleton;
import com.google.android.play.core.splitinstall.SplitSessionLoaderSingleton;
import com.google.android.play.core.tasks.TaskExecutors;
import com.iqiyi.android.qigsaw.core.splitload.SplitLoadManagerService;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class SplitCompat {
    private static final AtomicReference<SplitCompat> sSplitCompatReference = new AtomicReference<>(null);

    private SplitCompat() {
    }

    public static boolean hasInstance() {
        return sSplitCompatReference.get() != null;
    }

    public static boolean install(Context context) {
        return installInternal(context);
    }

    private static boolean installInternal(Context context) {
        AtomicReference<SplitCompat> atomicReference = sSplitCompatReference;
        SplitCompat splitCompat = new SplitCompat();
        while (!atomicReference.compareAndSet(null, splitCompat)) {
            if (atomicReference.get() != null) {
                return true;
            }
        }
        SplitCompat splitCompat2 = sSplitCompatReference.get();
        SplitSessionLoaderSingleton.set(new SplitSessionLoaderImpl(TaskExecutors.MAIN_THREAD));
        LoadedSplitFetcherSingleton.set(new LoadedSplitFetcherImpl(splitCompat2));
        return true;
    }

    public final Set<String> getLoadedSplits() {
        return SplitLoadManagerService.getInstance().getLoadedSplitNames();
    }
}
