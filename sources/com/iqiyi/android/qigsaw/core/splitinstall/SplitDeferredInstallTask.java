package com.iqiyi.android.qigsaw.core.splitinstall;

import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
final class SplitDeferredInstallTask extends SplitInstallTask {
    public SplitDeferredInstallTask(SplitInstaller splitInstaller, Collection<SplitInfo> collection) {
        super(splitInstaller, collection);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallTask
    public boolean isStartInstallOperation() {
        return false;
    }
}
