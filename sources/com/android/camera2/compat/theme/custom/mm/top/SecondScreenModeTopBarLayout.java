package com.android.camera2.compat.theme.custom.mm.top;

import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class SecondScreenModeTopBarLayout extends NormalModeTopBarLayout {
    @Override // com.android.camera2.compat.theme.custom.mm.top.NormalModeTopBarLayout, com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        super.updateLayout();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        int i10 = C3290b.p(1).left;
        int i11 = C3294f.f28101g - C3290b.p(1).right;
        layoutParams.width = (C3294f.f28101g - i10) - i11;
        if (Xb.I.b(getContext())) {
            i10 = i11;
        }
        layoutParams.setMarginStart(i10);
        layoutParams.gravity = GravityCompat.START;
        this.mContainerView.setLayoutParams(layoutParams);
    }
}
