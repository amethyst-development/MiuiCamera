package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import A.N2;
import Eg.J;
import We.s;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.github.chrisbanes.photoview.PhotoView;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 '2\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u0004\u0018\u00010!J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020!R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmIconCropView;", "Lcom/github/chrisbanes/photoview/PhotoView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mCropRadius", "", "mViewRectF", "Landroid/graphics/RectF;", "mOutputClipCirclePaint", "Landroid/graphics/Paint;", "mCircleBorderPaint", "mBackgroundPaint", "mXfermode", "Landroid/graphics/Xfermode;", "mOutputClip", "", "mFirstDraw", "showImage", "", "uri", "Landroid/net/Uri;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "init", "setViewRect", "setImageCropScale", "getBitmapFromUri", "Landroid/graphics/Bitmap;", "getInSampleSize", "", "getCropRectImage", "getCircleBitmap", "bitmap", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmIconCropView extends PhotoView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f15202c;
    public final RectF d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PorterDuffXfermode f15205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15207j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WmIconCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l.f(context, "context");
        this.f15207j = true;
        boolean z4 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.d = new RectF();
        this.f15202c = getResources().getDimensionPixelSize(R.dimen.bhz);
        Paint paint = new Paint();
        this.f15203f = paint;
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = this.f15203f;
        l.c(paint2);
        paint2.setStrokeWidth(3.0f);
        Paint paint3 = this.f15203f;
        l.c(paint3);
        paint3.setAntiAlias(true);
        Paint paint4 = this.f15203f;
        l.c(paint4);
        paint4.setColor(z4 ? -1 : ViewCompat.MEASURED_STATE_MASK);
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.f15204g = paint6;
        paint6.setColor(z4 ? -1728053248 : getResources().getColor(R.color.white_alpha_60, null));
        this.f15205h = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final int a(Uri uri) {
        int iMax = 1;
        try {
            InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                int i10 = options.outHeight;
                iMax = (int) Math.max(options.outWidth / C3294f.f28104j, i10 / C3294f.f28105k);
                s sVar = s.f9920a;
                J.b(inputStreamOpenInputStream, null);
            } finally {
            }
        } catch (IOException e) {
            Log.e("WmIconCropView", N2.g("getInSampleSize exception: ", e.getMessage()), new Object[0]);
        }
        return iMax;
    }

    public final Bitmap getCropRectImage() {
        this.f15206i = true;
        destroyDrawingCache();
        setDrawingCacheEnabled(true);
        buildDrawingCache();
        Bitmap drawingCache = getDrawingCache();
        this.f15206i = false;
        if (drawingCache == null) {
            return null;
        }
        RectF rectF = this.d;
        l.c(rectF);
        int i10 = (int) rectF.left;
        RectF rectF2 = this.d;
        l.c(rectF2);
        int i11 = (int) rectF2.top;
        RectF rectF3 = this.d;
        l.c(rectF3);
        int iWidth = (int) rectF3.width();
        RectF rectF4 = this.d;
        l.c(rectF4);
        return Bitmap.createBitmap(drawingCache, i10, i11, iWidth, (int) rectF4.height());
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.f15207j) {
            float f10 = 2;
            float f11 = this.f15202c * f10;
            RectF rectF = this.d;
            l.c(rectF);
            rectF.left = (getWidth() - f11) / f10;
            RectF rectF2 = this.d;
            l.c(rectF2);
            rectF2.top = (getHeight() - f11) / f10;
            RectF rectF3 = this.d;
            l.c(rectF3);
            RectF rectF4 = this.d;
            l.c(rectF4);
            rectF3.right = rectF4.left + f11;
            RectF rectF5 = this.d;
            l.c(rectF5);
            RectF rectF6 = this.d;
            l.c(rectF6);
            rectF5.bottom = rectF6.top + f11;
            int width = (int) ((getWidth() / 2.0f) - this.f15202c);
            int height = (int) ((getHeight() / 2.0f) - this.f15202c);
            setPadding(width, height, width, height);
            setScaleType(ImageView.ScaleType.CENTER_CROP);
            setOnDoubleTapListener(new K2.l());
            this.f15207j = false;
        }
        if (this.f15206i) {
            return;
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        float width2 = getWidth();
        float height2 = getHeight();
        Paint paint = this.f15204g;
        l.c(paint);
        canvas.drawRect(0.0f, 0.0f, width2, height2, paint);
        Paint paint2 = this.e;
        l.c(paint2);
        paint2.setXfermode(this.f15205h);
        RectF rectF7 = this.d;
        l.c(rectF7);
        float fCenterX = rectF7.centerX();
        RectF rectF8 = this.d;
        l.c(rectF8);
        float fCenterY = rectF8.centerY();
        float f12 = this.f15202c;
        Paint paint3 = this.e;
        l.c(paint3);
        canvas.drawCircle(fCenterX, fCenterY, f12, paint3);
        RectF rectF9 = this.d;
        l.c(rectF9);
        float fCenterX2 = rectF9.centerX();
        RectF rectF10 = this.d;
        l.c(rectF10);
        float fCenterY2 = rectF10.centerY();
        float f13 = this.f15202c;
        Paint paint4 = this.f15203f;
        l.c(paint4);
        canvas.drawCircle(fCenterX2, fCenterY2, f13, paint4);
    }
}
