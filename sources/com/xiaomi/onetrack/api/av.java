package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.OneTrack;

/* JADX INFO: loaded from: classes6.dex */
class av implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ au f19859a;

    public av(au auVar) {
        this.f19859a = auVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.util.q.a().a(Boolean.TRUE);
        if (OneTrack.isRestrictGetNetworkInfo()) {
            ah.a().f();
        }
    }
}
