package com.xiaomi.camera.cta.requester;

import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.xiaomi.camera.cta.requester.c;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements R9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R9.b f18355a;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public b(R9.b bVar) {
        this.f18355a = bVar;
    }

    @Override // R9.b
    public final void b(int i10) {
        this.f18355a.b(i10);
        if (i10 == 1 || i10 == 2308) {
            c.f18356a.put(c.a(), Boolean.TRUE);
            Iterator<Q9.b> it = c.b.f18360a.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    @Override // R9.b
    @Nullable
    public final Intent f(FragmentActivity fragmentActivity, boolean z4) {
        return this.f18355a.f(fragmentActivity, z4);
    }

    @Override // R9.b
    public final boolean g() {
        c.EnumC0266c enumC0266cA = c.a();
        Boolean bool = Boolean.TRUE;
        ConcurrentHashMap concurrentHashMap = c.f18356a;
        boolean zEquals = bool.equals(concurrentHashMap.getOrDefault(enumC0266cA, Boolean.FALSE));
        if (zEquals) {
            return zEquals;
        }
        boolean zG = this.f18355a.g();
        concurrentHashMap.put(enumC0266cA, Boolean.valueOf(zG));
        return zG;
    }
}
