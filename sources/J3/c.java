package J3;

import V1.A;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitLoadReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadError;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends DefaultSplitLoadReporter {
    @Override // com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitLoadReporter, com.iqiyi.android.qigsaw.core.splitreport.SplitLoadReporter
    public final void onLoadFailed(String str, @NonNull List<SplitBriefInfo> list, @NonNull List<SplitLoadError> list2, long j10) {
        super.onLoadFailed(str, list, list2, j10);
        Log.d("SampleSplitLoadReporter", A.c(j10, "onLoadFailed: cost = "), new Object[0]);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitLoadReporter, com.iqiyi.android.qigsaw.core.splitreport.SplitLoadReporter
    public final void onLoadOK(String str, @NonNull List<SplitBriefInfo> list, long j10) {
        super.onLoadOK(str, list, j10);
        Log.d("SampleSplitLoadReporter", A.c(j10, "onLoadOK: cost = "), new Object[0]);
    }
}
