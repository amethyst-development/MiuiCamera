package com.xiaomi.onetrack.c;

import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f20079a;
    final /* synthetic */ e b;

    public f(e eVar, Intent intent) {
        this.b = eVar;
        this.f20079a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String action = this.f20079a.getAction();
        if (action.equals("android.intent.action.SCREEN_OFF") || action.equals("android.intent.action.SCREEN_ON")) {
            com.xiaomi.onetrack.util.r.a("EventManager", "screen on/off");
            ah.a().a(action.equals("android.intent.action.SCREEN_ON") ? 0 : 2, false);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
