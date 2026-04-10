package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f20050a;

    public ag(ae aeVar) {
        this.f20050a = aeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f20050a.f20048i.get()) {
            com.xiaomi.onetrack.b.e.b();
        }
        this.f20050a.f20048i.set(true);
    }
}
