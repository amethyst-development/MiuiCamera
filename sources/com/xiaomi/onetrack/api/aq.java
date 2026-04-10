package com.xiaomi.onetrack.api;

/* JADX INFO: loaded from: classes6.dex */
class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Thread f19845a;
    final /* synthetic */ Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ap f19846c;

    public aq(ap apVar, Thread thread, Throwable th2) {
        this.f19846c = apVar;
        this.f19845a = thread;
        this.b = th2;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f19846c.a(this.f19845a, this.b);
    }
}
