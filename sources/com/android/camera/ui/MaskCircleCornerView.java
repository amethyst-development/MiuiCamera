package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class MaskCircleCornerView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16417a;
    public final PorterDuffXfermode b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16418c;
    public float d;
    public float e;

    public MaskCircleCornerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.f16417a = paint;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f16417a.setStyle(Paint.Style.FILL);
        this.b = new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.f16417a);
        canvas.drawRoundRect(0.0f, this.f16418c + 0.0f, getWidth() - this.d, getHeight() - this.e, 15.0f, 15.0f, this.f16417a);
        this.f16417a.setXfermode(this.b);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f16417a);
        this.f16417a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }
}
