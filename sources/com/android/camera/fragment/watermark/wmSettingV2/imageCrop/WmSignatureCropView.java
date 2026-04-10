package com.android.camera.fragment.watermark.wmSettingV2.imageCrop;

import A.N2;
import Eg.J;
import V1.A;
import We.s;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import androidx.core.util.TypedValueCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.github.chrisbanes.photoview.PhotoView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 @2\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0014J\b\u0010#\u001a\u00020\u001fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0016J\u0018\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0018\u0010+\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0018\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0002J\u0018\u0010/\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0018\u00100\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u0013H\u0002J\u0010\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u000206H\u0007J\u0012\u0010;\u001a\u0004\u0018\u0001022\u0006\u0010:\u001a\u000206H\u0002J\u0010\u0010<\u001a\u00020\u00172\u0006\u0010:\u001a\u000206H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0013\u00105\u001a\u0004\u0018\u0001068G¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010=\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/imageCrop/WmSignatureCropView;", "Lcom/github/chrisbanes/photoview/PhotoView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mCropRect", "Landroid/graphics/RectF;", "mOutputClipPaint", "Landroid/graphics/Paint;", "mBorderPaint", "mCornerPaint", "mCropBackgroundPaint", "mDisplayMetrics", "Landroid/util/DisplayMetrics;", "mCornerSize", "", "cornerTouchThreshold", "edgeTouchThreshold", "mActiveCorner", "", "mActiveEdge", "mFirstDraw", "", "mLastTouchX", "mLastTouchY", "mCurrentDragMode", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "initCropRect", "drawCorners", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "detectEdge", "x", "y", "updateEdgeRect", "moveCropRect", "dx", "dy", "findTouchedCorner", "updateCropRect", "croppedBitmap", "Landroid/graphics/Bitmap;", "getCroppedBitmap", "()Landroid/graphics/Bitmap;", "cropSignatureUri", "Landroid/net/Uri;", "getCropSignatureUri", "()Landroid/net/Uri;", "showImage", "uri", "getBitmapFromUri", "getInSampleSize", "imageDisplayRect", "getImageDisplayRect", "()Landroid/graphics/RectF;", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmSignatureCropView extends PhotoView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f15208c;
    public final Paint d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f15209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f15210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f15211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f15212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f15213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15217n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f15218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15219p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WmSignatureCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l.f(context, "context");
        this.f15208c = new RectF();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        l.e(displayMetrics, "getDisplayMetrics(...)");
        this.f15211h = TypedValueCompat.dpToPx(3.0f, displayMetrics);
        this.f15212i = TypedValueCompat.dpToPx(15.0f, displayMetrics);
        this.f15213j = TypedValueCompat.dpToPx(15.0f, displayMetrics);
        this.f15214k = -1;
        this.f15215l = -1;
        this.f15216m = true;
        boolean z4 = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        setZoomable(false);
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        PorterDuffXfermode porterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        Paint paint2 = this.d;
        l.c(paint2);
        paint2.setXfermode(porterDuffXfermode);
        Paint paint3 = new Paint();
        this.e = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        Paint paint4 = this.e;
        l.c(paint4);
        paint4.setStrokeWidth(TypedValueCompat.dpToPx(2.0f, getContext().getResources().getDisplayMetrics()));
        Paint paint5 = this.e;
        l.c(paint5);
        paint5.setAntiAlias(true);
        Paint paint6 = this.e;
        l.c(paint6);
        paint6.setColor(z4 ? -1 : -16777216);
        Paint paint7 = new Paint();
        this.f15209f = paint7;
        paint7.setStyle(Paint.Style.FILL);
        Paint paint8 = this.f15209f;
        l.c(paint8);
        paint8.setAntiAlias(true);
        Paint paint9 = this.f15209f;
        l.c(paint9);
        paint9.setColor(z4 ? -1 : -16777216);
        Paint paint10 = new Paint();
        this.f15210g = paint10;
        paint10.setColor(z4 ? -1728053248 : getResources().getColor(R.color.white_alpha_60, null));
    }

    private final Bitmap getCroppedBitmap() {
        Matrix matrix = new Matrix();
        getImageMatrix().invert(matrix);
        RectF rectF = new RectF();
        matrix.mapRect(rectF, this.f15208c);
        Drawable drawable = getDrawable();
        l.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((BitmapDrawable) drawable).getBitmap(), (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) rectF.height());
        l.e(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    private final RectF getImageDisplayRect() {
        if (getDrawable() == null) {
            return new RectF();
        }
        RectF rectF = new RectF(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        getImageMatrix().mapRect(rectF);
        return rectF;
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
            Log.e("WmSignatureCropView", N2.g("getInSampleSize exception: ", e.getMessage()), new Object[0]);
        }
        return iMax;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @SuppressLint({"PrintStackTrace"})
    public final Uri getCropSignatureUri() {
        ContentResolver contentResolver;
        OutputStream outputStreamOpenOutputStream;
        Context context = getContext();
        Uri uriFromFile = Uri.fromFile(new File(context != null ? context.getCacheDir() : null, A.d(System.currentTimeMillis(), "crop", ".webp")));
        try {
            Context context2 = getContext();
            if (context2 != null && (contentResolver = context2.getContentResolver()) != null && (outputStreamOpenOutputStream = contentResolver.openOutputStream(uriFromFile)) != null) {
                try {
                    getCroppedBitmap().compress(Bitmap.CompressFormat.WEBP_LOSSY, 100, outputStreamOpenOutputStream);
                    J.b(outputStreamOpenOutputStream, null);
                } finally {
                }
            }
            return uriFromFile;
        } catch (IOException e) {
            Log.e("WmSignatureCropView", "Failed to save image: " + uriFromFile, e);
            return null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        super.onDraw(canvas);
        boolean z4 = this.f15216m;
        RectF rectF = this.f15208c;
        if (z4) {
            rectF.set(getImageDisplayRect());
            this.f15216m = false;
        }
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        float width = getWidth();
        float height = getHeight();
        Paint paint = this.f15210g;
        l.c(paint);
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        Paint paint2 = this.d;
        l.c(paint2);
        canvas.drawRect(rectF, paint2);
        Paint paint3 = this.e;
        l.c(paint3);
        canvas.drawRect(rectF, paint3);
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = this.f15211h;
        float f13 = f12 * 10;
        Paint paint4 = this.f15209f;
        l.c(paint4);
        canvas.drawRect(f10, f11 - f12, f13 + f10, f11, paint4);
        float f14 = rectF.left;
        float f15 = rectF.top;
        Paint paint5 = this.f15209f;
        l.c(paint5);
        canvas.drawRect(f14 - f12, f15 - f12, f14, f13 + f15, paint5);
        float f16 = rectF.right;
        float f17 = rectF.top;
        Paint paint6 = this.f15209f;
        l.c(paint6);
        canvas.drawRect(f16 - f13, f17 - f12, f16, f17, paint6);
        float f18 = rectF.right;
        float f19 = rectF.top;
        Paint paint7 = this.f15209f;
        l.c(paint7);
        canvas.drawRect(f18, f19 - f12, f18 + f12, f13 + f19, paint7);
        float f20 = rectF.left;
        float f21 = rectF.bottom;
        Paint paint8 = this.f15209f;
        l.c(paint8);
        canvas.drawRect(f20, f21, f13 + f20, f21 + f12, paint8);
        float f22 = rectF.left;
        float f23 = rectF.bottom;
        Paint paint9 = this.f15209f;
        l.c(paint9);
        canvas.drawRect(f22 - f12, f23 - f13, f22, f23 + f12, paint9);
        float f24 = rectF.right;
        float f25 = rectF.bottom;
        Paint paint10 = this.f15209f;
        l.c(paint10);
        canvas.drawRect(f24 - f13, f25, f24, f25 + f12, paint10);
        float f26 = rectF.right;
        float f27 = rectF.bottom;
        Paint paint11 = this.f15209f;
        l.c(paint11);
        canvas.drawRect(f26, f27 - f13, f26 + f12, f27 + f12, paint11);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0215  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent event) {
        int i10;
        int i11 = 8;
        l.f(event, "event");
        float x2 = event.getX();
        float y10 = event.getY();
        int action = event.getAction();
        RectF rectF = this.f15208c;
        if (action == 0) {
            float f10 = rectF.left;
            float f11 = rectF.top;
            float f12 = rectF.right;
            float f13 = rectF.bottom;
            float[] fArr = {f10, f11, f12, f11, f12, f13, f10, f13};
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    i10 = -1;
                    break;
                }
                double dAbs = Math.abs(x2 - fArr[i12]);
                double d = this.f15212i;
                if (dAbs < d && Math.abs(y10 - fArr[i12 + 1]) < d) {
                    i10 = i12 / 2;
                    break;
                }
                i12 += 2;
                i11 = 8;
            }
            this.f15214k = i10;
            if (i10 != -1) {
                this.f15219p = 1;
                return true;
            }
            double dAbs2 = Math.abs(x2 - rectF.left);
            double d10 = this.f15213j;
            int i13 = (dAbs2 >= d10 || y10 <= rectF.top || y10 >= rectF.bottom) ? (Math.abs((double) (x2 - rectF.right)) >= d10 || y10 <= rectF.top || y10 >= rectF.bottom) ? (Math.abs((double) (y10 - rectF.top)) >= d10 || x2 <= rectF.left || x2 >= rectF.right) ? (Math.abs((double) (y10 - rectF.bottom)) >= d10 || x2 <= rectF.left || x2 >= rectF.right) ? -1 : 7 : 5 : 6 : 4;
            this.f15215l = i13;
            if (i13 != -1) {
                this.f15219p = 3;
                this.f15217n = x2;
                this.f15218o = y10;
                return true;
            }
            if (!rectF.contains(x2, y10)) {
                return false;
            }
            this.f15219p = 2;
            this.f15217n = x2;
            this.f15218o = y10;
            return true;
        }
        if (action == 1) {
            this.f15219p = 0;
            this.f15214k = -1;
            this.f15215l = -1;
        } else if (action == 2) {
            int i14 = this.f15219p;
            if (i14 == 1) {
                RectF imageDisplayRect = getImageDisplayRect();
                float fWidth = imageDisplayRect.width() * 0.1f;
                float fHeight = imageDisplayRect.height() * 0.1f;
                int i15 = this.f15214k;
                if (i15 == 0) {
                    rectF.left = (float) Math.max(imageDisplayRect.left, Math.min(x2, rectF.right - fWidth));
                    rectF.top = (float) Math.max(imageDisplayRect.top, Math.min(y10, rectF.bottom - fHeight));
                } else if (i15 == 1) {
                    rectF.right = (float) Math.min(imageDisplayRect.right, Math.max(x2, rectF.left + fWidth));
                    rectF.top = (float) Math.max(imageDisplayRect.top, Math.min(y10, rectF.bottom - fHeight));
                } else if (i15 == 2) {
                    rectF.right = (float) Math.min(imageDisplayRect.right, Math.max(x2, rectF.left + fWidth));
                    rectF.bottom = (float) Math.min(imageDisplayRect.bottom, Math.max(y10, rectF.top + fHeight));
                } else if (i15 == 3) {
                    rectF.left = (float) Math.max(imageDisplayRect.left, Math.min(x2, rectF.right - fWidth));
                    rectF.bottom = (float) Math.min(imageDisplayRect.bottom, Math.max(y10, rectF.top + fHeight));
                }
                rectF.left = (float) Math.max(imageDisplayRect.left, rectF.left);
                rectF.top = (float) Math.max(imageDisplayRect.top, rectF.top);
                rectF.right = (float) Math.min(imageDisplayRect.right, rectF.right);
                rectF.bottom = (float) Math.min(imageDisplayRect.bottom, rectF.bottom);
                invalidate();
                return true;
            }
            if (i14 == 3) {
                RectF imageDisplayRect2 = getImageDisplayRect();
                float fWidth2 = imageDisplayRect2.width() * 0.1f;
                float fHeight2 = imageDisplayRect2.height() * 0.1f;
                int i16 = this.f15215l;
                if (i16 == 4) {
                    rectF.left = (float) Math.min((float) Math.max(imageDisplayRect2.left, x2), rectF.right - fWidth2);
                } else if (i16 == 5) {
                    rectF.top = (float) Math.min((float) Math.max(imageDisplayRect2.top, y10), rectF.bottom - fHeight2);
                } else if (i16 == 6) {
                    rectF.right = (float) Math.max((float) Math.min(imageDisplayRect2.right, x2), rectF.left + fWidth2);
                } else if (i16 == 7) {
                    rectF.bottom = (float) Math.max((float) Math.min(imageDisplayRect2.bottom, y10), rectF.top + fHeight2);
                }
                rectF.left = (float) Math.max(imageDisplayRect2.left, rectF.left);
                rectF.top = (float) Math.max(imageDisplayRect2.top, rectF.top);
                rectF.right = (float) Math.min(imageDisplayRect2.right, rectF.right);
                rectF.bottom = (float) Math.min(imageDisplayRect2.bottom, rectF.bottom);
                invalidate();
            } else if (i14 == 2) {
                float f14 = x2 - this.f15217n;
                float f15 = y10 - this.f15218o;
                RectF imageDisplayRect3 = getImageDisplayRect();
                float f16 = rectF.left + f14;
                float f17 = rectF.top + f15;
                float f18 = rectF.right + f14;
                float f19 = rectF.bottom + f15;
                float f20 = imageDisplayRect3.left;
                if (f16 < f20) {
                    float f21 = f20 - f16;
                    f16 += f21;
                    f18 += f21;
                }
                float f22 = imageDisplayRect3.right;
                if (f18 > f22) {
                    float f23 = f18 - f22;
                    f16 -= f23;
                    f18 -= f23;
                }
                float f24 = imageDisplayRect3.top;
                if (f17 < f24) {
                    float f25 = f24 - f17;
                    f17 += f25;
                    f19 += f25;
                }
                float f26 = imageDisplayRect3.bottom;
                if (f19 > f26) {
                    float f27 = f19 - f26;
                    f17 -= f27;
                    f19 -= f27;
                }
                rectF.set(f16, f17, f18, f19);
                this.f15217n = x2;
                this.f15218o = y10;
                invalidate();
                return true;
            }
        } else if (action == 3) {
        }
        return super.onTouchEvent(event);
    }
}
