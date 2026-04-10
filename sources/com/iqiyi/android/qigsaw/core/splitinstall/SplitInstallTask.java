package com.iqiyi.android.qigsaw.core.splitinstall;

import com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller;
import com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallReporter;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class SplitInstallTask implements Runnable {
    private final SplitInstaller installer;
    private final Collection<SplitInfo> needUpdateSplits;

    public SplitInstallTask(SplitInstaller splitInstaller, Collection<SplitInfo> collection) {
        this.installer = splitInstaller;
        this.needUpdateSplits = collection;
    }

    public abstract boolean isStartInstallOperation();

    public void onInstallCompleted(List<SplitInstaller.InstallResult> list) {
    }

    public void onInstallFailed(List<SplitInstallError> list) {
    }

    public void onPreInstall() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        onPreInstall();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zIsStartInstallOperation = isStartInstallOperation();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.needUpdateSplits.size());
        ArrayList arrayList3 = new ArrayList();
        boolean z4 = true;
        for (SplitInfo splitInfo : this.needUpdateSplits) {
            SplitBriefInfo splitBriefInfo = new SplitBriefInfo(splitInfo.getSplitName(), splitInfo.getSplitVersion(), splitInfo.isBuiltIn());
            try {
                SplitInstaller.InstallResult installResultInstall = this.installer.install(zIsStartInstallOperation, splitInfo);
                splitBriefInfo.setInstallFlag(installResultInstall.firstInstalled ? 1 : 2);
                arrayList2.add(splitBriefInfo);
                arrayList.add(installResultInstall);
            } catch (SplitInstaller.InstallException e) {
                arrayList3.add(new SplitInstallError(splitBriefInfo, e.getErrorCode(), e.getCause()));
                z4 = false;
                if (zIsStartInstallOperation) {
                    SplitInstallReporter installReporter = SplitInstallReporterManager.getInstallReporter();
                    if (z4) {
                    }
                }
            }
        }
        SplitInstallReporter installReporter2 = SplitInstallReporterManager.getInstallReporter();
        if (z4) {
            onInstallFailed(arrayList3);
            if (installReporter2 != null) {
                if (zIsStartInstallOperation) {
                    installReporter2.onStartInstallFailed(arrayList2, (SplitInstallError) arrayList3.get(0), System.currentTimeMillis() - jCurrentTimeMillis);
                    return;
                } else {
                    installReporter2.onDeferredInstallFailed(arrayList2, arrayList3, System.currentTimeMillis() - jCurrentTimeMillis);
                    return;
                }
            }
            return;
        }
        onInstallCompleted(arrayList);
        if (installReporter2 != null) {
            if (zIsStartInstallOperation) {
                installReporter2.onStartInstallOK(arrayList2, System.currentTimeMillis() - jCurrentTimeMillis);
            } else {
                installReporter2.onDeferredInstallOK(arrayList2, System.currentTimeMillis() - jCurrentTimeMillis);
            }
        }
    }
}
