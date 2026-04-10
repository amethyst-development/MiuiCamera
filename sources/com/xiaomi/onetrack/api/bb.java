package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* JADX INFO: loaded from: classes6.dex */
class bb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Configuration f19871a;
    final /* synthetic */ ba b;

    public bb(ba baVar, Configuration configuration) {
        this.b = baVar;
        this.f19871a = configuration;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.a.a();
        ah.a().d();
        ah.a().f();
        com.xiaomi.onetrack.b.o.a().a(this.f19871a.getProjectId(), com.xiaomi.onetrack.b.o.a().d(this.f19871a.getAppId()), this.f19871a.getPrivateKeyId(), this.f19871a.getAppId());
        com.xiaomi.onetrack.util.q.a().a(Boolean.FALSE);
        com.xiaomi.onetrack.c.n.b();
    }
}
