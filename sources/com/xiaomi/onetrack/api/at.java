package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class at implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f19853a;
    final /* synthetic */ as b;

    public at(as asVar, int i10) {
        this.b = asVar;
        this.f19853a = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.j.b() && this.f19853a == 2) {
            com.xiaomi.onetrack.c.ah.a().a(0, true);
            com.xiaomi.onetrack.c.ah.a().a(1, true);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
