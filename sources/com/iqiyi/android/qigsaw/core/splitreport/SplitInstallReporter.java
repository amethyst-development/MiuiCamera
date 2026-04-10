package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface SplitInstallReporter {
    @WorkerThread
    void onDeferredInstallFailed(@NonNull List<SplitBriefInfo> list, @NonNull List<SplitInstallError> list2, long j10);

    @WorkerThread
    void onDeferredInstallOK(@NonNull List<SplitBriefInfo> list, long j10);

    @WorkerThread
    void onStartInstallFailed(@NonNull List<SplitBriefInfo> list, @NonNull SplitInstallError splitInstallError, long j10);

    @WorkerThread
    void onStartInstallOK(@NonNull List<SplitBriefInfo> list, long j10);
}
