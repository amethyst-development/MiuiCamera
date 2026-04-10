package com.android.camera.features.mode.polaroid.ui;

import A.N2;
import G4.a;
import androidx.annotation.NonNull;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.fragment.FragmentFilter;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPolaroidFilter extends FragmentFilter {
    @Override // com.android.camera.fragment.FragmentFilter, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final String getFilterValue() {
        return this.mComponentFilter.getComponentValue(228);
    }

    @Override // com.android.camera.fragment.FragmentFilter, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPaloridFilter";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final boolean isFlashHaloEnable() {
        return false;
    }

    @Override // com.android.camera.fragment.FragmentFilter, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void setEffect(int i10, int i11) {
        super.setEffect(i10, i11);
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.h();
    }

    @Override // com.android.camera.fragment.FragmentFilter, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void setFilter(String str, int i10, boolean z4) {
        super.setFilter(str, i10, z4);
        Log.d(this.TAG, N2.g("persistFilter: filter = ", str), new Object[0]);
        int i11 = Integer.parseInt(str);
        h.p1(i11);
        EffectController.q().L(i11);
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.h();
    }

    @Override // com.android.camera.fragment.FragmentFilter, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void trackCloudFilterChanged(String str, boolean z4) {
        a.e("attr_filter_edit", str, z4 ? "click" : "slide", "icon");
    }

    @Override // com.android.camera.fragment.FragmentFilter, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final void trackFilterChanged(int i10, boolean z4) {
        a.e("attr_filter_edit", C1426a.c(i10), z4 ? "click" : "slide", "icon");
    }

    @Override // com.android.camera.fragment.FragmentFilter
    public final boolean yi() {
        return false;
    }
}
