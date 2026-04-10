package com.android.camera.ui;

import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class InnerSpringImageView extends AppCompatImageView {
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(null, null, 31);
        canvas.translate(0.0f, 0.0f);
        super.draw(canvas);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        throw null;
    }
}
