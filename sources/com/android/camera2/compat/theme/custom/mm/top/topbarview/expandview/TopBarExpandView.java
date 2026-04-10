package com.android.camera2.compat.theme.custom.mm.top.topbarview.expandview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class TopBarExpandView extends ViewGroup {
    private int EXPAND_VIEW_MARGIN_HORIZONTAL;
    private TopBarExpandAdapter mExpandAdapter;
    private int mHeightMeasureSpec;
    private boolean mIsLayout;
    private LayoutCallable mLayoutCallable;
    private int mWidthMeasureSpec;

    public interface LayoutCallable {
        void onLayoutFinish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TopBarExpandView(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ViewGroup.MarginLayoutParams generateMarginLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    private int getMeasurementHeightMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getMeasurementWithMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    private void layoutWithMargins(View view, int i10, int i11, int i12) {
        int paddingLeft = getPaddingLeft() + i12 + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
        int measuredHeight = ((getMeasuredHeight() - i11) / 2) + getPaddingTop();
        view.layout(paddingLeft, measuredHeight, i10 + paddingLeft, view.getMeasuredHeight() + measuredHeight);
    }

    private void measureChildWithMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(this.mWidthMeasureSpec, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(this.mHeightMeasureSpec, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
    }

    public void notifyDataChanged(boolean z4) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            TopBarExpandAdapter topBarExpandAdapter = this.mExpandAdapter;
            if (topBarExpandAdapter == null) {
                return;
            }
            topBarExpandAdapter.onBindView(childAt, i10, z4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        if (this.mExpandAdapter == null || !this.mIsLayout) {
            return;
        }
        int measuredWidth = -1;
        int i14 = 0;
        for (int i15 = 0; i15 < this.mExpandAdapter.getItemCount(); i15++) {
            View viewOnCreateView = this.mExpandAdapter.onCreateView(this);
            ViewGroup.LayoutParams layoutParams = viewOnCreateView.getLayoutParams();
            if (layoutParams == null) {
                viewOnCreateView.setLayoutParams(generateMarginLayoutParams());
            } else if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                viewOnCreateView.setLayoutParams(generateMarginLayoutParams(layoutParams));
            }
            this.mExpandAdapter.onBindView(viewOnCreateView, i15, true);
            addView(viewOnCreateView);
            measureChildWithMargins(viewOnCreateView);
            int measurementWithMargins = getMeasurementWithMargins(viewOnCreateView);
            int measurementHeightMargins = getMeasurementHeightMargins(viewOnCreateView);
            if (measuredWidth < 0) {
                measuredWidth = (((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.mExpandAdapter.getItemCount() * measurementWithMargins)) / (this.mExpandAdapter.getItemCount() * 2);
            }
            int i16 = i14 + measuredWidth;
            layoutWithMargins(viewOnCreateView, measurementWithMargins, measurementHeightMargins, i16);
            i14 = i16 + measurementWithMargins + measuredWidth;
        }
        LayoutCallable layoutCallable = this.mLayoutCallable;
        if (layoutCallable != null) {
            layoutCallable.onLayoutFinish();
        }
        this.mIsLayout = false;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.mWidthMeasureSpec = i10;
        this.mHeightMeasureSpec = i11;
    }

    public void setAdapter(TopBarExpandAdapter topBarExpandAdapter) {
        this.mExpandAdapter = topBarExpandAdapter;
        this.mIsLayout = true;
        requestLayout();
    }

    public void setLayoutCallable(LayoutCallable layoutCallable) {
        this.mLayoutCallable = layoutCallable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TopBarExpandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsLayout = true;
        this.EXPAND_VIEW_MARGIN_HORIZONTAL = getResources().getDimensionPixelSize(R.dimen.dq4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ViewGroup.MarginLayoutParams generateMarginLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }
}
