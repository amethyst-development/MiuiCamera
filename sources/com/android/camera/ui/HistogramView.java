package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class HistogramView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16359a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f16360c;
    public final Path d;
    public final int[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f16361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f16362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f16363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f16364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16365j;

    public HistogramView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16359a = 17;
        this.b = -1;
        this.f16360c = new Paint();
        this.d = new Path();
        this.e = new int[256];
        this.f16361f = new int[256];
        this.f16362g = new int[256];
        this.f16363h = new int[256];
        this.f16364i = new RectF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int[] iArr;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zT1 = c3593b.e.t1();
        char c6 = c3593b.e.t1() ? (char) 254 : (char) 256;
        int iMax = 1;
        ?? r42 = zT1;
        while (true) {
            iArr = this.e;
            if (r42 >= c6) {
                break;
            }
            iMax = Math.max(this.f16363h[r42], Math.max(this.f16362g[r42], Math.max(this.f16361f[r42], Math.max(iArr[r42], iMax))));
            r42++;
        }
        if ((this.f16359a & 1) != 0) {
            Path path = this.d;
            Paint paint = this.f16360c;
            int i10 = this.b;
            boolean zT12 = C3593b.C0436b.f29857a.e.t1();
            RectF rectF = this.f16364i;
            int i11 = 0;
            if (zT12) {
                PorterDuff.Mode mode = PorterDuff.Mode.SCREEN;
                float f10 = this.f16365j;
                float width = getWidth();
                float height = getHeight();
                float length = (width - f10) / (iArr.length - 1);
                float f11 = height / iMax;
                paint.reset();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(i10);
                paint.setXfermode(new PorterDuffXfermode(mode));
                path.reset();
                rectF.set(0.0f, 0.0f, width, height);
                path.addRoundRect(rectF, 0.0f, 0.0f, Path.Direction.CCW);
                path.close();
                int iSave = canvas.save();
                canvas.clipPath(path);
                path.reset();
                path.moveTo(0.0f, height);
                while (i11 < iArr.length) {
                    path.lineTo(i11 * length, height - (iArr[i11] * f11));
                    i11++;
                }
                path.lineTo(width, height);
                path.close();
                canvas.drawPath(path, paint);
                canvas.restoreToCount(iSave);
                return;
            }
            PorterDuff.Mode mode2 = PorterDuff.Mode.SCREEN;
            float width2 = getWidth();
            float height2 = getHeight();
            float length2 = width2 / iArr.length;
            float f12 = height2 / iMax;
            paint.reset();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(i10);
            paint.setXfermode(new PorterDuffXfermode(mode2));
            path.reset();
            rectF.set(0.0f, 0.0f, width2, height2);
            float f13 = this.f16365j;
            path.addRoundRect(rectF, f13, f13, Path.Direction.CCW);
            path.close();
            int iSave2 = canvas.save();
            canvas.clipPath(path);
            path.reset();
            path.moveTo(0.0f, height2);
            boolean z7 = false;
            float f14 = 0.0f;
            float f15 = 0.0f;
            while (i11 < iArr.length) {
                float f16 = (i11 * length2) + 0.0f;
                float f17 = iArr[i11] * f12;
                if (f17 != 0.0f) {
                    float f18 = height2 - ((f15 + f17) / 2.0f);
                    if (!z7) {
                        path.lineTo(f16, height2);
                        z7 = true;
                    }
                    path.lineTo(f16, f18);
                    f15 = f17;
                    f14 = f16;
                }
                i11++;
            }
            path.lineTo(f14, height2);
            path.lineTo(width2, height2);
            path.close();
            canvas.drawPath(path, paint);
            canvas.restoreToCount(iSave2);
        }
    }

    public void setRoundRadius(float f10) {
        this.f16365j = f10;
    }
}
