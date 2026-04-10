package com.android.camera.ui;

import A.J2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.log.LogC;

/* JADX INFO: loaded from: classes2.dex */
public class AutoFocusGridView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15907a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f15908c;
    public final Paint d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f15911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f15912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J2 f15913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f15914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f15915l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f15916m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f15917n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Matrix f15918o;

    public AutoFocusGridView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15915l = new RectF();
        this.f15916m = new Matrix();
        this.f15917n = new Matrix();
        this.f15918o = new Matrix();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dqg);
        this.e = context.getResources().getDimensionPixelSize(R.dimen.dqh);
        this.f15909f = context.getResources().getDimensionPixelSize(R.dimen.dqe);
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setColor(-12778);
        Paint paint2 = this.b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.b.setStrokeWidth(this.f15909f);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f15913j = ((ActivityBase) context).B();
        Paint paint3 = new Paint();
        this.f15908c = paint3;
        paint3.setAntiAlias(true);
        this.f15908c.setColor(Color.parseColor("#26000000"));
        this.f15908c.setStyle(style);
        float f10 = dimensionPixelSize;
        this.f15908c.setStrokeWidth(f10);
        Paint paint4 = new Paint(this.f15908c);
        this.d = paint4;
        paint4.setStrokeWidth(f10 + 2.0f);
        this.d.setColor(0);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f15914k = new Rect();
        this.f15915l = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f15914k == null || this.f15910g) {
            return;
        }
        canvas.save();
        Rect rect = this.f15914k;
        RectF rectF = this.f15915l;
        rectF.set(rect);
        this.f15917n.mapRect(rectF);
        this.f15916m.mapRect(rectF);
        LogC.v("AutoFocusGridView", "transToViewRect: requestRect = " + rect + ", resultRectF  = " + rectF, new Object[0]);
        RectF rectF2 = this.f15915l;
        float fCenterX = rectF2.centerX();
        float fCenterY = rectF2.centerY();
        float f10 = (float) this.e;
        rectF2.set(fCenterX - f10, fCenterY - f10, fCenterX + f10, fCenterY + f10);
        canvas.drawRect(this.f15915l, this.b);
        canvas.restore();
    }

    public void setCameraDisplayOrientation(int i10) {
        this.f15907a = i10;
    }

    public void setSkipDraw(boolean z4) {
        this.f15910g = z4;
    }
}
