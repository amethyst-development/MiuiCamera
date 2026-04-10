package com.android.camera2.compat.theme.custom.mm.top;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class LaptopModeTopBarLayout implements ITopBarLayout {
    private View mContainerView;
    private Activity mContext;
    private MenuIndicatorView mMenuIndicatorView;
    private TopBarView mTopBarView;

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public int getContainerResId() {
        return R.id.top_config_menu;
    }

    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void initView(Activity activity, View view) {
        this.mContext = activity;
        this.mContainerView = view.findViewById(getContainerResId());
        this.mTopBarView = (TopBarView) view.findViewById(R.id.top_bar_view);
        this.mMenuIndicatorView = (MenuIndicatorView) view.findViewById(R.id.menu_indicator);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.ITopBarLayout
    public void updateLayout() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContainerView.getLayoutParams();
        layoutParams.width = C3290b.F(getContext());
        layoutParams.height = C3290b.E();
        layoutParams.topMargin = C3290b.H();
        this.mContainerView.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mTopBarView.getLayoutParams();
        marginLayoutParams.width = C3290b.F(getContext()) - getContext().getResources().getDimensionPixelSize(R.dimen.c1g);
        marginLayoutParams.rightMargin = (getContext().getResources().getDimensionPixelSize(R.dimen.btz) * 2) + this.mMenuIndicatorView.getWidth();
        this.mTopBarView.setLayoutParams(marginLayoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mMenuIndicatorView.getLayoutParams();
        layoutParams2.removeRule(14);
        layoutParams2.addRule(11);
        layoutParams2.setMargins(0, 0, getContext().getResources().getDimensionPixelSize(R.dimen.btz), 0);
        this.mMenuIndicatorView.setLayoutParams(layoutParams2);
    }
}
