package j5;

import A.N;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.LogC;
import java.util.Arrays;
import s0.C3290b;

/* JADX INFO: renamed from: j5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2795c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f22945a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f22946c;
    public final RectF d;
    public final RectF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f22947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f22948g = new RectF();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f22949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f22950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f22951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f22952k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f22953l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22954m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f22955n;

    /* JADX INFO: renamed from: j5.c$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f22956a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22957c;
        public int d;

        @JacocoForceIgnore
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SaliencyInfo{bitArray=");
            sb2.append(Arrays.toString(this.f22956a));
            sb2.append(", rowCount=");
            sb2.append(this.b);
            sb2.append(", columnCount=");
            sb2.append(this.f22957c);
            sb2.append(", rectWidth=");
            return N.h(sb2, this.d, '}');
        }
    }

    public C2795c(Context context) {
        float fB = b(context.getResources().getDimensionPixelSize(R.dimen.dqf));
        float fB2 = b(context.getResources().getDimensionPixelSize(R.dimen.dqg));
        this.f22951j = b(context.getResources().getDimensionPixelSize(R.dimen.dqh));
        this.f22952k = b(context.getResources().getDimensionPixelSize(R.dimen.dqi));
        float fB3 = b(context.getResources().getDimensionPixelSize(R.dimen.dqe));
        this.f22953l = fB3;
        Paint paint = new Paint();
        this.f22945a = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(fB3);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(Color.parseColor("#26000000"));
        paint2.setStyle(style);
        paint2.setStrokeWidth(fB2);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        Paint paint3 = new Paint(paint2);
        this.f22946c = paint3;
        paint3.setStrokeWidth(fB2 + 2.0f);
        paint3.setColor(0);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f22950i = new a();
        this.e = new RectF();
        this.d = new RectF();
        float f10 = (-fB) / 2.0f;
        float f11 = fB / 2.0f;
        this.f22947f = new RectF(f10, f10, f11, f11);
        this.f22949h = new Matrix();
    }

    public static float b(float f10) {
        return f10 * (C3290b.Y() ? 0.3516f : 1.0f);
    }

    public final void a(Canvas canvas, RectF rectF, float f10, float f11, Paint paint) {
        canvas.drawRoundRect(rectF, 2.0f, 2.0f, paint);
        float f12 = (-rectF.width()) / 2.0f;
        float f13 = (-f10) / 2.0f;
        float f14 = (-rectF.width()) / 2.0f;
        float f15 = f10 / 2.0f;
        Paint paint2 = this.f22946c;
        canvas.drawLine(f12, f13, f14, f15, paint2);
        canvas.drawLine(rectF.width() / 2.0f, f13, rectF.width() / 2.0f, f15, paint2);
        float f16 = (-f11) / 2.0f;
        float f17 = f11 / 2.0f;
        canvas.drawLine(f16, (-rectF.height()) / 2.0f, f17, (-rectF.height()) / 2.0f, paint2);
        canvas.drawLine(f16, rectF.height() / 2.0f, f17, rectF.height() / 2.0f, paint2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        int i12;
        a aVar = this.f22950i;
        byte b = 1;
        int i13 = 0;
        boolean z4 = aVar.b * aVar.f22957c <= aVar.f22956a.length;
        if (!z4) {
            LogC.v("TrackSaliencyDrawable", "saliency info is invalid : " + aVar, new Object[0]);
        }
        if (z4 && this.f22954m) {
            StringBuilder sb2 = new StringBuilder("draw: ");
            RectF rectF = this.e;
            sb2.append(rectF);
            LogC.v("TrackSaliencyDrawable", sb2.toString(), new Object[0]);
            int i14 = aVar.f22957c;
            int i15 = aVar.b;
            float fCenterX = rectF.centerX();
            float f10 = this.f22951j;
            float f11 = (((-i14) / 2.0f) * f10) + fCenterX;
            float fCenterY = (((-i15) / 2.0f) * f10) + rectF.centerY();
            int iSaveLayer = canvas.saveLayer(this.f22948g, null);
            int i16 = 0;
            while (i16 < i14) {
                int i17 = i13;
                while (i17 < i15) {
                    if (aVar.f22956a[(i14 * i16) + i17] == b) {
                        Matrix matrix = this.f22949h;
                        float f12 = f10 / 2.0f;
                        matrix.postTranslate((i16 * f10) + f12 + f11, (i17 * f10) + f12 + fCenterY);
                        canvas.setMatrix(matrix);
                        RectF rectF2 = this.f22947f;
                        Paint paint = this.f22945a;
                        float f13 = this.f22952k;
                        i10 = i17;
                        i11 = i16;
                        i12 = iSaveLayer;
                        a(canvas, rectF2, f13, f13, paint);
                        float f14 = this.f22952k - this.f22953l;
                        a(canvas, rectF2, f14, f14, this.b);
                        matrix.reset();
                    } else {
                        i10 = i17;
                        i11 = i16;
                        i12 = iSaveLayer;
                    }
                    i17 = i10 + 1;
                    iSaveLayer = i12;
                    i16 = i11;
                    b = 1;
                }
                i16++;
                b = 1;
                i13 = 0;
            }
            canvas.restoreToCount(iSaveLayer);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
