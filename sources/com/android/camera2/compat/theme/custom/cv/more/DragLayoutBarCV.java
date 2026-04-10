package com.android.camera2.compat.theme.custom.cv.more;

import N.a;
import Y.d;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.AbstractC1567a;
import io.reactivex.Completable;

/* JADX INFO: loaded from: classes2.dex */
public class DragLayoutBarCV extends AbstractC1567a {
    private float mAlpha;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public DragLayoutBarCV(Context context) {
        super(context);
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void setFlatEnable(boolean z4) {
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void showWithAnim(boolean z4) {
        if (z4) {
            Completable.create(new a(this, this.mAlpha)).subscribe();
        } else {
            setVisibility(0);
        }
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public boolean start(int i10) {
        return false;
    }

    @Override // com.android.camera.ui.AbstractC1567a
    public void updateBgColor() {
        int iA = d.f10231c.a(R.color.mode_select_popup_bar_color_cv, Y.a.f10219f.h());
        this.mAlpha = Color.alpha(iA) / 255.0f;
        int iArgb = Color.argb(255, Color.red(iA), Color.green(iA), Color.blue(iA));
        setAlpha(this.mAlpha);
        setBackgroundColor(iArgb);
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DragLayoutBarCV(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @JacocoForceIgnore
    public DragLayoutBarCV(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
