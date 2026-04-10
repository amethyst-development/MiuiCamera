package com.android.camera.fragment.top;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTopMenuMM extends FragmentTopMenu {
    @Override // com.android.camera.fragment.top.FragmentTopMenu
    public final boolean ah() {
        return (this.f14759Q0 || Mc()) ? false : true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 255;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentTopMenu";
    }
}
