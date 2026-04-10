package com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget;

import A.E3;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class CustomCircleIcon extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f19504a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19505c;
    public final int d;
    public Boolean e;

    public CustomCircleIcon(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = Boolean.FALSE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.CircleImageView);
        this.f19505c = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, C3294f.b(17.67f));
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, C3294f.b(22.33f));
        typedArrayObtainStyledAttributes.recycle();
        this.f19504a = new Paint();
        this.b = new Paint();
        this.f19504a.setAntiAlias(true);
        this.f19504a.setStyle(Paint.Style.FILL);
        this.b.setAntiAlias(true);
        this.b.setStrokeWidth(6.0f);
        this.b.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        canvas.drawCircle(width, height, this.f19505c, this.f19504a);
        if (this.e.booleanValue()) {
            canvas.drawCircle(width, height, this.d, this.b);
        }
    }

    public void setColor(int i10) {
        this.f19504a.setColor(i10);
        this.b.setColor(i10);
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z4) {
        super.setSelected(z4);
        this.e = Boolean.valueOf(z4);
    }
}
