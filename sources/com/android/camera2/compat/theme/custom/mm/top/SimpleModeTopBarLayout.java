package com.android.camera2.compat.theme.custom.mm.top;

import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleModeTopBarLayout extends NormalModeTopBarLayout {
    @Override // com.android.camera2.compat.theme.custom.mm.top.NormalModeTopBarLayout, com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        super.updateLayout();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        int iF = C3290b.n().b.F();
        int iK = C3290b.n().b.k();
        layoutParams.width = (C3294f.f28101g - iF) - iK;
        if (Xb.I.b(getContext())) {
            iF = iK;
        }
        layoutParams.setMarginStart(iF);
        layoutParams.gravity = GravityCompat.START;
        this.mContainerView.setLayoutParams(layoutParams);
    }
}
