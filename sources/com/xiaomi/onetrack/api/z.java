package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19948a;

    public z(c cVar) {
        this.f19948a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.h.a.a aVarA = com.xiaomi.onetrack.h.a.a.a();
        String appId = this.f19948a.e.getAppId();
        c cVar = this.f19948a;
        aVarA.a(appId, cVar.f19911g, cVar.a());
    }
}
