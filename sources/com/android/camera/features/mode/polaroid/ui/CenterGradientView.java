package com.android.camera.features.mode.polaroid.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class CenterGradientView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f13169a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f13170c;
    public int d;
    public int e;

    public CenterGradientView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13169a = new Paint();
        this.f13170c = new Paint();
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.d == 0) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int i10 = (width - this.e) / 2;
        float f10 = i10;
        int i11 = this.d;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f13169a.setShader(new LinearGradient(f10, 0.0f, 0.0f, 0.0f, i11, 0, tileMode));
        this.b.setColor(this.d);
        float f11 = width - i10;
        float f12 = width;
        this.f13170c.setShader(new LinearGradient(f11, 0.0f, f12, 0.0f, this.d, 0, tileMode));
        float f13 = height;
        canvas.drawRect(0.0f, 0.0f, f10, f13, this.f13169a);
        canvas.drawRect(f10, 0.0f, f11, f13, this.b);
        canvas.drawRect(f10, 0.0f, f12, f13, this.f13170c);
    }

    public void setPictureWidth(int i10) {
        this.e = i10;
    }
}
