package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface SplitUpdateReporter {
    @MainThread
    void onNewSplitInfoVersionLoaded(String str);

    @WorkerThread
    void onUpdateFailed(String str, String str2, int i10);

    @WorkerThread
    void onUpdateOK(String str, String str2, List<String> list);
}
