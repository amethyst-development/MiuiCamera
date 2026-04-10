package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityLineDrawer extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16514a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f16515c;
    public Paint d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16517g;

    public SecurityLineDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16514a = 1895825407;
        this.b = 637534208;
        this.e = 2.0f;
        this.f16516f = 0.0f;
        this.f16517g = 3.0f;
        this.e = context.getResources().getDimensionPixelSize(R.dimen.dbo);
        this.f16516f = context.getResources().getDimensionPixelSize(R.dimen.dbq);
        this.f16517g = context.getResources().getDimensionPixelSize(R.dimen.dbp);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (com.android.camera.data.data.h.K0()) {
            double width = getWidth() - 1;
            double d = width * 0.05d;
            float f10 = (float) d;
            double height = getHeight() - 1;
            double d10 = height - (0.05d * height);
            float f11 = (float) d10;
            double d11 = this.e;
            double d12 = height - (height * 0.95d);
            float f12 = (float) d12;
            canvas.drawRect(f10, f11, (float) (d + d11), f12, this.f16515c);
            double d13 = width * 0.95d;
            float f13 = (float) d13;
            canvas.drawRect(f13, f11, (float) (d13 + d11), f12, this.f16515c);
            canvas.drawRect(f10, f11, f13, (float) (d10 + d11), this.f16515c);
            canvas.drawRect(f10, f12, f13, (float) (d12 + d11), this.f16515c);
            double d14 = this.f16516f;
            double d15 = this.f16517g;
            canvas.drawRect((float) (d - d14), f11, (float) (d + d15), f12, this.d);
            float f14 = (float) (d13 - d14);
            canvas.drawRect(f14, f11, (float) (d13 + d15), f12, this.d);
            canvas.drawRect(f10, f11, f14, (float) (d10 + d15), this.d);
            canvas.drawRect(f10, f12, f14, (float) (d12 + d15), this.d);
        }
        invalidate();
        super.onDraw(canvas);
    }
}
