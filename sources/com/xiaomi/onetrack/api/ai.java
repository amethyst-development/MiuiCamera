package com.xiaomi.onetrack.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
class ai extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f19758a;

    public ai(ah ahVar) {
        this.f19758a = ahVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (this.f19758a.d != null) {
                String action = intent.getAction();
                if (TextUtils.isEmpty(action)) {
                    return;
                }
                if (action.equals("android.intent.action.SCREEN_ON")) {
                    this.f19758a.d.sendEmptyMessageDelayed(100, 500L);
                } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                    this.f19758a.d.sendEmptyMessageDelayed(101, 500L);
                }
            }
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b("BroadcastManager", "screenReceiver throwable: " + th2.getMessage());
        }
    }
}
