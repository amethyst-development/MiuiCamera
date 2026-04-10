package miuix.appcompat.internal.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class NestedScrollViewExpander extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f25515a;
    public int b;

    public NestedScrollViewExpander(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i15 = (((((i12 - i10) - measuredWidth) / 2) + i10) + marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
            int i16 = marginLayoutParams.topMargin + i11;
            childAt.layout(i15, i16, measuredWidth + i15, i16 + measuredHeight);
            i11 = i11 + marginLayoutParams.topMargin + measuredHeight + marginLayoutParams.bottomMargin;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredHeight;
        View view;
        int mode = View.MeasureSpec.getMode(this.b);
        if (mode == 0) {
            mode = Integer.MIN_VALUE;
        }
        int i12 = mode;
        int size = View.MeasureSpec.getSize(i10);
        int childCount = getChildCount();
        int measuredHeight2 = 0;
        boolean z4 = false;
        boolean z7 = false;
        int measuredHeight3 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                if (this.f25515a != childAt) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                    view = childAt;
                    measureChildWithMargins(childAt, i10, 0, i11, 0);
                    measuredHeight2 += view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    if (view.getId() == C3113a.h.contentView) {
                        measuredHeight3 = view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                        z4 = true;
                    }
                } else {
                    view = childAt;
                }
                if (view.getId() == C3113a.h.buttonPanel) {
                    z7 = true;
                }
            }
        }
        int size2 = View.MeasureSpec.getSize(this.b);
        int minimumHeight = size2 - measuredHeight2;
        View view2 = this.f25515a;
        if (view2 == null || view2.getVisibility() == 8) {
            measuredHeight = 0;
        } else {
            if (minimumHeight < this.f25515a.getMinimumHeight()) {
                minimumHeight = this.f25515a.getMinimumHeight();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f25515a.getLayoutParams();
            if (!z4 || z7 || measuredHeight3 < size2) {
                measureChildWithMargins(this.f25515a, i10, 0, View.MeasureSpec.makeMeasureSpec(minimumHeight, i12), 0);
            } else {
                measureChildWithMargins(this.f25515a, i10, 0, i11, 0);
            }
            measuredHeight = this.f25515a.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
        }
        setMeasuredDimension(size, measuredHeight + measuredHeight2);
    }

    public void setExpandView(View view) {
        this.f25515a = view;
    }

    public void setParentHeightMeasureSpec(int i10) {
        this.b = i10;
    }
}
