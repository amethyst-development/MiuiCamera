package J3;

import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitUninstallReporter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends DefaultSplitUninstallReporter {
    @Override // com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitUninstallReporter, com.iqiyi.android.qigsaw.core.splitreport.SplitUninstallReporter
    public final void onSplitUninstallOK(List<String> list, long j10) {
        super.onSplitUninstallOK(list, j10);
        Log.d("SampleSplitUninstallRep", "onSplitUninstallOK: uninstalledSplits=" + list + ", cost=" + j10 + "ms", new Object[0]);
    }
}
