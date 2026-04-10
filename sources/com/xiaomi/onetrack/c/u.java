package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20145a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20146c;
    final /* synthetic */ String d;
    final /* synthetic */ s e;

    public u(s sVar, String str, String str2, String str3, String str4) {
        this.e = sVar;
        this.f20145a = str;
        this.b = str2;
        this.f20146c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.c(this.f20145a, this.b, this.f20146c, this.d);
    }
}
