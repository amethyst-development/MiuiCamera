package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class AdaptiveMarqueeTextView extends AdaptiveTextView {
    @JacocoForceIgnore
    public AdaptiveMarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView
    public final boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (getVisibility() == 0) {
            onVisibilityAggregated(false);
            onVisibilityAggregated(true);
        }
        return frame;
    }
}
