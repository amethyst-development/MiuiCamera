package com.android.camera2.compat.theme.custom.mm.cinemaster;

import S3.g;
import androidx.annotation.NonNull;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public interface CinemasterClient extends X3.a {
    static Optional<CinemasterClient> impl() {
        return g.a.f8386a.d(CinemasterClient.class);
    }

    @Override // X3.a
    @Deprecated
    /* synthetic */ boolean dismiss(int i10, int i11);

    Set<I0.c> getCameraDeviceList();

    void handleEndpointFound(@NonNull I0.c cVar);

    void handleEndpointLost(@NonNull I0.c cVar);

    boolean isRemoteRecoding();

    @Override // X3.a
    @Deprecated
    /* synthetic */ boolean isShowing();

    @Override // S3.a
    /* synthetic */ void registerProtocol();

    @Override // X3.a
    @Deprecated
    /* synthetic */ void show();

    @Override // S3.a
    /* synthetic */ void unRegisterProtocol();
}
