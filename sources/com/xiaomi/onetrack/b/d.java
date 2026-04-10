package com.xiaomi.onetrack.b;

import com.xiaomi.onetrack.b.a;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19984a;
    final /* synthetic */ a.b b;

    public d(a.b bVar, String str) {
        this.b = bVar;
        this.f19984a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.b((List<String>) Arrays.asList(this.f19984a));
        a.f19955G.put(this.f19984a, Boolean.FALSE);
    }
}
