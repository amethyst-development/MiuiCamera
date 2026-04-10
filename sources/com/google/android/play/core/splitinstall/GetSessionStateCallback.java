package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.google.android.play.core.tasks.TaskWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class GetSessionStateCallback extends SplitInstallServiceCallbackImpl<SplitInstallSessionState> {
    public GetSessionStateCallback(SplitInstallService splitInstallService, TaskWrapper<SplitInstallSessionState> taskWrapper) {
        super(splitInstallService, taskWrapper);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.splitinstall.SplitInstallServiceCallbackImpl, com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallbackProxy
    public void onGetSession(int i10, Bundle bundle) {
        super.onGetSession(i10, bundle);
        this.mTask.setResult((T) SplitInstallSessionState.createFrom(bundle));
    }
}
