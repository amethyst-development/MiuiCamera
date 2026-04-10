package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class EquipStreetThumbnailView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16115a;

    @ColorInt
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ColorInt
    public final int f16116c;

    @ColorInt
    public final int d;

    @ColorInt
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PorterDuffXfermode f16117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f16118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f16119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f16124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f16126o;

    @SuppressLint({"WrongConstant"})
    public EquipStreetThumbnailView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayerType(1, null);
        this.f16119h = new Rect();
        this.f16117f = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.b = context.getResources().getColor(R.color.equip_street_bg_thumbnail_1_color, null);
        this.f16116c = context.getResources().getColor(R.color.equip_street_bg_thumbnail_2_color, null);
        this.d = context.getResources().getColor(R.color.equip_street_bg_thumbnail_3_color, null);
        this.e = context.getResources().getColor(R.color.equip_street_bg_thumbnail_4_color, null);
        this.f16120i = context.getResources().getDimensionPixelSize(R.dimen.bre);
        this.f16121j = context.getResources().getDimensionPixelSize(R.dimen.brf);
        this.f16122k = context.getResources().getDimensionPixelSize(R.dimen.brg);
        this.f16123l = context.getResources().getDimensionPixelSize(R.dimen.brh);
        this.f16124m = context.getResources().getDimensionPixelSize(R.dimen.bri);
        this.f16125n = context.getResources().getDimensionPixelSize(R.dimen.brj);
        Paint paint = new Paint(1);
        this.f16115a = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public final void a(@NonNull Canvas canvas) {
        this.f16115a.setColor(this.b);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, getWidth() / 2, this.f16115a);
        this.f16115a.setColor(this.f16116c);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - this.f16120i, this.f16115a);
        this.f16115a.setColor(this.d);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - this.f16121j, this.f16115a);
        this.f16115a.setColor(this.e);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - this.f16122k, this.f16115a);
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        Drawable drawable = getDrawable();
        int iWidth = this.f16119h.width();
        int iHeight = this.f16119h.height();
        if (drawable != null) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (iHeight / iWidth > height / width) {
                i11 = (iWidth * height) / iHeight;
                i10 = height;
            } else {
                i10 = (iHeight * width) / iWidth;
                i11 = width;
            }
            Bitmap bitmap2 = this.f16126o;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.f16126o.recycle();
            }
            this.f16126o = Bitmap.createBitmap(bitmap, (width - i11) / 2, (height - i10) / 2, i11, i10);
            a(canvas);
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            Rect rect = this.f16119h;
            canvas.drawRoundRect(rect.left, rect.top, rect.right, rect.bottom, this.f16124m, this.f16125n, this.f16115a);
            this.f16115a.setXfermode(this.f16117f);
            canvas.drawBitmap(this.f16126o, (Rect) null, this.f16119h, this.f16115a);
            this.f16115a.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        } else {
            a(canvas);
        }
        canvas.drawBitmap(this.f16118g, (Rect) null, this.f16119h, this.f16115a);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        setMeasuredDimension(size, size2);
        int i14 = this.f16122k;
        int i15 = (i14 / 2) + i14;
        Rect rect = this.f16119h;
        int i16 = this.f16123l;
        rect.set(i16, i15, size - i16, size2 - i15);
        int iWidth = this.f16119h.width();
        int iHeight = this.f16119h.height();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.equipstreet_thumbnail_bg);
        int width = bitmapDecodeResource.getWidth();
        int height = bitmapDecodeResource.getHeight();
        if (iHeight / iWidth > height / width) {
            i13 = (iWidth * height) / iHeight;
            i12 = height;
        } else {
            i12 = (iHeight * width) / iWidth;
            i13 = width;
        }
        this.f16118g = Bitmap.createBitmap(bitmapDecodeResource, (width - i13) / 2, (height - i12) / 2, i13, i12);
        bitmapDecodeResource.recycle();
    }
}
