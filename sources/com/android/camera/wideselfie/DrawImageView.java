package com.android.camera.wideselfie;

import A.O;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class DrawImageView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17239a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17240c;
    public Rect d;
    public Bitmap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f17241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f17242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f17243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17247l;

    public DrawImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = null;
        this.e = null;
        this.f17241f = null;
        this.f17242g = new Paint();
        Paint paint = new Paint();
        this.f17243h = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimension(R.dimen.e0m));
    }

    public final void a(Bitmap bitmap, Rect rect, Rect rect2) {
        int i10;
        int i11;
        this.e = bitmap;
        if (rect != null) {
            Rect rect3 = new Rect();
            if (this.f17239a) {
                i10 = this.f17245j / 2;
                if (this.b) {
                    rect3.top = rect.top;
                    rect3.bottom = rect.bottom;
                    if (this.f17240c == 90) {
                        rect3.left = rect.left;
                        rect3.right = rect.right;
                    } else {
                        int i12 = this.f17247l - rect.right;
                        rect3.left = i12;
                        rect3.right = rect.width() + i12;
                    }
                } else {
                    rect3.left = rect.top;
                    rect3.top = rect.left;
                    rect3.right = rect.bottom;
                    rect3.bottom = rect.right;
                }
            } else {
                i10 = this.f17244i / 2;
                int i13 = this.f17246k - rect.bottom;
                rect3.left = i13;
                rect3.top = rect.left;
                rect3.right = rect.height() + i13;
                rect3.bottom = rect.right;
            }
            rect3.offset(i10, i10);
            this.d = rect3;
            Log.d("DrawImageView", "convertImageRect src = " + rect + ", dest = " + this.d, new Object[0]);
            Rect rect4 = new Rect();
            if (!this.f17239a) {
                i11 = this.f17244i / 2;
                int i14 = (this.f17246k - rect2.bottom) - 1;
                rect4.left = i14;
                rect4.top = 0;
                rect4.right = rect2.height() + i14 + 1;
                rect4.bottom = this.f17245j + 1;
            } else if (this.b) {
                i11 = this.f17245j / 2;
                rect4.top = 0;
                rect4.bottom = this.f17244i + 1;
                if (this.f17240c == 90) {
                    rect4.left = rect2.left - 1;
                    rect4.right = rect2.right + 1;
                } else {
                    int i15 = (this.f17247l - rect2.right) - 1;
                    rect4.left = i15;
                    rect4.right = rect2.width() + i15 + 1;
                }
            } else {
                int i16 = this.f17245j;
                i11 = (i16 / 2) + 1;
                rect4.left = 0;
                int i17 = (((this.f17247l - 2) - i16) / 2) + (rect2.left - 1);
                rect4.top = i17;
                rect4.right = this.f17244i + 1;
                rect4.bottom = rect2.width() + i17 + 1;
            }
            rect4.offset(i11, i11);
            this.f17241f = rect4;
            rect4.inset(2, 2);
            Log.d("DrawImageView", "convertBorderRect src = " + rect2 + ", dest = " + this.f17241f, new Object[0]);
        }
        invalidate();
    }

    public final void b(boolean z4) {
        this.f17239a = z4;
        Log.d("DrawImageView", O.b("updateOrientation: isLandscape=", z4), new Object[0]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        Bitmap bitmap = this.e;
        if (bitmap == null || (rect = this.d) == null) {
            return;
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f17242g);
        Rect rect2 = this.f17241f;
        if (rect2 != null) {
            canvas.drawRect(rect2, this.f17243h);
        }
        Bitmap bitmap2 = this.e;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.e.recycle();
        this.e = null;
    }

    public void setBorderColor(int i10) {
        this.f17243h.setColor(i10);
    }
}
