package com.android.camera.ui;

import A.C0542c0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class BatteryView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f15954a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15955c;
    public final Drawable d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15958h;

    public BatteryView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15954a = 0.5f;
        this.d = context.getResources().getDrawable(R.drawable.ic_vector_battery_view, null);
        this.f15956f = context.getResources().getColor(R.color.auto_hibernation_battery_charging, null);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setColor(this.f15956f);
        this.b = context.getResources().getDimensionPixelSize(R.dimen.bbh);
        this.f15955c = context.getResources().getDimensionPixelSize(R.dimen.bbi);
        this.f15957g = context.getResources().getDimensionPixelSize(R.dimen.bbj);
        this.f15958h = context.getResources().getDimensionPixelSize(R.dimen.bbg);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = (getWidth() / 2) - (this.f15957g / 2);
        int height = getHeight() / 2;
        int i10 = this.f15958h;
        int i11 = height - (i10 / 2);
        this.d.setBounds(width, i11, this.f15957g + width, i10 + i11);
        this.d.draw(canvas);
        int i12 = this.f15958h;
        int i13 = this.b;
        int i14 = this.f15955c;
        canvas.drawRect(width + i13, C0542c0.d(1.0f, this.f15954a, (i12 - i13) - i14, i14 + i11), (width + this.f15957g) - i13, (i11 + i12) - i13, this.e);
    }
}
