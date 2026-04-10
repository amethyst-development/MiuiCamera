package com.android.camera.fragment.beauty;

import android.view.View;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import v4.C3483a;

/* JADX INFO: loaded from: classes2.dex */
public final class L implements BaseImageTextAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TemplateMakeupsFragment f13643a;

    public L(TemplateMakeupsFragment templateMakeupsFragment) {
        this.f13643a = templateMakeupsFragment;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public final void d1(int i10, boolean z4, View view) {
        TemplateMakeupsFragment templateMakeupsFragment = this.f13643a;
        BaseImageTextAdapter.a aVar = templateMakeupsFragment.d;
        if (aVar != null) {
            aVar.d1(i10, z4, view);
        }
        Object tag = view.getTag();
        if (tag != null && (tag instanceof com.android.camera.data.data.w) && ((com.android.camera.data.data.w) tag).f12827g) {
            return;
        }
        templateMakeupsFragment.Zh(i10, true);
        C3483a.a(templateMakeupsFragment.ah(), templateMakeupsFragment.f13680i.get(templateMakeupsFragment.e).f12825c);
    }
}
