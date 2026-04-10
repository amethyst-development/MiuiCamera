package com.android.camera.ui;

import A.C0535a3;
import A.C0594m2;
import A.C0628t2;
import A.C0644w3;
import A.H1;
import A.J2;
import A.RunnableC0568h1;
import A.RunnableC0650y;
import Ca.a;
import V9.a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Size;
import android.view.View;
import androidx.annotation.NonNull;
import c3.C1420d;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.onetrack.util.ab;
import d5.C2198b;
import j6.C2797b;
import java.util.ArrayList;
import java.util.List;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FaceView extends View implements InterfaceC1593y {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final float[] f16133i0 = {1.0f, 1.0f, 1.6f};

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f16134V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final RectF f16135W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16136a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f16137a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f16138b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16139c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f16140c0;
    public boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ValueAnimator f16141d0;
    public boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Rect f16142e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16143f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f16144f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Matrix f16145g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public String f16146g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f16147h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final a f16148h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f16149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f16150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f16151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final J2 f16152l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public P5.J[] f16153m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public P5.J[] f16154n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f16155o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public P5.J[] f16156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final P5.J[] f16157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16159s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f16160t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Paint f16161u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final i5.l f16162w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f16163x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f16164y;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            FaceView faceView = FaceView.this;
            if (i10 == 1) {
                if (faceView.f16140c0 == 3) {
                    faceView.setRectState(2);
                    if (!faceView.n()) {
                        faceView.q(600);
                        return;
                    }
                    faceView.f();
                    faceView.f16162w.a(4);
                    faceView.setFaceRectVisible(4);
                    faceView.postInvalidate();
                    return;
                }
                return;
            }
            if (i10 == 2) {
                float[] fArr = FaceView.f16133i0;
                faceView.f();
                return;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return;
                }
                faceView.announceForAccessibility(faceView.f16144f0);
            } else {
                float[] fArr2 = FaceView.f16133i0;
                if (!faceView.n()) {
                    faceView.setFaceRectVisible(0);
                } else {
                    faceView.f16162w.a(0);
                    faceView.postInvalidate();
                }
            }
        }
    }

    public class b {
    }

    public FaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16143f = false;
        this.f16145g = new Matrix();
        this.f16147h = new Matrix();
        this.f16149i = new Matrix();
        this.f16150j = new RectF();
        this.f16151k = new Matrix();
        this.f16155o = new Object();
        this.f16157q = new P5.J[6];
        this.f16158r = -1;
        this.f16163x = new b();
        this.f16134V = -2;
        this.f16135W = new RectF();
        this.f16140c0 = 1;
        this.f16148h0 = new a(Looper.getMainLooper());
        if (C3594c.f29863i) {
            setLayerType(2, null);
        }
        Paint paint = new Paint();
        this.f16160t = paint;
        paint.setAntiAlias(true);
        paint.setColor(Color.parseColor("#ffffff"));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        Paint paint2 = new Paint();
        this.f16161u = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(Color.parseColor("#000000"));
        paint2.setStyle(style);
        paint2.setStrokeWidth(4.0f);
        this.f16152l = ((ActivityBase) context).B();
        this.f16162w = new i5.l(context);
    }

    public static String e(Rect rect, float f10, float f11) {
        float f12 = rect.left;
        int i10 = 3;
        int i11 = f10 < f12 ? 1 : (f10 < f12 || f10 > ((float) rect.right)) ? f10 > ((float) rect.right) ? 3 : 0 : 2;
        float f13 = rect.top;
        if (f11 < f13) {
            i10 = 1;
        } else if (f11 > f13 && f11 <= rect.bottom) {
            i10 = 2;
        } else if (f11 <= rect.bottom) {
            i10 = 0;
        }
        return A.S.f(i11, "_", i10);
    }

    private int getCurrentFaceSize() {
        P5.J[] faces = getFaces();
        if (faces != null) {
            return faces.length;
        }
        return 0;
    }

    @JacocoForceIgnore
    private Rect getEyeRect() {
        Rect rect;
        synchronized (this.f16155o) {
            try {
                P5.J[] jArr = this.f16153m;
                return (jArr == null || jArr.length <= 0 || (rect = jArr[0].b.f20666a) == null) ? C2198b.f20665c : rect;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    private List<Rect> getFaceFeaturesRect() {
        synchronized (this.f16155o) {
            try {
                P5.J[] jArr = this.f16153m;
                if (jArr == null || jArr.length <= 0) {
                    return new ArrayList(0);
                }
                return jArr[0].f6778c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int getHideTimeDelay() {
        int i10 = C2797b.f22969M;
        if (i10 > 0) {
            return i10;
        }
        e0.q qVarF = Z.a.f();
        qVarF.B(qVarF.f21573r);
        Log.v("FaceView", "getHideTimeDelay: 3000");
        return 3000;
    }

    public static void h(Canvas canvas, RectF rectF, float f10, float f11, Paint paint, float f12) {
        float f13 = rectF.top;
        float f14 = rectF.bottom;
        float f15 = rectF.right;
        float f16 = rectF.left;
        float f17 = f13 + f10;
        float f18 = (f13 + f11) - f12;
        float f19 = (f16 + f11) - f12;
        float f20 = f16 + f10;
        float f21 = f11 * 2.0f;
        float f22 = f16 + f21;
        float f23 = f13 + f21;
        RectF rectF2 = new RectF(f16, f13, f22, f23);
        canvas.drawLines(new float[]{f16, f17, f16, f18, f19, f13, f20, f13}, paint);
        canvas.drawArc(rectF2, 180.0f, 90.0f, false, paint);
        float f24 = f14 - f10;
        float f25 = (f14 - f11) + f12;
        float f26 = (f15 - f11) + f12;
        float f27 = f15 - f10;
        float f28 = f15 - f21;
        float f29 = f14 - f21;
        RectF rectF3 = new RectF(f28, f29, f15, f14);
        canvas.drawLines(new float[]{f15, f24, f15, f25, f26, f14, f27, f14}, paint);
        canvas.drawArc(rectF3, 0.0f, 90.0f, false, paint);
        RectF rectF4 = new RectF(f16, f29, f22, f14);
        canvas.drawLines(new float[]{f16, f24, f16, f25, f19, f14, f20, f14}, paint);
        canvas.drawArc(rectF4, 90.0f, 90.0f, false, paint);
        RectF rectF5 = new RectF(f28, f13, f15, f23);
        canvas.drawLines(new float[]{f15, f17, f15, f18, f26, f13, f27, f13}, paint);
        canvas.drawArc(rectF5, 270.0f, 90.0f, false, paint);
    }

    private void setFaceChanged(boolean z4) {
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void a() {
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void b() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        invalidate();
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    @JacocoForceIgnore
    public final void c() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        invalidate();
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void d(int i10) {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        invalidate();
    }

    public final void f() {
        ValueAnimator valueAnimator = this.f16141d0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        Log.v("FaceView", "cancelHideAnimator, caller: " + DumpTrace.getCallers(3));
        this.f16141d0.cancel();
    }

    public final void g() {
        synchronized (this.f16155o) {
            this.f16153m = null;
        }
        setRectState(1);
        this.f16158r = -1;
        int i10 = 0;
        while (true) {
            P5.J[] jArr = this.f16157q;
            if (i10 >= jArr.length) {
                break;
            }
            jArr[i10] = null;
            i10++;
        }
        if (Xb.G.c()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public P5.J[] getFaceStatistics() {
        return this.f16154n;
    }

    public RectF getFaceViewRect() {
        return this.f16135W;
    }

    public P5.J[] getFaces() {
        return this.f16153m;
    }

    public RectF getFocusRect() {
        int i10;
        J2 j2B = ((ActivityBase) getContext()).B();
        if (j2B == null || (i10 = this.f16158r) < 0 || i10 >= 6) {
            return null;
        }
        Matrix matrix = this.f16147h;
        matrix.reset();
        Matrix matrix2 = this.f16145g;
        matrix2.reset();
        Xb.H.d(matrix, this.f16142e0, this.f16164y);
        C0535a3.z(matrix2, this.f16139c, this.f16136a, j2B.f77s, j2B.f78t, getWidth() / 2, getHeight() / 2, this.f16142e0.width(), this.f16142e0.height());
        RectF rectF = new RectF();
        rectF.set(this.f16157q[this.f16158r].f6777a);
        matrix.mapRect(rectF);
        matrix2.mapRect(rectF);
        return rectF;
    }

    public final void i(Canvas canvas, RectF rectF) {
        float dimension = getResources().getDimension(R.dimen.bu3);
        float dimension2 = getResources().getDimension(R.dimen.bu5);
        float dimension3 = getResources().getDimension(R.dimen.bu7);
        float dimension4 = getResources().getDimension(R.dimen.bu6);
        float dimension5 = getResources().getDimension(R.dimen.bu2);
        float fMin = Math.min(rectF.width(), rectF.height());
        if (fMin < getResources().getDimension(R.dimen.bu4)) {
            double dimension6 = fMin / getResources().getDimension(R.dimen.bu4);
            dimension = (float) (((double) dimension) * dimension6);
            dimension2 = (float) (((double) dimension2) * dimension6);
            dimension3 = (float) (((double) dimension3) * dimension6);
            dimension4 = (float) (((double) dimension4) * dimension6);
            dimension5 = (float) (((double) dimension5) * dimension6);
        }
        float f10 = dimension5;
        Paint paint = this.f16161u;
        paint.setStrokeWidth(dimension4);
        h(canvas, rectF, dimension2, f10, paint, 0.0f);
        Paint paint2 = this.f16160t;
        paint2.setStrokeWidth(dimension3);
        h(canvas, rectF, dimension, f10, paint2, 0.5f);
    }

    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public final void j(Canvas canvas, Rect rect, int i10) {
        k(rect, f16133i0[i10]);
        StringBuilder sb2 = new StringBuilder("fix rect  ");
        RectF rectF = this.f16150j;
        sb2.append(rectF.width());
        sb2.append(", ");
        sb2.append(rectF.height());
        Log.d("FaceView", sb2.toString(), new Object[0]);
        this.f16163x.getClass();
        i(canvas, rectF);
    }

    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public final void k(Rect rect, float f10) {
        RectF rectF = this.f16150j;
        rectF.set(rect);
        s(rect, rectF);
        float fMax = Math.max(rectF.width(), rectF.height()) / f10;
        if (rectF.width() > rectF.height() && rectF.height() < fMax) {
            float f11 = fMax / 2.0f;
            rectF.set(rectF.left, rectF.centerY() - f11, rectF.right, rectF.centerY() + f11);
        } else {
            if (rectF.width() >= rectF.height() || rectF.width() >= fMax) {
                return;
            }
            float f12 = fMax / 2.0f;
            rectF.set(rectF.centerX() - f12, rectF.top, rectF.centerX() + f12, rectF.bottom);
        }
    }

    public final void l() {
        if (this.f16140c0 != 4) {
            setRectState(4);
            this.f16148h0.removeMessages(1);
        }
        if (this.f16160t.getAlpha() > 0 && !n()) {
            q(200);
        }
        this.f16163x.getClass();
        if (n()) {
            i5.l lVar = this.f16162w;
            lVar.getClass();
            Log.d("CameraFocusEyeDrawable", "startAlphaAnim() called with: parent = [" + this + "], inOrOut = [false], duration = [200]", new Object[0]);
            lVar.a(4);
            invalidate();
        }
        synchronized (this.f16155o) {
            this.f16153m = null;
        }
    }

    public final RectF[] m(Size size, P5.J[] jArr) {
        if (jArr == null || jArr.length <= 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        RectF[] rectFArr = new RectF[jArr.length];
        J2 j22 = this.f16152l;
        int i10 = j22.f77s;
        int i11 = j22.f78t;
        int width = size.getWidth();
        float height = size.getHeight();
        float f10 = height / i10;
        float f11 = width;
        float f12 = f11 / i11;
        boolean z4 = this.f16139c;
        int i12 = this.b;
        if (z4) {
            matrix.setScale(-1.0f, 1.0f);
            matrix.postRotate(-i12);
            if (i12 == 90 || i12 == 270) {
                matrix.postScale(f12, f10);
                float f13 = i12 == 90 ? -width : 0.0f;
                if (i12 != 270) {
                    height = 0.0f;
                }
                matrix.postTranslate(f13, height);
            } else {
                matrix.postScale(f10, f12);
                float f14 = i12 == 180 ? -r7 : 0.0f;
                if (i12 != 180) {
                    f11 = 0.0f;
                }
                matrix.postTranslate(f14, f11);
            }
        } else {
            matrix.setRotate(i12);
            if (i12 == 90 || i12 == 270) {
                matrix.postScale(f12, f10);
                if (i12 != 90) {
                    f11 = 0.0f;
                }
                if (i12 != 270) {
                    height = 0.0f;
                }
                matrix.postTranslate(f11, height);
            } else {
                matrix.postScale(f10, f12);
                if (i12 != 180) {
                    height = 0.0f;
                }
                if (i12 != 180) {
                    f11 = 0.0f;
                }
                matrix.postTranslate(height, f11);
            }
        }
        for (int i13 = 0; i13 < jArr.length; i13++) {
            RectF rectF = new RectF();
            rectFArr[i13] = rectF;
            rectF.set(jArr[i13].f6777a);
            this.f16147h.mapRect(rectFArr[i13]);
            this.f16145g.mapRect(rectFArr[i13]);
            matrix.mapRect(rectFArr[i13]);
        }
        return rectFArr;
    }

    public final boolean n() {
        return this.f16138b0 && a.C0015a.f1707a.f1706a == 2;
    }

    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public final Pair<Integer, Rect> o(int i10, int i11, boolean z4) {
        List<Rect> faceFeaturesRect = getFaceFeaturesRect();
        this.f16134V = -2;
        float f10 = i10;
        float f11 = i11;
        RectF rectF = new RectF(f10, f11, f10, f11);
        this.f16151k.mapRect(rectF);
        Log.d("FaceView", "onFaceTapUpEvent: click = (" + rectF.centerX() + ab.b + rectF.centerY() + "), isDoubleClick = " + z4 + ", crop region = " + this.f16164y, new Object[0]);
        if (faceFeaturesRect != null) {
            for (int i12 = 0; i12 < faceFeaturesRect.size(); i12++) {
                Rect rect = faceFeaturesRect.get(i12);
                k(rect, f16133i0[i12]);
                StringBuilder sb2 = new StringBuilder("onFaceTapUpEvent: faceFeaturesRect-");
                sb2.append(i12);
                sb2.append(" = ");
                RectF rectF2 = this.f16150j;
                sb2.append(rectF2);
                sb2.append(", Rect = ");
                sb2.append(rect);
                Log.d("FaceView", sb2.toString(), new Object[0]);
                if (rectF2.contains(rectF)) {
                    if (!z4) {
                        this.f16134V = i12;
                        setRectState(1);
                        a aVar = this.f16148h0;
                        aVar.removeMessages(1);
                        aVar.sendEmptyMessage(3);
                    }
                    Log.d("FaceView", C0644w3.i("onFaceTapUpEvent: click face features item ", i12), new Object[0]);
                    return new Pair<>(Integer.valueOf(i12), rect);
                }
            }
        }
        return new Pair<>(-1, null);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16148h0.removeCallbacksAndMessages(null);
        f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z4;
        float f10;
        int iB;
        int iB2;
        float f11;
        if (this.e) {
            return;
        }
        ValueAnimator valueAnimator = this.f16141d0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            this.f16156p = getFaces();
        }
        P5.J[] jArr = this.f16156p;
        if (jArr == null || jArr.length == 0 || this.f16152l == null) {
            return;
        }
        canvas.save();
        List<Rect> faceFeaturesRect = getFaceFeaturesRect();
        int i10 = 0;
        if (faceFeaturesRect != null) {
            int i11 = this.f16134V;
            if (i11 >= 0) {
                int size = faceFeaturesRect.size();
                int i12 = this.f16134V;
                if (size > i12) {
                    j(canvas, faceFeaturesRect.get(i12), this.f16134V);
                }
            } else if (i11 == -1) {
                for (int i13 = 0; i13 < faceFeaturesRect.size(); i13++) {
                    j(canvas, faceFeaturesRect.get(i13), i13);
                }
            }
            canvas.restore();
            LogC.v("FaceView", "onDraw face feature: done", new Object[0]);
            return;
        }
        Rect eyeRect = getEyeRect();
        boolean zN = n();
        RectF rectF = this.f16150j;
        if (zN && eyeRect != null) {
            Rect rect = C2198b.f20665c;
            if (!eyeRect.equals(rect)) {
                int i14 = this.f16140c0;
                if (i14 != 2 && i14 != 4) {
                    canvas.save();
                    Rect eyeRect2 = getEyeRect();
                    if (!rect.equals(eyeRect2)) {
                        s(eyeRect2, rectF);
                    }
                    float fCenterX = rectF.centerX();
                    float fCenterY = rectF.centerY();
                    float fMax = Math.max(rectF.width(), rectF.height()) / 2.0f;
                    i5.l lVar = this.f16162w;
                    lVar.getClass();
                    lVar.f22627a.o(fCenterX, fCenterY, fMax, i5.h.f22607o, C3294f.b(1.33f), i5.h.f22606n);
                    float f12 = fMax * 2.0f;
                    i5.w wVar = lVar.f22627a;
                    if (f12 < 100.0f) {
                        z4 = true;
                        f10 = 1.091f;
                        iB = 0;
                    } else {
                        if (f12 < 220.0f) {
                            iB2 = C3294f.b(12.364f);
                            wVar.f22368I = C3294f.b(5.818f);
                            f11 = 1.455f;
                        } else if (f12 >= 220.0f) {
                            iB2 = C3294f.b(12.364f);
                            wVar.f22368I = C3294f.b(5.818f);
                            f11 = 1.818f;
                        } else {
                            z4 = false;
                            f10 = 0.0f;
                            iB = 0;
                        }
                        f10 = f11;
                        iB = iB2;
                        z4 = false;
                    }
                    wVar.getClass();
                    float fB = C3294f.b(f10);
                    wVar.f22357p = fB;
                    wVar.f22347f.setStrokeWidth(fB);
                    wVar.k(wVar.f22357p);
                    if (z4) {
                        iB = (int) (((double) C3294f.b(12.364f)) * (f12 / 100.0f));
                        wVar.f22368I = (int) (((double) C3294f.b(5.818f)) * r3);
                    }
                    float f13 = iB;
                    wVar.f22379U = f13;
                    wVar.f22380V = f13;
                    wVar.f22381W = f13;
                    wVar.f22382X = f13;
                    wVar.L = f13;
                    wVar.f22371M = f13;
                    wVar.q();
                    wVar.a(canvas);
                    canvas.restore();
                }
                LogC.v("FaceView", "onDraw eye: done", new Object[0]);
                return;
            }
        }
        while (true) {
            P5.J[] jArr2 = this.f16156p;
            if (i10 >= jArr2.length) {
                canvas.restore();
                return;
            }
            rectF.set(jArr2[i10].f6777a);
            s(this.f16156p[i10].f6777a, rectF);
            this.f16163x.getClass();
            P5.J j10 = this.f16156p[i10];
            i(canvas, rectF);
            i10++;
        }
    }

    public final void p(int i10, String str) {
        int i11 = 0;
        this.f16146g0 = str;
        if (i10 > 0) {
            a aVar = this.f16148h0;
            aVar.removeMessages(4);
            this.f16144f0 = getResources().getQuantityString(R.plurals.eok, i10, Integer.valueOf(i10));
            if (i10 == 1) {
                switch (str) {
                    case "1_1":
                        i11 = R.string.es1;
                        break;
                    case "1_2":
                        i11 = R.string.erz;
                        break;
                    case "1_3":
                        i11 = R.string.es0;
                        break;
                    case "2_1":
                        i11 = R.string.es6;
                        break;
                    case "2_2":
                        i11 = R.string.es2;
                        break;
                    case "2_3":
                        i11 = R.string.ery;
                        break;
                    case "3_1":
                        i11 = R.string.es5;
                        break;
                    case "3_2":
                        i11 = R.string.es3;
                        break;
                    case "3_3":
                        i11 = R.string.es4;
                        break;
                }
                if (i11 > 0) {
                    this.f16144f0 += ab.b + getResources().getString(i11);
                }
            }
            aVar.sendEmptyMessageDelayed(4, 500L);
        }
    }

    public final void q(int i10) {
        f();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16141d0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new V.f(this, 1));
        this.f16141d0.addListener(new C1420d(this, 1));
        this.f16141d0.setDuration(i10);
        this.f16141d0.start();
    }

    public final void r(P5.J[] jArr, Rect rect, Rect rect2, boolean z4) {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        String strE;
        int length = jArr != null ? jArr.length : 0;
        LogC.v("FaceView", C0644w3.i("Num of faces = ", length), new Object[0]);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && this.f16137a0) {
            if (length != 0) {
                a.c.f9022s.a();
            } else {
                a.c.f9022s.b(false);
            }
        }
        int currentFaceSize = getCurrentFaceSize();
        boolean z10 = length != currentFaceSize;
        setFaceChanged(z10);
        if (C0628t2.f402f.d) {
            if (length == 1) {
                P5.J j10 = jArr[0];
                Rect rectF = com.android.camera.data.data.v.f();
                int iWidth = com.android.camera.data.data.v.f().width() / 3;
                int iHeight = com.android.camera.data.data.v.f().height() / 3;
                Rect rect3 = j10.f6777a;
                RectF rectF2 = this.f16150j;
                s(rect3, rectF2);
                int i14 = com.android.camera.data.data.j.T() ? C3294f.f28101g / 6 : 0;
                Rect rect4 = new Rect();
                int i15 = this.b;
                if (i15 == 0) {
                    float f10 = (rectF2.left + rectF2.right) / 2.0f;
                    float f11 = (rectF2.top + rectF2.bottom) / 2.0f;
                    rect4.set(iWidth, i14 + iHeight, iWidth * 2, (iHeight * 2) + i14);
                    strE = e(rect4, f10, f11);
                    str = "setFaces: activeArraySize=";
                } else if (i15 == 90) {
                    int i16 = C3294f.f28100f;
                    str = "setFaces: activeArraySize=";
                    float f12 = ((rectF2.left + rectF2.right) / 2.0f) + i16;
                    float f13 = (rectF2.top + rectF2.bottom) / 2.0f;
                    int i17 = i14 + i16;
                    int i18 = rectF.top;
                    rect4.set(i17 - ((iHeight * 2) + i18), iWidth, i17 - (i18 + iHeight), iWidth * 2);
                    strE = e(rect4, f12, f13);
                } else {
                    str = "setFaces: activeArraySize=";
                    if (i15 == 180) {
                        float f14 = ((rectF2.left + rectF2.right) / 2.0f) + C3294f.f28101g;
                        int i19 = C3294f.f28100f;
                        float f15 = ((rectF2.top + rectF2.bottom) / 2.0f) + i19;
                        int i20 = i14 + rectF.top;
                        rect4.set(iWidth, i19 - ((iHeight * 2) + i20), iWidth * 2, i19 - (i20 + iHeight));
                        strE = e(rect4, f14, f15);
                    } else if (i15 == 270) {
                        float f16 = (rectF2.left + rectF2.right) / 2.0f;
                        float f17 = ((rectF2.top + rectF2.bottom) / 2.0f) + C3294f.f28101g;
                        rect4.set(i14 + iHeight, iWidth, (iHeight * 2) + i14, iWidth * 2);
                        strE = e(rect4, f16, f17);
                    } else {
                        strE = "";
                    }
                }
                if (!strE.equals(this.f16146g0)) {
                    p(length, strE);
                }
            } else {
                str = "setFaces: activeArraySize=";
                if (length == 0) {
                    this.f16146g0 = null;
                    this.f16148h0.removeMessages(4);
                } else if (z10) {
                    p(length, "");
                }
            }
            i10 = 1;
        } else {
            str = "setFaces: activeArraySize=";
            i10 = 1;
        }
        if (length == i10) {
            s(jArr[0].f6777a, this.f16135W);
        } else {
            this.f16135W.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if ((length == 0 && currentFaceSize == 0) || this.f16140c0 == 4) {
            return;
        }
        this.f16142e0 = rect;
        this.f16164y = rect2;
        if (this.f16138b0) {
            P5.J[] jArr2 = this.f16153m;
            boolean z11 = jArr2 != null && jArr2.length > 0;
            StringBuilder sbH = A.P.h("setFaces: existFaceLastFrame=", ", frameType=", z11);
            Ca.a aVar = a.C0015a.f1707a;
            sbH.append(aVar.f1706a);
            sbH.append(", rectState=");
            sbH.append(this.f16140c0);
            sbH.append(", rectAlpha=");
            Paint paint = this.f16160t;
            sbH.append(paint.getAlpha());
            LogC.v("FaceView", sbH.toString(), new Object[0]);
            if (jArr != null && jArr.length > 0 && ((i13 = this.f16140c0) == 1 || i13 == 3)) {
                int i21 = aVar.f1706a;
                if (i21 == 0) {
                    this.f16162w.a(4);
                    postInvalidate();
                } else if (i21 == 1) {
                    if (z11 && !C2198b.f20665c.equals(this.f16153m[0].b.f20666a)) {
                        Log.v("FaceView", "setFaces: eye 2 face");
                        setRectState(1);
                        a aVar2 = this.f16148h0;
                        aVar2.removeMessages(1);
                        aVar2.sendEmptyMessage(2);
                        post(new H1(this, 15));
                    }
                    if (paint.getAlpha() == 0) {
                        Log.d("FaceView", "setFaces: make face visible", new Object[0]);
                        post(new RunnableC0650y(this, 23));
                    }
                } else if (i21 == 2) {
                    if (!z11) {
                        Log.v("FaceView", "setFaces: make eye visible");
                        C2198b c2198b = jArr[0].b;
                        setRectState(1);
                        a aVar3 = this.f16148h0;
                        aVar3.removeMessages(1);
                        aVar3.sendEmptyMessage(2);
                        post(new RunnableC0568h1(5, this, c2198b));
                    } else if (this.f16153m[0].b.b != jArr[0].b.b) {
                        Log.d("FaceView", "setFaces: switch eye", new Object[0]);
                        C2198b c2198b2 = jArr[0].b;
                        setRectState(1);
                        a aVar4 = this.f16148h0;
                        aVar4.removeMessages(1);
                        aVar4.sendEmptyMessage(2);
                        post(new RunnableC0568h1(5, this, c2198b2));
                    }
                }
            }
        }
        synchronized (this.f16155o) {
            try {
                this.f16153m = jArr;
                StringBuilder sb2 = new StringBuilder(str);
                sb2.append(rect);
                sb2.append(" cropRegion=");
                sb2.append(rect2);
                sb2.append(" face=");
                sb2.append(length != 0 ? this.f16153m[0].f6777a.toString() : "null");
                LogC.v("FaceView", sb2.toString(), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i22 = this.f16158r;
        if (i22 >= 5) {
            i11 = 1;
            i12 = 0;
        } else {
            i11 = 1;
            i12 = i22 + 1;
        }
        P5.J[] jArr3 = this.f16153m;
        P5.J[] jArr4 = this.f16157q;
        if (jArr3 == null || jArr3.length < i11) {
            jArr4[i12] = null;
        } else {
            P5.J j11 = jArr3[0];
            int i23 = 1;
            while (i23 < jArr3.length) {
                P5.J[] jArr5 = jArr4;
                if (((double) (jArr3[i23].f6777a.height() * jArr3[i23].f6777a.width())) - ((((double) j11.f6777a.width()) * 1.1d) * ((double) j11.f6777a.height())) > 0.0d && jArr3[i23].f6777a.width() - j11.f6777a.width() > 70) {
                    j11 = jArr3[i23];
                }
                i23++;
                jArr4 = jArr5;
            }
            jArr4[i12] = j11;
        }
        this.f16158r = i12;
        Matrix matrix = this.f16147h;
        matrix.reset();
        Matrix matrix2 = this.f16145g;
        matrix2.reset();
        this.f16149i.reset();
        this.f16151k.reset();
        Xb.H.d(matrix, this.f16142e0, this.f16164y);
        boolean z12 = this.f16139c;
        int i24 = this.f16136a;
        J2 j22 = this.f16152l;
        C0535a3.z(matrix2, z12, i24, j22.f77s, j22.f78t, getWidth() / 2, getHeight() / 2, this.f16142e0.width(), this.f16142e0.height());
        if (this.f16140c0 != 2) {
            postInvalidate();
        }
        if (z10 && ((z4 || this.f16134V == -1) && length > 0)) {
            setRectState(1);
            a aVar5 = this.f16148h0;
            aVar5.removeMessages(1);
            aVar5.sendEmptyMessage(3);
        }
        if (this.f16140c0 == 2 || !this.f16159s) {
            return;
        }
        P5.J[] jArr6 = this.f16157q;
        int length2 = jArr6.length;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        while (true) {
            if (i26 >= length2) {
                int length3 = jArr6.length - i25;
                int i31 = i27 / length3;
                int i32 = i28 / length3;
                int i33 = i29 / length3;
                int i34 = i30 / length3;
                int i35 = i31 / 3;
                int i36 = i35 > 90 ? i35 : 90;
                for (P5.J j12 : jArr6) {
                    if (j12 != null) {
                        Rect rect5 = j12.f6777a;
                        if (Math.abs((rect5.right - rect5.left) - i31) > i36 || Math.abs(j12.f6777a.left - i33) > 120 || Math.abs(j12.f6777a.top - i34) > 120) {
                        }
                    }
                }
                this.d = i31 > 670 || i32 > 670;
                if (this.f16140c0 != 3) {
                    long hideTimeDelay = getHideTimeDelay();
                    if (this.f16140c0 == 2) {
                        return;
                    }
                    setRectState(3);
                    a aVar6 = this.f16148h0;
                    aVar6.removeMessages(1);
                    aVar6.sendEmptyMessageDelayed(1, hideTimeDelay);
                    return;
                }
                return;
            }
            P5.J j13 = jArr6[i26];
            if (j13 == null) {
                i25++;
                if (i25 >= 3) {
                    break;
                }
            } else {
                Rect rect6 = j13.f6777a;
                int i37 = rect6.right;
                int i38 = rect6.left;
                int i39 = (i37 - i38) + i27;
                int i40 = rect6.bottom;
                int i41 = rect6.top;
                i29 += i38;
                i30 += i41;
                i28 = (i40 - i41) + i28;
                i27 = i39;
            }
            i26++;
        }
        int i42 = this.f16140c0;
        if (i42 == 1 || i42 == 3) {
            return;
        }
        setRectState(1);
        a aVar7 = this.f16148h0;
        aVar7.removeMessages(1);
        aVar7.sendEmptyMessage(2);
    }

    public final void s(Rect rect, RectF rectF) {
        rectF.set(rect);
        this.f16147h.mapRect(rectF);
        this.f16145g.mapRect(rectF);
    }

    public void setCameraDisplayOrientation(int i10) {
        this.f16136a = i10;
        C0594m2.k(i10, "mCameraDisplayOrientation=", "FaceView");
    }

    @JacocoIgnore(ignore = false, key = "supportCosmeticMirrorMode", type = 0)
    public void setFaceFeaturesDisplay(int i10) {
        this.f16134V = i10;
    }

    public void setFaceRectVisible(int i10) {
        f();
        this.f16160t.setAlpha(i10 == 0 ? 255 : 0);
        this.f16161u.setAlpha(i10 == 0 ? 38 : 0);
    }

    public void setFaceStatistics(P5.J[] jArr) {
        this.f16154n = jArr;
    }

    public void setIsOCREnabled(boolean z4) {
        this.f16137a0 = z4;
    }

    public void setIsTrackEyeOn(boolean z4) {
        this.f16138b0 = z4;
    }

    public void setMirror(boolean z4) {
        this.f16139c = z4;
        Log.v("FaceView", "mMirror=" + z4);
    }

    public void setPinFace(boolean z4) {
        this.f16143f = z4;
        this.f16159s = (!z4) & this.f16159s;
    }

    public void setRectState(int i10) {
        this.f16140c0 = i10;
    }

    public void setSkipDraw(boolean z4) {
        this.e = z4;
        Log.d("FaceView", "setSkipDraw: mSkipDraw=" + this.e, new Object[0]);
    }
}
