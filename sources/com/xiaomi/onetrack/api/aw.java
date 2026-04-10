package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class aw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ au f19860a;

    public aw(au auVar) {
        this.f19860a = auVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.xiaomi.onetrack.c.j.b()) {
            this.f19860a.b();
        }
    }
}
