package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19737a;

    public ac(c cVar) {
        this.f19737a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.h.a.a aVarA = com.xiaomi.onetrack.h.a.a.a();
        String appId = this.f19737a.e.getAppId();
        c cVar = this.f19737a;
        aVarA.b(appId, cVar.f19911g, cVar.a());
        this.f19737a.r();
    }
}
