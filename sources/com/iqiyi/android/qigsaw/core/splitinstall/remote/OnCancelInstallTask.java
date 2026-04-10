package com.iqiyi.android.qigsaw.core.splitinstall.remote;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallServiceCallback;

/* JADX INFO: loaded from: classes3.dex */
final class OnCancelInstallTask extends DefaultTask {
    private final int mSessionId;

    public OnCancelInstallTask(ISplitInstallServiceCallback iSplitInstallServiceCallback, int i10) {
        super(iSplitInstallServiceCallback);
        this.mSessionId = i10;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.DefaultTask
    public void execute(@NonNull SplitInstallSupervisor splitInstallSupervisor) throws RemoteException {
        splitInstallSupervisor.cancelInstall(this.mSessionId, this);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.DefaultTask, com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor.Callback
    public void onCancelInstall(int i10, Bundle bundle) {
        super.onCancelInstall(i10, bundle);
        try {
            this.mCallback.onCancelInstall(i10, bundle);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
