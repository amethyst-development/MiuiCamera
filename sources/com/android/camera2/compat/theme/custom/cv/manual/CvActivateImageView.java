package com.android.camera2.compat.theme.custom.cv.manual;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ActivateImageView;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class CvActivateImageView extends ActivateImageView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CvActivateImageView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean isActivated() {
        return super.isActivated();
    }

    @Override // com.android.camera.ui.ActivateImageView
    public void setActiveOrColorFilter(boolean z4, int i10) {
        setActivated(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CvActivateImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CvActivateImageView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
