package com.xiaomi.onetrack.api;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f19935a;

    public o(c cVar) {
        this.f19935a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.xiaomi.onetrack.util.r.a();
            com.xiaomi.onetrack.util.s.a();
            com.xiaomi.onetrack.b.a.a().a(this.f19935a.e.getAppId());
            if (com.xiaomi.onetrack.util.ab.b(this.f19935a.e.getAdEventAppId())) {
                ah.a().c();
                com.xiaomi.onetrack.b.a.a().a(this.f19935a.e.getAdEventAppId());
            }
            if (com.xiaomi.onetrack.util.ac.w() == 0) {
                com.xiaomi.onetrack.util.ac.h(System.currentTimeMillis());
            }
            if (!TextUtils.isEmpty(this.f19935a.e.getInstanceId())) {
                com.xiaomi.onetrack.util.q.a().a(this.f19935a.e.getInstanceId());
            }
            this.f19935a.h();
            com.xiaomi.onetrack.util.e.a();
            com.xiaomi.onetrack.c.j.c(false);
            com.xiaomi.onetrack.c.s.a().b(this.f19935a.e.getAppId());
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b("BaseOneTrackImp", "init WorkerExecutor execute throwable:" + th2.getMessage());
        }
    }
}
