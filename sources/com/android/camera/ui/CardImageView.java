package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.camera.jacoco.JacocoForceIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class CardImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f16008a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f16009c;
    public final Path d;

    @JacocoForceIgnore
    public CardImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16009c = new Path();
        this.d = new Path();
    }

    public final void a(Rect rect, float f10, int i10) {
        this.f16008a = f10;
        this.b = i10;
        this.f16009c.reset();
        Path path = this.f16009c;
        RectF rectF = new RectF(new Rect(0, 0, rect.width(), rect.height()));
        Path.Direction direction = Path.Direction.CW;
        path.addRect(rectF, direction);
        this.d.reset();
        Path path2 = this.d;
        RectF rectF2 = new RectF(new Rect(0, 0, rect.width(), rect.height()));
        float f11 = this.f16008a;
        path2.addRoundRect(rectF2, f11, f11, direction);
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f16008a > 0.0f) {
            canvas.clipPath(this.f16009c);
            canvas.clipOutPath(this.d);
            canvas.drawColor(this.b);
        }
    }
}
