package com.android.camera.fragment.watermark.wmSettingV1.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import miuix.visual.check.BorderLayout;
import miuix.visual.check.VisualCheckBox;

/* JADX INFO: loaded from: classes2.dex */
public class WatermarkItemCheckBox extends VisualCheckBox {
    public BorderLayout d;

    public WatermarkItemCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // miuix.visual.check.VisualCheckBox, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setBorderLayout(BorderLayout borderLayout) {
        this.d = borderLayout;
    }

    @Override // miuix.visual.check.VisualCheckBox
    public void setChecked(boolean z4) {
        super.setChecked(z4);
    }
}
