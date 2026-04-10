package com.xiaomi.onetrack.f;

/* JADX INFO: loaded from: classes6.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20226a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20227c;
    final /* synthetic */ String d;

    public f(String str, String str2, String str3, String str4) {
        this.f20226a = str;
        this.b = str2;
        this.f20227c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.d.a().a(com.xiaomi.onetrack.e.b.b(this.f20226a, this.b, this.f20227c, this.d), true);
    }
}
