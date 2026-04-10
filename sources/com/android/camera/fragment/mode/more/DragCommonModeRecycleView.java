package com.android.camera.fragment.mode.more;

import V1.C1056g;
import V3.A0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class DragCommonModeRecycleView extends DragRecycleView {
    @JacocoForceIgnore
    public DragCommonModeRecycleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setTag("edit_common_mode_tag");
    }

    @Override // com.android.camera.fragment.mode.more.DragRecycleView
    public final View a(float f10, float f11) {
        if (getLayoutManager() == null) {
            return null;
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (getLayoutManager().canScrollHorizontally() && f10 >= childAt.getLeft() && f10 <= childAt.getRight()) {
                return childAt;
            }
            if (getLayoutManager().canScrollVertically() && f11 >= childAt.getTop() && f11 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final void b(boolean z4) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (!A0.isVerType() || z4) {
            Rect rectX = C3290b.x();
            layoutParams.width = rectX.width();
            layoutParams.height = C3290b.i();
            layoutParams.topMargin = rectX.bottom;
            setLayoutParams(layoutParams);
            return;
        }
        if (C3290b.U()) {
            FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), C3290b.e() ? 2 : 4, C3294f.f28108n);
            layoutParams.width = layoutParamsA.width + layoutParamsA.rightMargin;
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d5g);
            layoutParams.height = dimensionPixelSize;
            layoutParams.leftMargin = C3294f.f28101g - layoutParams.width;
            layoutParams.topMargin = (C3294f.f28100f - dimensionPixelSize) - getResources().getDimensionPixelSize(R.dimen.boz);
            setLayoutParams(layoutParams);
        }
    }
}
