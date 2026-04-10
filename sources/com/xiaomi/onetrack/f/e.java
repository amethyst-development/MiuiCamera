package com.xiaomi.onetrack.f;

/* JADX INFO: loaded from: classes6.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20224a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20225c;
    final /* synthetic */ String d;

    public e(String str, String str2, String str3, String str4) {
        this.f20224a = str;
        this.b = str2;
        this.f20225c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.c.d.a().a(com.xiaomi.onetrack.e.b.a(this.f20224a, this.b, this.f20225c, this.d), false);
    }
}
