package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class SlideMaskView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearGradient f16599a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f16600c;
    public float[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16601f;

    public SlideMaskView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16599a = null;
        this.b = new Paint();
    }

    public final void a(int i10, boolean z4) {
        boolean zH = Y.a.f10219f.h();
        if (z4) {
            this.f16601f = i10;
            this.f16600c = new int[]{Y.d.f10231c.a(R.color.slide_mask_mm, zH), Y.d.f10231c.a(R.color.transparent, true)};
            this.d = new float[]{0.0f, 1.0f};
            this.f16599a = new LinearGradient(0.0f, 0.0f, this.f16601f, 0.0f, this.f16600c, this.d, Shader.TileMode.CLAMP);
        } else {
            this.e = i10;
            this.d = new float[]{0.0f, 1.0f};
            this.f16600c = new int[]{Y.d.f10231c.a(R.color.transparent, true), Y.d.f10231c.a(R.color.slide_mask_mm, zH)};
            this.f16599a = new LinearGradient(0.0f, 0.0f, 0.0f, this.e, this.f16600c, this.d, Shader.TileMode.CLAMP);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.b.setShader(this.f16599a);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.b);
    }
}
