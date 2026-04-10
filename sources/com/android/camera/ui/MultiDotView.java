package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class MultiDotView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16468a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16469c;
    public float d;
    public float e;

    public MultiDotView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16468a = new Paint();
        this.b = new Paint();
        this.f16468a.setColor(getContext().getColor(Sb.b.alpha80_black));
        this.b.setColor(getContext().getColor(Sb.b.alpha20_black));
        this.f16468a.setAntiAlias(true);
        this.b.setAntiAlias(true);
        this.d = 20.0f;
        this.e = 60.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = (getWidth() - this.e) / 2.0f;
        canvas.drawCircle(width, getHeight() / 2.0f, this.d, this.f16469c == 0 ? this.f16468a : this.b);
        canvas.drawCircle(width + this.e, getHeight() / 2.0f, this.d, this.f16469c == 1 ? this.f16468a : this.b);
    }

    public void setDotRadius(float f10) {
        this.d = f10;
        this.e = f10 * 6.5f;
        invalidate();
    }
}
