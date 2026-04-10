package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.android.camera.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0017J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001aH\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/android/camera/ui/EquipStreetThumbnailViewNew;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mPath", "Landroid/graphics/Path;", "mClearPaint", "Landroid/graphics/Paint;", "mOutRect", "Landroid/graphics/RectF;", "mInnerRect", "mRadius", "", "mStorkeWidth", "mPaint", "mBitmap", "Landroid/graphics/Bitmap;", "mPorterDuffXfermode", "Landroid/graphics/PorterDuffXfermode;", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "initRect", "width", "height", "drawBackground", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EquipStreetThumbnailViewNew extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f16127a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f16128c;
    public final float d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f16129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f16130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PorterDuffXfermode f16131h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EquipStreetThumbnailViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.l.f(context, "context");
        Path path = new Path();
        this.f16127a = path;
        Paint paint = new Paint(1);
        this.b = new RectF();
        this.f16128c = new RectF();
        setLayerType(1, null);
        this.f16131h = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.d = getResources().getDimensionPixelSize(R.dimen.bd0);
        this.e = getResources().getDimensionPixelSize(R.dimen.bcx);
        path.setFillType(Path.FillType.EVEN_ODD);
        Paint paint2 = new Paint(1);
        this.f16129f = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(context.getResources().getColor(R.color.black, null));
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        int i10;
        int i11;
        kotlin.jvm.internal.l.f(canvas, "canvas");
        Drawable drawable = getDrawable();
        RectF rectF = this.f16128c;
        kotlin.jvm.internal.l.c(rectF);
        float fWidth = rectF.width();
        kotlin.jvm.internal.l.c(rectF);
        float fHeight = rectF.height();
        if (drawable == null || !(drawable instanceof BitmapDrawable)) {
            super.onDraw(canvas);
            return;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f10 = height;
        float f11 = width;
        if (fHeight / fWidth > f10 / f11) {
            i11 = (int) ((fWidth * f10) / fHeight);
            i10 = height;
        } else {
            i10 = (int) ((fHeight * f11) / fWidth);
            i11 = width;
        }
        Bitmap bitmap2 = this.f16130g;
        if (bitmap2 != null) {
            kotlin.jvm.internal.l.c(bitmap2);
            if (!bitmap2.isRecycled()) {
                Bitmap bitmap3 = this.f16130g;
                kotlin.jvm.internal.l.c(bitmap3);
                bitmap3.recycle();
            }
        }
        this.f16130g = Bitmap.createBitmap(bitmap, (width - i11) / 2, (height - i10) / 2, i11, i10);
        Paint paint = this.f16129f;
        if (paint != null) {
            canvas.drawPath(this.f16127a, paint);
        }
        int iSaveLayer = canvas.saveLayer(this.b, null);
        kotlin.jvm.internal.l.c(paint);
        float f12 = this.d;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        kotlin.jvm.internal.l.c(paint);
        paint.setXfermode(this.f16131h);
        Bitmap bitmap4 = this.f16130g;
        kotlin.jvm.internal.l.c(bitmap4);
        kotlin.jvm.internal.l.c(rectF);
        canvas.drawBitmap(bitmap4, (Rect) null, rectF, paint);
        kotlin.jvm.internal.l.c(paint);
        paint.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (View.MeasureSpec.getMode(widthMeasureSpec) != 1073741824) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(size, size2);
        RectF rectF = this.b;
        rectF.set(getPaddingLeft(), getPaddingTop(), size - getPaddingRight(), size2 - getPaddingTop());
        RectF rectF2 = this.f16128c;
        float f10 = rectF.left;
        float f11 = this.e;
        rectF2.set(f10 + f11, rectF.top + f11, rectF.right - f11, rectF.bottom - f11);
        Path path = this.f16127a;
        path.reset();
        RectF rectF3 = new RectF(rectF);
        Path.Direction direction = Path.Direction.CW;
        float f12 = this.d;
        path.addRoundRect(rectF3, f12, f12, direction);
        path.close();
        path.addRoundRect(new RectF(rectF2), f12, f12, direction);
        path.close();
    }
}
