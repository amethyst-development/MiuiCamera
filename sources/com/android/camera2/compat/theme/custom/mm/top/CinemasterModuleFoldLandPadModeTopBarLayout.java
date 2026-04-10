package com.android.camera2.compat.theme.custom.mm.top;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class CinemasterModuleFoldLandPadModeTopBarLayout extends NormalModeTopBarLayout {
    @Override // com.android.camera2.compat.theme.custom.mm.top.NormalModeTopBarLayout, com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        layoutParams.width = getContext().getResources().getDimensionPixelSize(R.dimen.dnd) + (getContext().getResources().getDimensionPixelSize(R.dimen.dn6) * 3) + (getContext().getResources().getDimensionPixelSize(R.dimen.dn9) * 4);
        layoutParams.height = C3290b.E();
        layoutParams.topMargin = C3290b.H();
        this.mContainerView.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mMenuIndicatorView.getLayoutParams();
        layoutParams2.removeRule(11);
        layoutParams2.addRule(14);
        layoutParams2.setMargins(0, 0, 0, 0);
        this.mMenuIndicatorView.setLayoutParams(layoutParams2);
    }
}
