package com.android.camera.fragment.manually;

import com.android.camera.fragment.BaseFragmentPagerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class ProFragmentPagerAdapter extends BaseFragmentPagerAdapter {
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14334c;

    public ProFragmentPagerAdapter() {
        throw null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i10) {
        boolean z4 = this.f14334c;
        return (!(z4 && i10 == 1) && (z4 || i10 != 0)) ? super.getPageWidth(i10) : this.b;
    }
}
