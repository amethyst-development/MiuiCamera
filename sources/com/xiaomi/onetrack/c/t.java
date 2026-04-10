package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20143a;
    final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f20144c;
    final /* synthetic */ s d;

    public t(s sVar, String str, String str2, String str3) {
        this.d = sVar;
        this.f20143a = str;
        this.b = str2;
        this.f20144c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.d.c(this.f20143a, this.b, this.f20144c, null);
    }
}
