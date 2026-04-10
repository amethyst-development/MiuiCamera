package com.google.android.play.core.splitinstall;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitSessionStatusChanger {
    final SplitInstallListenerRegistry mRegistry;
    final SplitInstallSessionState sessionState;

    public SplitSessionStatusChanger(SplitInstallListenerRegistry splitInstallListenerRegistry, SplitInstallSessionState splitInstallSessionState) {
        this.mRegistry = splitInstallListenerRegistry;
        this.sessionState = splitInstallSessionState;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void changeStatus(int i10) {
        this.mRegistry.mMainHandler.post(new ChangeSessionStatusWorker(this, i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void changeStatus(int i10, int i11) {
        this.mRegistry.mMainHandler.post(new ChangeSessionStatusWorker(this, i10, i11));
    }
}
