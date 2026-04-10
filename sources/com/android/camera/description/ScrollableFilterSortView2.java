package com.android.camera.description;

import A.C0644w3;
import A.S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.log.Log;
import fi.C2613a;
import miuix.miuixbasewidget.widget.FilterSortView2;

/* JADX INFO: loaded from: classes.dex */
public class ScrollableFilterSortView2 extends FilterSortView2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12877j;

    public ScrollableFilterSortView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12876i = 0;
        this.f12877j = 0;
    }

    public int getSelectedIndex() {
        return this.f12877j;
    }

    public final View l(int i10) {
        C2613a c2613a = (C2613a) getChildAt(0);
        if (c2613a == null || c2613a.getChildCount() <= i10) {
            return null;
        }
        return c2613a.getChildAt(i10);
    }

    public final void m(int i10, boolean z4) {
        int i11;
        int width;
        if (l(i10) == null) {
            Log.w("ScrollableFilterSortView2", "scrollToVisibleArea: selected tab view is null!", new Object[0]);
            return;
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        float f10 = iArr[0];
        float width2 = getWidth() + f10;
        View viewL = l(i10 > 0 ? i10 - 1 : i10);
        if (viewL != null) {
            int[] iArr2 = new int[2];
            viewL.getLocationOnScreen(iArr2);
            i11 = iArr2[0];
        } else {
            i11 = 0;
        }
        float f11 = i11;
        int i12 = i10 + 1;
        if (i12 < this.f12876i) {
            i10 = i12;
        }
        View viewL2 = l(i10);
        if (viewL2 != null) {
            int[] iArr3 = new int[2];
            viewL2.getLocationOnScreen(iArr3);
            width = viewL2.getWidth() + iArr3[0];
        } else {
            width = 0;
        }
        float f12 = width;
        float f13 = f11 < f10 ? f11 - f10 : 0.0f;
        if (f12 > width2) {
            f13 = f12 - width2;
        }
        Log.d("ScrollableFilterSortView2", S.e(f13, "scrollToVisibleArea: translateX = "), new Object[0]);
        if (z4) {
            smoothScrollBy((int) f13, 0);
        } else {
            scrollBy((int) f13, 0);
        }
    }

    public final void n(int i10, boolean z4) {
        this.f12877j = i10;
        m(i10, z4);
        Log.d("ScrollableFilterSortView2", "selectedIndex = " + i10 + " anim = " + z4, new Object[0]);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m(this.f12877j, false);
        Log.d("ScrollableFilterSortView2", "onSizeChanged: mSelectedIndex = " + this.f12877j, new Object[0]);
    }

    public void setSelectedIndex(int i10) {
        this.f12877j = i10;
        Log.d("ScrollableFilterSortView2", C0644w3.i("selectedIndex = ", i10), new Object[0]);
    }

    public void setTabSize(int i10) {
        this.f12876i = i10;
        Log.d("ScrollableFilterSortView2", C0644w3.i("setTabSize: tabSize = ", i10), new Object[0]);
    }
}
