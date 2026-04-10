package com.iqiyi.android.qigsaw.core.splitinstall;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
final class SplitBackgroundExecutor {
    private static final Executor sExecutor = Executors.newSingleThreadScheduledExecutor(new SplitBackgroundThread());

    public static Executor getExecutor() {
        return sExecutor;
    }
}
