package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ba f19872a;

    public bc(ba baVar) {
        this.f19872a = baVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.j.b()) {
            com.xiaomi.onetrack.c.ah.a().a(0, true);
            com.xiaomi.onetrack.c.ah.a().a(1, true);
        }
    }
}
