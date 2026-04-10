package rb;

import pb.C3154a;

/* JADX INFO: loaded from: classes4.dex */
public interface f {
    void onAdvertingResult(boolean z4);

    void onDiscoveryResult(boolean z4);

    void onEndpointFound(C3154a c3154a, int i10);

    void onEndpointLost(C3154a c3154a);

    void onServiceBind();

    void onServiceError(int i10, String str);

    void onServiceUnbind();
}
