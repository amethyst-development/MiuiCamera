package com.android.camera2.compat.theme.custom.mm.top;

import android.widget.FrameLayout;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FoldPadModeTopBarLayout extends NormalModeTopBarLayout {
    @Override // com.android.camera2.compat.theme.custom.mm.top.NormalModeTopBarLayout, com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        super.updateLayout();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        layoutParams.width = C3290b.F(getContext());
        layoutParams.height = C3290b.E();
        layoutParams.topMargin = C3290b.H();
        this.mContainerView.setLayoutParams(layoutParams);
        this.mContainerView.setPadding(0, 0, 0, 0);
    }
}
