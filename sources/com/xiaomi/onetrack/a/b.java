package com.xiaomi.onetrack.a;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.xiaomi.onetrack.f.b f19704a;
    final /* synthetic */ a b;

    public b(a aVar, com.xiaomi.onetrack.f.b bVar) {
        this.b = aVar;
        this.f19704a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<com.xiaomi.onetrack.a.b.a> listA;
        com.xiaomi.onetrack.f.b bVar = this.f19704a;
        if (!(bVar instanceof com.xiaomi.onetrack.a.b.b) || (listA = ((com.xiaomi.onetrack.a.b.b) bVar).a()) == null || listA.size() <= 0) {
            return;
        }
        Iterator<com.xiaomi.onetrack.a.b.a> it = listA.iterator();
        while (it.hasNext()) {
            this.b.a(it.next());
        }
    }
}
