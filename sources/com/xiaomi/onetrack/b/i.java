package com.xiaomi.onetrack.b;

import com.xiaomi.onetrack.util.r;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ArrayList f20000a;
    final /* synthetic */ h b;

    public i(h hVar, ArrayList arrayList) {
        this.b = hVar;
        this.f20000a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        if (r.f20519a) {
            r.a("ConfigDbManager", "update: " + this.f20000a);
        }
        this.b.b((ArrayList<k>) this.f20000a);
        this.b.c((ArrayList<k>) this.f20000a);
    }
}
