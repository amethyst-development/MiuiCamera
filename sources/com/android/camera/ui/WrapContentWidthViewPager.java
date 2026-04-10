package com.android.camera.ui;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class WrapContentWidthViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16772a;
    public float b;

    public WrapContentWidthViewPager(@NonNull Context context) {
        super(context, null);
        this.f16772a = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if (motionEvent.getAction() == 0) {
                this.b = motionEvent.getX();
            }
            if (getChildCount() == 1 || getCurrentItem() != 0 || motionEvent.getAction() != 2 || Math.abs(motionEvent.getX() - this.b) <= this.f16772a) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return true;
        } catch (IllegalArgumentException e) {
            Log.e("WrapContentWidthViewPager", e.getMessage(), e);
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            childAt.measure(i10, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = childAt.getMeasuredWidth();
            if (measuredWidth > i12) {
                i12 = measuredWidth;
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
    }
}
