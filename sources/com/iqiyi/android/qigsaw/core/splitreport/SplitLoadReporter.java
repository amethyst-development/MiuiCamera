package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface SplitLoadReporter {
    @MainThread
    void onLoadFailed(String str, @NonNull List<SplitBriefInfo> list, @NonNull List<SplitLoadError> list2, long j10);

    @MainThread
    void onLoadOK(String str, @NonNull List<SplitBriefInfo> list, long j10);
}
