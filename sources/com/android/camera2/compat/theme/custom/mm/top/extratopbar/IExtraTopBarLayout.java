package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import java.util.List;
import r2.g;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public interface IExtraTopBarLayout {
    default int getMarginRelateAppBound(Context context) {
        return (C3294f.f28101g - C3290b.F(context)) / 2;
    }

    default int getMarginTopRelativeMainTopBar(Resources resources) {
        return C3290b.H() + ((C3290b.E() - resources.getDimensionPixelSize(R.dimen.dn9)) / 2);
    }

    void getViews(List<StrikethroughImageView> list);

    void initView(View view);

    void notifyItemChanged(int i10);

    void notifyThemeChanged();

    void updateData(int i10, List<g> list, View.OnClickListener onClickListener, IExtraTopBarUIConfig iExtraTopBarUIConfig);

    default void updateLayout() {
    }
}
