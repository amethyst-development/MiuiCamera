package com.iqiyi.android.qigsaw.core.splitreport;

import androidx.annotation.WorkerThread;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface SplitUninstallReporter {
    @WorkerThread
    void onSplitUninstallOK(List<String> list, long j10);
}
