package com.android.camera.fragment.top;

import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends GridLayoutManager.SpanSizeLookup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14681a;
    public final /* synthetic */ FragmentTopMenu b;

    public E(FragmentTopMenu fragmentTopMenu, int i10) {
        this.b = fragmentTopMenu;
        this.f14681a = i10;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i10) {
        if (this.b.f14782f0.getItemViewType(i10) == 1) {
            return this.f14681a;
        }
        return 1;
    }
}
