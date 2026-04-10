package com.android.camera.fragment.subtitle;

import A.C0586l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import na.f;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class SoundWaveView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f14665a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f14666c;
    public boolean d;
    public final float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f14667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f14668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f14669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f14670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RectF f14672k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public final a f14673l;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what == 100) {
                SoundWaveView soundWaveView = SoundWaveView.this;
                boolean z4 = soundWaveView.d;
                a aVar = soundWaveView.f14673l;
                if (!z4 && soundWaveView.f14669h[0] <= soundWaveView.f14667f[0]) {
                    aVar.removeCallbacksAndMessages(null);
                } else {
                    soundWaveView.invalidate();
                    aVar.sendEmptyMessageDelayed(100, 30L);
                }
            }
        }
    }

    public SoundWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.d = false;
        this.e = new float[]{24.0f, 17.0f, 26.0f, 17.0f, 24.0f};
        this.f14667f = new float[]{8.0f, 15.0f, 8.0f, 15.0f, 8.0f};
        this.f14668g = new float[]{0.8f, 0.1f, 0.9f, 0.1f, 0.8f};
        this.f14669h = new float[]{8.0f, 17.0f, 26.0f, 17.0f, 8.0f};
        this.f14670i = new boolean[]{true, true, true, true, true};
        this.f14673l = new a(Looper.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.SoundWaveView);
        try {
            this.f14671j = typedArrayObtainStyledAttributes.getInt(f.SoundWaveView_degree, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.b = C3294f.b(2.18f);
            this.f14666c = C3294f.b(3.63f);
            Paint paint = new Paint(1);
            this.f14665a = paint;
            paint.setColor(-1);
            this.f14665a.setStrokeWidth(this.b);
            this.f14665a.setAntiAlias(true);
            this.f14665a.setStyle(Paint.Style.FILL);
            this.f14672k = new RectF();
            this.e = b(this.e);
            this.f14667f = b(this.f14667f);
            this.f14668g = b(this.f14668g);
            this.f14669h = b(this.f14669h);
        } catch (Throwable th2) {
            if (typedArrayObtainStyledAttributes != null) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static float[] b(float[] fArr) {
        float[] fArr2 = new float[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            fArr2[i10] = (C3294f.f28106l * fArr[i10]) / 2.75f;
        }
        return fArr2;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        if (((Boolean) T3.a.impl().map(new C0586l(7)).orElse(Boolean.FALSE)).booleanValue()) {
            this.f14665a.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        } else {
            this.f14665a.clearShadowLayer();
        }
        this.d = true;
        if (this.f14669h[0] <= this.f14667f[0]) {
            a aVar = this.f14673l;
            aVar.removeCallbacksAndMessages(null);
            aVar.sendEmptyMessage(100);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14673l.removeCallbacksAndMessages(null);
        this.d = false;
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        float f10 = this.b + this.f14666c;
        if (this.f14672k == null) {
            this.f14672k = new RectF();
        }
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = this.f14671j;
            if (i11 == 90 || i11 == 270) {
                float width = getWidth() / 2.0f;
                float height = (i10 * f10) + (((getHeight() - (5.0f * f10)) + this.f14666c) / 2.0f);
                RectF rectF = this.f14672k;
                float f11 = this.f14669h[i10];
                rectF.left = width - f11;
                rectF.top = height;
                rectF.right = width + f11;
                rectF.bottom = height + this.b;
                canvas.drawRoundRect(rectF, C3294f.b(5.45f), C3294f.b(5.45f), this.f14665a);
            } else {
                float width2 = ((getWidth() - (5.0f * f10)) + this.f14666c) / 2.0f;
                float height2 = getHeight() / 2.0f;
                float f12 = (i10 * f10) + width2;
                Log.d("", "onDraw: startX " + width2 + " getWidth " + getWidth() + " unitWidth " + f10, new Object[0]);
                RectF rectF2 = this.f14672k;
                rectF2.left = f12;
                float f13 = this.f14669h[i10];
                rectF2.top = height2 + f13;
                rectF2.right = f12 + this.b;
                rectF2.bottom = height2 - f13;
                canvas.drawRoundRect(rectF2, C3294f.b(5.45f), C3294f.b(5.45f), this.f14665a);
            }
            boolean[] zArr = this.f14670i;
            if (zArr[i10]) {
                float[] fArr = this.f14669h;
                float f14 = fArr[i10] + this.f14668g[i10];
                fArr[i10] = f14;
                float f15 = this.e[i10];
                if (f14 >= f15) {
                    zArr[i10] = false;
                    fArr[i10] = f15;
                    if (i10 == 0) {
                        int i12 = i10 + 1;
                        zArr[i12] = true;
                        int i13 = i10 + 2;
                        zArr[i13] = true;
                        float[] fArr2 = this.f14667f;
                        fArr[i12] = fArr2[i12];
                        fArr[i13] = fArr2[i13];
                    }
                }
            } else {
                float[] fArr3 = this.f14669h;
                float f16 = fArr3[i10] - this.f14668g[i10];
                fArr3[i10] = f16;
                float f17 = this.f14667f[i10];
                if (f16 <= f17) {
                    fArr3[i10] = f17;
                    zArr[i10] = true;
                    if (i10 == 0) {
                        int i14 = i10 + 1;
                        zArr[i14] = false;
                        int i15 = i10 + 2;
                        zArr[i15] = false;
                        float[] fArr4 = this.e;
                        fArr3[i14] = fArr4[i14];
                        fArr3[i15] = fArr4[i15];
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }
}
