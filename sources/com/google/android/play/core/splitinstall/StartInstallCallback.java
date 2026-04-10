package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.play.core.tasks.TaskWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class StartInstallCallback extends SplitInstallServiceCallbackImpl<Integer> {
    public StartInstallCallback(SplitInstallService splitInstallService, TaskWrapper<Integer> taskWrapper) {
        super(splitInstallService, taskWrapper);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.splitinstall.SplitInstallServiceCallbackImpl, com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallbackProxy
    public void onStartInstall(int i10, Bundle bundle) {
        super.onStartInstall(i10, bundle);
        this.mTask.setResult((T) Integer.valueOf(i10));
    }
}
