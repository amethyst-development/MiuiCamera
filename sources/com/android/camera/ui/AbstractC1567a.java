package com.android.camera.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: renamed from: com.android.camera.ui.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1567a extends View {
    public static final String TAG = "BaseDragLayoutBar";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public AbstractC1567a(Context context) {
        super(context);
    }

    public abstract void setFlatEnable(boolean z4);

    public abstract void showWithAnim(boolean z4);

    @UiThread
    public abstract boolean start(int i10);

    public abstract void updateBgColor();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AbstractC1567a(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @JacocoForceIgnore
    public AbstractC1567a(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
