package com.xiaomi.onetrack.api;

import A.Q;

/* JADX INFO: loaded from: classes6.dex */
class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19944a;
    final /* synthetic */ c b;

    public v(c cVar, String str) {
        this.b = cVar;
        this.f19944a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.xiaomi.onetrack.util.q.a().a(this.f19944a);
        } catch (Exception e) {
            Q.h(e, new StringBuilder("setInstanceId error: "), "BaseOneTrackImp");
        }
    }
}
