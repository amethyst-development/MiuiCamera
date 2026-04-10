package com.google.android.play.core.remote;

import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class DeathRecipientImpl implements IBinder.DeathRecipient {
    private final RemoteManager mRemoteManager;

    public DeathRecipientImpl(RemoteManager remoteManager) {
        this.mRemoteManager = remoteManager;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        this.mRemoteManager.reportBinderDeath();
    }
}
