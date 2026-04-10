package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20148a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20149c;
    final /* synthetic */ String d;
    final /* synthetic */ s e;

    public w(s sVar, String str, String str2, String str3, String str4) {
        this.e = sVar;
        this.f20148a = str;
        this.b = str2;
        this.f20149c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.e.a(this.f20148a, this.b, this.f20149c, this.d, true);
    }
}
