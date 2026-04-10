package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;

/* JADX INFO: loaded from: classes6.dex */
class ay implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Configuration f19865a;
    final /* synthetic */ ax b;

    public ay(ax axVar, Configuration configuration) {
        this.b = axVar;
        this.f19865a = configuration;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.b.o.a().a(this.f19865a.getProjectId(), com.xiaomi.onetrack.b.o.a().d(this.f19865a.getAppId()), this.f19865a.getPrivateKeyId(), this.f19865a.getAppId());
        com.xiaomi.onetrack.util.q.a().a(Boolean.TRUE);
        if (OneTrack.isRestrictGetNetworkInfo()) {
            ah.a().f();
        }
    }
}
