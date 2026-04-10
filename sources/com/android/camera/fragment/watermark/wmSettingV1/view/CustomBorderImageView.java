package com.android.camera.fragment.watermark.wmSettingV1.view;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CustomBorderImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f15089a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15090c;
    public final float d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BitmapShader f15093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RectF f15094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public List<Object> f15095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Bitmap f15096k;

    public CustomBorderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 0;
        new ArrayList();
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f15089a = paint;
        paint.setAntiAlias(true);
        this.f15089a.setFilterBitmap(true);
        this.f15089a.setDither(true);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.b.setAntiAlias(true);
        this.b.setDither(true);
        this.b.setFilterBitmap(true);
        if (attributeSet == null) {
            this.f15090c = 20.0f;
            this.d = 10.0f;
        } else {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, E3.CustomBorderImageView);
            this.d = typedArrayObtainStyledAttributes.getDimension(2, this.d);
            this.f15090c = typedArrayObtainStyledAttributes.getDimension(1, this.f15090c);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int getBorderColor() {
        return this.e;
    }

    public Bitmap getRoundBackground() {
        return this.f15096k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.f15096k != null) {
            if (this.f15093h == null) {
                Bitmap bitmap = this.f15096k;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.f15093h = new BitmapShader(bitmap, tileMode, tileMode);
            }
            int width = this.f15096k.getWidth();
            int height = this.f15096k.getHeight();
            float width2 = getWidth() - this.d;
            float height2 = getHeight() - this.d;
            float f12 = width;
            float f13 = width2 / f12;
            float f14 = height;
            float f15 = height2 / f14;
            float fMax = Math.max(f13, f15);
            if (f13 > f15) {
                f11 = (height2 - (f14 * fMax)) * 0.5f;
                f10 = 0.0f;
            } else {
                f10 = (width2 - (f12 * fMax)) * 0.5f;
                f11 = 0.0f;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(fMax, fMax);
            float f16 = this.d;
            matrix.postTranslate(f10 + f16, f11 + f16);
            this.f15093h.setLocalMatrix(matrix);
            this.f15089a.setShader(this.f15093h);
            float f17 = this.d / 2.0f;
            RectF rectF = new RectF(f17, f17, getWidth() - (this.d / 2.0f), getHeight() - (this.d / 2.0f));
            float f18 = this.f15090c;
            canvas.drawRoundRect(rectF, f18, f18, this.f15089a);
        }
        float f19 = this.d;
        if (f19 > 0.0f) {
            this.b.setStrokeWidth(f19);
            this.b.setColor(this.e);
            int width3 = getWidth();
            int height3 = getHeight();
            if (this.f15094i == null || this.f15091f != width3 || this.f15092g != height3) {
                this.f15091f = width3;
                this.f15092g = height3;
                float f20 = this.d / 2.0f;
                this.f15094i = new RectF(f20, f20, this.f15091f - f20, this.f15092g - f20);
            }
            RectF rectF2 = this.f15094i;
            float f21 = this.f15090c;
            canvas.drawRoundRect(rectF2, f21, f21, this.b);
        }
    }

    public void setBitmapInfoList(List<Object> list) {
        this.f15095j = list;
        invalidate();
    }

    public void setBorderColor(int i10) {
        this.e = i10;
        invalidate();
    }

    public void setRoundBackground(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            this.f15096k = null;
            this.f15093h = null;
            invalidate();
        } else if (this.f15096k != bitmap) {
            this.f15096k = bitmap;
            this.f15093h = null;
            invalidate();
        }
    }
}
