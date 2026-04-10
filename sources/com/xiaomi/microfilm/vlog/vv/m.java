package com.xiaomi.microfilm.vlog.vv;

import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements PagerGridLayoutManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVVProcess f18997a;

    public m(FragmentVVProcess fragmentVVProcess) {
        this.f18997a = fragmentVVProcess;
    }

    @Override // com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager.a
    public final void a(int i10) {
        this.f18997a.f18924l0.setSelectedPage(i10);
    }
}
