package com.android.camera.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class CircleImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16015a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16016c;

    public CircleImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sb.i.CircleImageView);
        this.f16016c = typedArrayObtainStyledAttributes.getDimensionPixelSize(Sb.i.CircleImageView_innerRadius, getResources().getDimensionPixelSize(Sb.c.circle_inner_radius));
        typedArrayObtainStyledAttributes.getDimensionPixelSize(Sb.i.CircleImageView_outerRadius, getResources().getDimensionPixelSize(Sb.c.circle_outer_radius));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f16015a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.f16016c, this.f16015a);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }
}
