package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.play.core.remote.RemoteTask;
import com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy;
import com.google.android.play.core.tasks.TaskWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class GetSessionStateTask extends RemoteTask {
    private final SplitInstallService mSplitInstallService;
    private final TaskWrapper<SplitInstallSessionState> mTask;
    private final int sessionId;

    public GetSessionStateTask(SplitInstallService splitInstallService, TaskWrapper taskWrapper, int i10, TaskWrapper<SplitInstallSessionState> taskWrapper2) {
        super(taskWrapper);
        this.mSplitInstallService = splitInstallService;
        this.sessionId = i10;
        this.mTask = taskWrapper2;
    }

    @Override // com.google.android.play.core.remote.RemoteTask
    public void execute() {
        try {
            ((ISplitInstallServiceProxy) this.mSplitInstallService.mSplitRemoteManager.getIInterface()).getSessionState(this.mSplitInstallService.mPackageName, this.sessionId, new GetSessionStateCallback(this.mSplitInstallService, this.mTask));
        } catch (RemoteException e) {
            SplitInstallService.playCore.error(e, "getSessionState(%d)", Integer.valueOf(this.sessionId));
            this.mTask.setException(new RuntimeException(e));
        }
    }
}
