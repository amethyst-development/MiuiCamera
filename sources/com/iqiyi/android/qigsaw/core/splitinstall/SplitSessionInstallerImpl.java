package com.iqiyi.android.qigsaw.core.splitinstall;

import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class SplitSessionInstallerImpl implements SplitSessionInstaller {
    private final Executor executor;
    private final SplitInstallSessionManager sessionManager;
    private final SplitInstaller splitInstaller;

    public SplitSessionInstallerImpl(SplitInstaller splitInstaller, SplitInstallSessionManager splitInstallSessionManager, Executor executor) {
        this.splitInstaller = splitInstaller;
        this.sessionManager = splitInstallSessionManager;
        this.executor = executor;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitSessionInstaller
    public void install(int i10, List<SplitInfo> list) {
        this.executor.execute(new SplitStartInstallTask(i10, this.splitInstaller, this.sessionManager, list));
    }
}
