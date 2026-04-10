package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.ui.ColorImageView;

/* JADX INFO: loaded from: classes2.dex */
public class VideoQualityFpsColorImageView extends ColorImageView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VideoQualityFpsColorImageView(Context context) {
        super(context);
    }

    public int getAnimateLeft() {
        return ((View) getParent()).getLeft() + getLeft();
    }

    public int getAnimateTop() {
        return ((View) getParent()).getTop() + getTop();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VideoQualityFpsColorImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VideoQualityFpsColorImageView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
