package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19735a;
    final /* synthetic */ c b;

    public aa(c cVar, boolean z4) {
        this.b = cVar;
        this.f19735a = z4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.f19911g.a(this.f19735a);
        com.xiaomi.onetrack.util.ac.a(com.xiaomi.onetrack.util.t.a(this.b.e), this.f19735a);
    }
}
