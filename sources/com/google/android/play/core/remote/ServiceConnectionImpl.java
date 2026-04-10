package com.google.android.play.core.remote;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class ServiceConnectionImpl implements ServiceConnection {
    final RemoteManager mRemoteManager;

    public ServiceConnectionImpl(RemoteManager remoteManager) {
        this.mRemoteManager = remoteManager;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.mRemoteManager.mPlayCore.info("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.mRemoteManager.post(new ServiceConnectedTask(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.mRemoteManager.mPlayCore.info("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.mRemoteManager.post(new ServiceDisconnectedTask(this));
    }
}
