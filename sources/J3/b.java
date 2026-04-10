package J3;

import A.Q;
import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitInstallReporter;
import com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends DefaultSplitInstallReporter {
    @Override // com.iqiyi.android.qigsaw.core.splitreport.DefaultSplitInstallReporter, com.iqiyi.android.qigsaw.core.splitreport.SplitInstallReporter
    @SuppressLint({"LongLogTag"})
    public final void onStartInstallOK(@NonNull List<SplitBriefInfo> list, long j10) {
        super.onStartInstallOK(list, j10);
        for (SplitBriefInfo splitBriefInfo : list) {
            if (splitBriefInfo.getInstallFlag() == 2) {
                Log.d("SampleSplitInstallReporter", Q.e("Split ", splitBriefInfo.splitName, " has been installed, don't need delivery this result"), new Object[0]);
            } else if (splitBriefInfo.getInstallFlag() == 1) {
                Log.d("SampleSplitInstallReporter", Q.e("Split ", splitBriefInfo.splitName, " is installed firstly, you can delivery this result"), new Object[0]);
            }
        }
    }
}
