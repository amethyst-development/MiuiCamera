package com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes6.dex */
public class CustomRadiusImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f19508a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f19509c;

    public CustomRadiusImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19508a = new Path();
        this.b = new RectF();
        float dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.bqd);
        this.f19509c = new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize};
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.f19508a;
        path.reset();
        path.addRoundRect(rectF, this.f19509c, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }
}
