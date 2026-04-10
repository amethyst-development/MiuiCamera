package l5;

import A.C0542c0;
import A.C0594m2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.android.camera.log.Log;
import h5.AbstractC2686c;
import java.io.FileDescriptor;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends D<AbstractC2686c> {
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23743c;
    public float d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @DrawableRes
    public int f23746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f23747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Matrix f23748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f23749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f23750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f23751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f23752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23753o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f23754p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f23755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f23756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f23757s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f23758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f23759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f23760v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Path f23761w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f23762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f23763y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f23764z;

    public s(AbstractC2686c abstractC2686c) {
        super(abstractC2686c);
        this.f23759u = true;
        this.f23761w = new Path();
        this.f23763y = 1.0f;
        this.f23764z = 1;
        Paint paint = new Paint();
        this.f23749k = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // l5.D
    public final void b() {
        float f10 = this.f23752n;
        this.f23751m = f10;
        this.f23750l = f10;
        float f11 = this.b;
        this.f23744f = f11;
        this.d = f11;
        float f12 = this.f23743c;
        this.f23745g = f12;
        this.e = f12;
        int i10 = this.f23755q;
        this.f23753o = i10;
        this.f23754p = i10;
    }

    @Override // l5.D
    public final void c(Canvas canvas) {
        Bitmap bitmap;
        float f10 = this.f23744f;
        float f11 = this.f23745g;
        if (!this.f23760v || (bitmap = this.f23747i) == null || bitmap.isRecycled()) {
            return;
        }
        Matrix matrix = this.f23748j;
        if (matrix == null) {
            this.f23748j = new Matrix();
        } else {
            matrix.reset();
        }
        P p10 = this.f23637a;
        float f12 = (this.f23759u ? this.f23751m : 1.0f) * this.f23763y * (((p10.f22337A * 2.0f) * p10.f22348g) / this.f23764z);
        Paint paint = this.f23749k;
        paint.setAlpha(this.f23753o);
        if (this.f23747i.isRecycled()) {
            return;
        }
        this.f23748j.postRotate(this.f23756r + p10.f22344H, this.f23747i.getWidth() / 2, this.f23747i.getHeight() / 2);
        this.f23748j.postScale(f12, f12, this.f23747i.getWidth() / 2, this.f23747i.getHeight() / 2);
        float f13 = 0.0f * f12;
        this.f23748j.postTranslate((f10 - (this.f23747i.getWidth() / 2)) + f13, (f11 - (this.f23747i.getHeight() / 2)) + f13);
        canvas.save();
        if (this.f23762x) {
            paint.setStrokeWidth(C3294f.b(4.0f));
            canvas.clipPath(this.f23761w);
            this.f23762x = false;
        }
        canvas.drawBitmap(this.f23747i, this.f23748j, paint);
        canvas.restore();
    }

    @Override // l5.D
    public final boolean d() {
        return true;
    }

    @Override // l5.D
    public final void e() {
        this.f23750l = 1.0f;
        this.f23751m = 1.0f;
        this.f23752n = 1.0f;
        this.f23755q = 255;
        this.f23753o = 255;
        this.f23754p = 255;
    }

    @Override // l5.D
    public final void f(float f10) {
        float f11 = this.f23750l;
        float f12 = this.f23752n;
        if (f11 != f12) {
            this.f23751m = D.a(f11, f12, f10);
        }
        float f13 = this.f23744f;
        float f14 = this.b;
        if (f13 != f14) {
            float f15 = this.d;
            this.f23744f = C0542c0.d(f14, f15, f10, f15);
        }
        float f16 = this.f23745g;
        float f17 = this.f23743c;
        if (f16 != f17) {
            float f18 = this.e;
            this.f23745g = C0542c0.d(f17, f18, f10, f18);
        }
        if (this.f23753o != this.f23755q) {
            this.f23753o = Math.round(((r1 - r0) * f10) + this.f23754p);
        }
        int i10 = this.f23753o;
        int i11 = this.f23758t;
        if (i10 != i11) {
            this.f23756r = (int) D.a(this.f23757s, i11, f10);
        }
    }

    public final void g(Context context, @DrawableRes int i10, String str) {
        this.f23746h = i10;
        this.f23760v = true;
        if (TextUtils.isEmpty(str)) {
            if (this.f23746h != -1) {
                Drawable drawable = ContextCompat.getDrawable(context, i10);
                if (drawable instanceof BitmapDrawable) {
                    this.f23764z = drawable.getIntrinsicWidth();
                    this.f23747i = BitmapFactory.decodeResource(context.getResources(), i10);
                    return;
                } else {
                    if ((drawable instanceof VectorDrawable) || (drawable instanceof LayerDrawable)) {
                        this.f23747i = q.o(drawable);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        Uri uri = Uri.parse(str);
        String str2 = com.android.camera.litegallery.b.f15543a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapDecodeFileDescriptor = null;
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    Log.d(str2, C0594m2.d(jCurrentTimeMillis, new StringBuilder("getBitmapFromUri cost: ")), new Object[0]);
                } catch (Throwable th2) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable unused) {
                Log.d(str2, C0594m2.d(jCurrentTimeMillis, new StringBuilder("getBitmapFromUri cost: ")), new Object[0]);
            }
        } catch (Exception e) {
            Log.e(str2, "getBitmapFromUri e: " + e, new Object[0]);
            Log.d(str2, C0594m2.d(jCurrentTimeMillis, new StringBuilder("getBitmapFromUri cost: ")), new Object[0]);
        }
        this.f23747i = bitmapDecodeFileDescriptor;
        this.f23764z = bitmapDecodeFileDescriptor.getWidth();
    }

    public final void h() {
        Bitmap bitmap = this.f23747i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f23747i.recycle();
        }
        this.f23746h = 0;
    }

    public final void i(float f10, float f11) {
        this.f23744f = f10;
        this.d = f10;
        this.b = f10;
        this.f23745g = f11;
        this.e = f11;
        this.f23743c = f11;
    }

    public final void j(int i10) {
        this.f23755q = i10;
        this.f23754p = this.f23753o;
    }

    public final void k(float f10) {
        this.d = this.f23744f;
        this.b = f10;
    }

    public final void l(float f10) {
        this.f23750l = this.f23751m;
        this.f23752n = f10;
    }

    public final String toString() {
        return "CameraSnapPaintCommonPatternBitmap{mResourceId=" + this.f23746h + ", mBitmap=" + this.f23747i + ", matrix=" + this.f23748j + ", mPaint=" + this.f23749k + ", mOffsetX=0.0, mOffsetY=0.0, scaleSrc=" + this.f23750l + ", scaleCurrent=" + this.f23751m + ", scaleDst=" + this.f23752n + ", mBitmapBaseScale=0.0, mHandleScale=" + this.f23759u + ", mShowBitmap=" + this.f23760v + ", path=" + this.f23761w + ", needClipPath=" + this.f23762x + ", mScaleWithStroke=" + this.f23763y + '}';
    }
}
