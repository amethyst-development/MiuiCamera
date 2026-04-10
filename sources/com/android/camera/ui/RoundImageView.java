package com.android.camera.ui;

import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class RoundImageView extends AppCompatImageView {
    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.saveLayer(null, null, 31);
        super.onDraw(canvas);
        canvas.setDrawFilter(null);
        throw null;
    }

    public void setRoundRadius(float f10) {
    }
}
