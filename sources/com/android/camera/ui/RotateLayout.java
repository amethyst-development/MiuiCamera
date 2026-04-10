package com.android.camera.ui;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class RotateLayout extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16512a;
    public View b;

    public RotateLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundResource(R.color.transparent);
    }

    public int getCurrentOrientation() {
        return this.f16512a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View childAt = getChildAt(0);
        this.b = childAt;
        childAt.setPivotX(0.0f);
        this.b.setPivotY(0.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int i16 = this.f16512a;
        if (i16 != 0) {
            if (i16 != 90) {
                if (i16 != 180) {
                    if (i16 != 270) {
                        return;
                    }
                }
            }
            this.b.layout(0, 0, i15, i14);
            return;
        }
        this.b.layout(0, 0, i14, i15);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int measuredWidth;
        int measuredHeight;
        int i12 = this.f16512a;
        if (i12 == 0) {
            measureChild(this.b, i10, i11);
            measuredWidth = this.b.getMeasuredWidth();
            measuredHeight = this.b.getMeasuredHeight();
        } else if (i12 == 90) {
            measureChild(this.b, i11, i10);
            measuredWidth = this.b.getMeasuredHeight();
            measuredHeight = this.b.getMeasuredWidth();
        } else if (i12 != 180) {
            if (i12 != 270) {
                measuredWidth = 0;
                measuredHeight = 0;
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        int i13 = this.f16512a;
        if (i13 == 0) {
            this.b.setTranslationX(0.0f);
            this.b.setTranslationY(0.0f);
        } else if (i13 == 90) {
            this.b.setTranslationX(0.0f);
            this.b.setTranslationY(measuredHeight);
        } else if (i13 == 180) {
            this.b.setTranslationX(measuredWidth);
            this.b.setTranslationY(measuredHeight);
        } else if (i13 == 270) {
            this.b.setTranslationX(measuredWidth);
            this.b.setTranslationY(0.0f);
        }
        this.b.setRotation(-this.f16512a);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
