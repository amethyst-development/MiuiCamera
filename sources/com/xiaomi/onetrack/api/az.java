package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class az implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ax f19866a;

    public az(ax axVar) {
        this.f19866a = axVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.j.b()) {
            this.f19866a.b();
        }
    }
}
