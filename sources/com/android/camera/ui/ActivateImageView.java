package com.android.camera.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivateImageView extends AppCompatImageView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActivateImageView(Context context) {
        super(context);
    }

    public abstract void setActiveOrColorFilter(boolean z4, @ColorInt int i10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @JacocoForceIgnore
    public ActivateImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @JacocoForceIgnore
    public ActivateImageView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
