package com.android.camera.ui;

import A.J2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class AfRegionsView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MeteringRectangle f15891a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f15892c;
    public float d;
    public final Matrix e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f15893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f15894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J2 f15895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15896i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f15897j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f15898k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Paint f15899l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f15900m;

    public AfRegionsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new Matrix();
        this.f15893f = new Matrix();
        this.f15894g = new Matrix();
        this.f15897j = new RectF();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setColor(-16711936);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(C3294f.b(1.0f));
        Paint paint2 = new Paint(this.b);
        this.f15899l = paint2;
        paint2.setColor(-1);
        this.f15900m = new Rect();
        this.f15895h = ((ActivityBase) context).B();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        if (this.f15898k) {
            canvas.save();
            getDrawingRect(this.f15900m);
            float fD = Wb.f.d("camera.preview.debug.debugPreviewAreaW", 1.0f);
            float fD2 = Wb.f.d("camera.preview.debug.debugPreviewAreaH", 1.0f);
            Rect rect2 = this.f15900m;
            if (rect2 == null) {
                rect = null;
            } else {
                float fExactCenterX = rect2.exactCenterX();
                float fExactCenterY = rect2.exactCenterY();
                float fWidth = (rect2.width() * fD) / 2.0f;
                float fHeight = (rect2.height() * fD2) / 2.0f;
                rect = new Rect((int) (fExactCenterX - fWidth), (int) (fExactCenterY - fHeight), (int) (fExactCenterX + fWidth), (int) (fExactCenterY + fHeight));
            }
            canvas.drawRect(rect, this.f15899l);
            canvas.restore();
        }
        if (this.f15891a == null) {
            return;
        }
        canvas.save();
        Rect rect3 = this.f15891a.getRect();
        RectF rectF = this.f15897j;
        rectF.set(rect3);
        this.f15893f.mapRect(rectF);
        this.e.mapRect(rectF);
        canvas.drawRect(rectF, this.b);
        canvas.restore();
    }

    public void setCameraDisplayOrientation(int i10) {
        this.f15896i = i10;
    }
}
