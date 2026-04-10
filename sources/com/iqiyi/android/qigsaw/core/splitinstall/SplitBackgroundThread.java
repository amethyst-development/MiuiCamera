package com.iqiyi.android.qigsaw.core.splitinstall;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
final class SplitBackgroundThread implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    @SuppressLint({"NewThreadDirectly"})
    public Thread newThread(@NonNull Runnable runnable) {
        return new Thread(runnable, "SplitBackgroundThread");
    }
}
