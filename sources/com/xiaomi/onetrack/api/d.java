package com.xiaomi.onetrack.api;

import android.content.Context;
import com.xiaomi.onetrack.CrashAnalysis;

/* JADX INFO: loaded from: classes6.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19913a;
    final /* synthetic */ c b;

    public d(c cVar, Context context) {
        this.b = cVar;
        this.f19913a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (CrashAnalysis.getInstance(this.f19913a, this.b).isSupport()) {
            return;
        }
        c cVar = this.b;
        cVar.d = new ap(cVar);
        this.b.d.a();
    }
}
