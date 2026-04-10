package com.xiaomi.onetrack.c;

/* JADX INFO: loaded from: classes6.dex */
class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20147a;
    final /* synthetic */ s b;

    public v(s sVar, String str) {
        this.b = sVar;
        this.f20147a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a((String) null, (String) null, (String) null, this.f20147a, false);
    }
}
