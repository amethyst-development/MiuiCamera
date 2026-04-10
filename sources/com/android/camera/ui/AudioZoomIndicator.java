package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class AudioZoomIndicator extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f15901a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15902c;
    public final int d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f15904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f15906i;

    public AudioZoomIndicator(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f15905h = 1;
        this.f15906i = 0.0f;
        this.f15902c = com.android.camera.data.data.o.x();
        Paint paint = new Paint();
        this.f15901a = paint;
        paint.setColor(this.f15902c);
        this.f15901a.setAntiAlias(true);
        this.d = context.getColor(R.color.off_area_color);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setColor(this.d);
        this.b.setAntiAlias(true);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b()) {
            this.e = context.getResources().getDimensionPixelSize(R.dimen.b8r) / 2.0f;
            this.f15903f = context.getResources().getDimensionPixelSize(R.dimen.b8t);
        } else {
            this.e = context.getResources().getDimensionPixelSize(R.dimen.b_x);
            this.f15903f = context.getResources().getDimensionPixelSize(R.dimen.b_w);
        }
        this.f15904g = context.getResources().getDimensionPixelSize(R.dimen.b8s);
    }

    public final void a(float f10, float f11, float f12) {
        float f13 = (f11 - f10) / 10.0f;
        float f14 = f12 - f10;
        int i10 = (int) (f14 / f13);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        this.f15905h = Math.max(i10, !D.a.b() ? 1 : 0);
        if (i10 > 1) {
            this.f15906i = (f14 % f13) / f13;
        } else {
            this.f15906i = 0.0f;
        }
        c3593b.getClass();
        if (D.a.b()) {
            this.f15902c = com.android.camera.data.data.o.x();
            Paint paint = new Paint();
            this.f15901a = paint;
            paint.setColor(this.f15902c);
            this.f15901a.setAntiAlias(true);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        int i11;
        float f10 = this.f15903f;
        float f11 = this.e;
        super.draw(canvas);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        int i12 = 0;
        if (!D.a.b()) {
            this.f15901a.setAlpha(255);
            float f12 = f11;
            int i13 = 0;
            while (true) {
                i10 = this.f15905h;
                if (i13 >= i10) {
                    break;
                }
                canvas.drawCircle(f12, f11, f11, this.f15901a);
                f12 += (f11 * 2.0f) + f10;
                i13++;
            }
            int i14 = 10 - i10;
            float f13 = f12;
            while (i12 < i14) {
                canvas.drawCircle(f13, f11, f11, this.b);
                f13 += (f11 * 2.0f) + f10;
                i12++;
            }
            float f14 = this.f15906i;
            if (f14 > 0.0f) {
                this.f15901a.setAlpha((int) (f14 * 255.0f));
                canvas.drawCircle(f12, f11, f11, this.f15901a);
                return;
            }
            return;
        }
        Log.d("AudioZoomIndicator", "draw:SupportAiAudioNew", new Object[0]);
        float f15 = f11 * 2.0f;
        this.f15901a.setAlpha(255);
        float f16 = 0.0f;
        int i15 = 0;
        while (true) {
            i11 = this.f15905h;
            if (i15 >= i11) {
                break;
            }
            float f17 = this.f15904g;
            canvas.drawRoundRect(f16, 0.0f, f16 + f15, 0.0f + f15, f17, f17, this.f15901a);
            f16 += f15 + f10;
            i15++;
        }
        float f18 = f16;
        for (int i16 = 10 - i11; i12 < i16; i16 = i16) {
            float f19 = this.f15904g;
            canvas.drawRoundRect(f18, 0.0f, f18 + f15, 0.0f + f15, f19, f19, this.b);
            f18 = f15 + f10 + f18;
            i12++;
        }
        float f20 = this.f15906i;
        if (f20 > 0.0f) {
            this.f15901a.setAlpha((int) (f20 * 255.0f));
            float f21 = this.f15904g;
            canvas.drawRoundRect(f16, 0.0f, f16 + f15, f15 + 0.0f, f21, f21, this.f15901a);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setMeasuredDimension((int) Math.ceil((this.f15903f * 9.0f) + (this.e * 2.0f * 10.0f)), (int) Math.ceil(this.e * 2.0f));
    }
}
