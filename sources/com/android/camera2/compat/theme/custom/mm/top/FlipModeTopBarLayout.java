package com.android.camera2.compat.theme.custom.mm.top;

import android.widget.FrameLayout;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FlipModeTopBarLayout extends NormalModeTopBarLayout {
    @Override // com.android.camera2.compat.theme.custom.mm.top.NormalModeTopBarLayout, com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        super.updateLayout();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        layoutParams.topMargin = getContext().getResources().getDimensionPixelSize(R.dimen.bvp) + C3290b.H();
        this.mContainerView.setLayoutParams(layoutParams);
    }
}
