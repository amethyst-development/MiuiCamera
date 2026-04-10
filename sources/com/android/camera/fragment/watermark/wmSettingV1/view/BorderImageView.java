package com.android.camera.fragment.watermark.wmSettingV1.view;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.internal.view.SupportMenu;

/* JADX INFO: loaded from: classes2.dex */
public class BorderImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f15087a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f15088c;
    public float d;
    public int e;

    public BorderImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f15087a = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.b.setAntiAlias(true);
        if (attributeSet == null) {
            this.f15088c = 20.0f;
            this.d = 10.0f;
            this.e = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, E3.BorderImageView);
            this.d = typedArrayObtainStyledAttributes.getDimension(2, this.d);
            this.f15088c = typedArrayObtainStyledAttributes.getDimension(1, this.f15088c);
            int color = typedArrayObtainStyledAttributes.getColor(0, SupportMenu.CATEGORY_MASK);
            typedArrayObtainStyledAttributes.recycle();
            this.e = color;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled()) {
            bitmap = null;
        }
        if (bitmap != null) {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f15087a.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            float f10 = this.d;
            RectF rectF = new RectF(f10 / 2.0f, f10 / 2.0f, getWidth() - (this.d / 2.0f), getHeight() - (this.d / 2.0f));
            float f11 = this.f15088c;
            canvas.drawRoundRect(rectF, f11, f11, this.f15087a);
            float f12 = this.d;
            if (f12 > 0.0f) {
                this.b.setStrokeWidth(f12);
                this.b.setColor(this.e);
                float f13 = this.d;
                RectF rectF2 = new RectF(f13 / 2.0f, f13 / 2.0f, getWidth() - (this.d / 2.0f), getHeight() - (this.d / 2.0f));
                float f14 = this.f15088c;
                canvas.drawRoundRect(rectF2, f14, f14, this.b);
            }
        }
    }

    public void setBorderColor(int i10) {
        this.e = i10;
        invalidate();
    }

    public void setBorderWidth(float f10) {
        this.d = f10;
        invalidate();
    }

    public void setCornerRadius(float f10) {
        this.f15088c = f10;
        invalidate();
    }
}
