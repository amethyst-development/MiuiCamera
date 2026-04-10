package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20093a;
    final /* synthetic */ String b;

    public k(String str, String str2) {
        this.f20093a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.onetrack.api.ah.a().e();
        j.c(this.f20093a, this.b);
    }
}
