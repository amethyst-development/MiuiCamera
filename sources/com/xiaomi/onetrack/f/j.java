package com.xiaomi.onetrack.f;

import android.content.Context;
import com.xiaomi.onetrack.api.ah;
import com.xiaomi.onetrack.util.q;

/* JADX INFO: loaded from: classes6.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f20237a;
    final /* synthetic */ i b;

    public j(i iVar, Context context) {
        this.b = iVar;
        this.f20237a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        q.a().a(Boolean.FALSE);
        com.xiaomi.onetrack.c.a.a();
        ah.a().d();
        ah.a().f();
        com.xiaomi.onetrack.c.d.a(this.f20237a);
    }
}
