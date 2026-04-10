package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.remote.RemoteTask;
import com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy;
import com.google.android.play.core.tasks.TaskWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class CancelInstallTask extends RemoteTask {
    private final SplitInstallService mSplitInstallService;
    private final TaskWrapper<Void> mTask;
    private final int sessionId;

    public CancelInstallTask(SplitInstallService splitInstallService, TaskWrapper<Void> taskWrapper, int i10, TaskWrapper<Void> taskWrapper2) {
        super(taskWrapper2);
        this.mSplitInstallService = splitInstallService;
        this.mTask = taskWrapper;
        this.sessionId = i10;
    }

    @Override // com.google.android.play.core.remote.RemoteTask
    public void execute() {
        try {
            ((ISplitInstallServiceProxy) this.mSplitInstallService.mSplitRemoteManager.getIInterface()).cancelInstall(this.mSplitInstallService.mPackageName, this.sessionId, SplitInstallService.wrapVersionCode(), new CancelInstallCallback(this.mSplitInstallService, this.mTask));
        } catch (RemoteException e) {
            SplitInstallService.playCore.error(e, "cancelInstall(%d)", Integer.valueOf(this.sessionId));
            this.mTask.setException(new RuntimeException(e));
        }
    }
}
