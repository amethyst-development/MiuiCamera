package com.xiaomi.microfilm.vlog.vv;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVVFeature f18985a;

    public a(FragmentVVFeature fragmentVVFeature) {
        this.f18985a = fragmentVVFeature;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentVVFeature fragmentVVFeature = this.f18985a;
        fragmentVVFeature.e.updateState(fragmentVVFeature.d, 23);
        fragmentVVFeature.e.removeFeature(fragmentVVFeature.d);
    }
}
