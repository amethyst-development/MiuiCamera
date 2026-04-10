package com.android.camera.ui;

import A.C0628t2;
import A.D0;
import A.E2;
import A.E3;
import A.RunnableC0567h0;
import A.RunnableC0571i;
import A3.C0690h1;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TtsSpan;
import android.util.AttributeSet;
import android.util.Range;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.Nullable;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ZoomViewMM;
import j6.C2796a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomViewMM extends AbstractC1571c {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final /* synthetic */ int f16787s0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f16788V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f16789W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f16790a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ValueAnimator f16791b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f16792c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ArgbEvaluator f16793d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f16794e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Range<Integer> f16795f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f16796f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16797g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f16798g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16799h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f16800h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16801i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f16802i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16803j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f16804j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16805k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f16806k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16807l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f16808l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16809m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f16810m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Paint f16811n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f16812n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f16813o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f16814o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f16815p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final AtomicBoolean f16816p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16817q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final HashMap<Boolean, ArrayList<c>> f16818q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f16819r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final Ui.g f16820r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final AbstractC1571c.a.C0217a f16821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f16822t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16823u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f16824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final E2 f16825x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RunnableC0571i f16826y;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ZoomViewMM zoomViewMM = ZoomViewMM.this;
            zoomViewMM.f16790a0 = fFloatValue;
            zoomViewMM.invalidate();
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ZoomViewMM.this.f16790a0 = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ZoomViewMM.this.f16790a0 = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static class c implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f16829a;
        public float b;

        @Nullable
        public final Object clone() throws CloneNotSupportedException {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ZoomViewMM(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, -1);
        this.f16803j = -1.0f;
        this.f16805k = -1.0f;
        this.f16807l = -1.0f;
        this.f16822t = -2.14748365E9f;
        boolean z4 = true;
        this.f16788V = 1;
        this.f16802i0 = -1;
        this.f16812n0 = 600.0f;
        this.f16816p0 = new AtomicBoolean(false);
        this.f16818q0 = new HashMap<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.BaseHorizontalZoomView);
        this.f16806k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelSize(R.dimen.dhv));
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        this.f16834c = z7 ? AbstractC1571c.b.b : bVar;
        this.f16810m0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, getResources().getDimensionPixelSize(R.dimen.dfy));
        this.f16833a = typedArrayObtainStyledAttributes.getInt(3, 0);
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        this.f16820r0 = new Ui.g();
        if (this.f16833a != 0 || (!Xb.I.b(context) && this.f16834c == bVar)) {
            z4 = false;
        }
        this.f16799h = z4;
        AbstractC1571c.a.C0217a c0217a = new AbstractC1571c.a.C0217a();
        c0217a.e = new ArrayList<>();
        c0217a.f16835a = 0.0f;
        c0217a.b = 0.0f;
        c0217a.f16839h = 0.0f;
        this.f16821s = c0217a;
        this.f16793d0 = new ArgbEvaluator();
        this.f16825x = new E2(this, 17);
        this.f16826y = new RunnableC0571i(this, 21);
        this.f16808l0 = getResources().getDimensionPixelSize(R.dimen.d6a);
        this.f16819r = context.getResources().getDimensionPixelSize(R.dimen.di8);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dhp);
        this.f16815p = dimensionPixelSize;
        this.f16811n = b(dimensionPixelSize);
        if (C0628t2.f402f.d) {
            postDelayed(new A.Z(this, 19), 400L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f10, float f11, int i10, float f12) {
        int i11;
        int i12;
        int iIntValue;
        float f13;
        int i13;
        int i14;
        int i15;
        float f14;
        int iIntValue2;
        int realCount = this.b.getRealCount() - 1;
        AbstractC1571c.b bVar = this.f16834c;
        AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
        float f15 = bVar != bVar2 ? f11 : f10;
        AbstractC1571c.a.C0217a c0217a = this.f16821s;
        HashMap<Boolean, ArrayList<c>> map = this.f16818q0;
        Boolean bool = Boolean.TRUE;
        if (map.get(bool) == null) {
            bool = Boolean.FALSE;
        }
        ArrayList<c> arrayList = map.get(bool);
        if (arrayList == null) {
            c0217a.e = null;
        } else {
            c0217a.getClass();
            ArrayList<c> arrayList2 = new ArrayList<>();
            arrayList.forEach(new C1569b(0, arrayList2));
            c0217a.e = arrayList2;
        }
        AbstractC1571c.a.C0217a c0217a2 = this.f16821s;
        c0217a2.f16838g = false;
        c0217a2.d = false;
        c0217a2.f16836c = this.f16834c != bVar2 ? f10 : f11;
        boolean z4 = this.f16823u;
        c0217a2.f16840i = z4 ? f12 : -2.0f;
        c0217a2.f16837f = z4 ? Math.round(this.f16807l) : -2;
        this.b.drawBefore(this.f16821s, canvas);
        int count = 0;
        int i16 = 0;
        while (i16 < this.b.getCount()) {
            float fD = (d(i16) * i10) + f15;
            canvas.save();
            int i17 = this.f16833a;
            if (i17 == 0 && fD > this.f16805k) {
                canvas.restore();
                if (!this.f16799h) {
                    break;
                }
                f13 = fD;
                i13 = count;
                i14 = realCount;
                i15 = i16;
            } else if (i17 != 0 || fD >= this.f16803j) {
                float f16 = this.f16805k;
                float f17 = this.f16803j;
                float f18 = f16 - f17;
                if (this.f16834c == bVar2) {
                    i11 = count;
                    i12 = -1;
                    if (this.f16802i0 != -1) {
                        float f19 = realCount / 2.0f;
                        float f20 = 0.0f - ((f18 / f19) * (this.f16807l - f19));
                        float f21 = f18 + f17 + f20;
                        iIntValue = fD < f17 + f20 ? ((Integer) this.f16793d0.evaluate(MathUtils.clamp((fD - f17) / f20, 0.0f, 1.0f), Integer.valueOf(this.f16794e0), Integer.valueOf(this.f16796f0))).intValue() : -1;
                        float f22 = this.f16803j;
                        if (fD >= f22 + f20) {
                            float f23 = f18 / 2.0f;
                            if (fD < f23 + f22 + f20) {
                                iIntValue = ((Integer) this.f16793d0.evaluate(MathUtils.clamp(((fD - f22) - f20) / f23, 0.0f, 1.0f), Integer.valueOf(this.f16796f0), Integer.valueOf(this.f16804j0))).intValue();
                            }
                        }
                        if (fD > f21) {
                            iIntValue = ((Integer) this.f16793d0.evaluate(MathUtils.clamp((fD - f21) / (-f20), 0.0f, 1.0f), Integer.valueOf(this.f16798g0), Integer.valueOf(this.f16800h0))).intValue();
                        }
                        float f24 = f18 / 2.0f;
                        float f25 = this.f16803j;
                        if (fD >= f24 + f25 + f20 && fD < f21) {
                            iIntValue = ((Integer) this.f16793d0.evaluate(MathUtils.clamp((((fD - f24) - f25) - f20) / (((f21 - f24) - f20) - f25), 0.0f, 1.0f), Integer.valueOf(this.f16804j0), Integer.valueOf(this.f16798g0))).intValue();
                        }
                    } else {
                        iIntValue = i12;
                    }
                } else if (this.f16802i0 != -1) {
                    float f26 = realCount / 2.0f;
                    float f27 = 0.0f - ((f18 / f26) * (this.f16807l - f26));
                    float f28 = f18 + f17 + f27;
                    if (fD < f17 + f27) {
                        i11 = count;
                        iIntValue2 = ((Integer) this.f16793d0.evaluate(MathUtils.clamp((fD - f17) / f27, 0.0f, 1.0f), Integer.valueOf(this.f16800h0), Integer.valueOf(this.f16798g0))).intValue();
                    } else {
                        i11 = count;
                        iIntValue2 = -1;
                    }
                    float f29 = this.f16803j;
                    if (fD >= f29 + f27) {
                        float f30 = f18 / 2.0f;
                        if (fD < f30 + f29 + f27) {
                            iIntValue2 = ((Integer) this.f16793d0.evaluate(MathUtils.clamp(((fD - f29) - f27) / f30, 0.0f, 1.0f), Integer.valueOf(this.f16798g0), Integer.valueOf(this.f16804j0))).intValue();
                        }
                    }
                    if (fD > f28) {
                        iIntValue2 = ((Integer) this.f16793d0.evaluate(MathUtils.clamp((fD - f28) / (-f27), 0.0f, 1.0f), Integer.valueOf(this.f16796f0), Integer.valueOf(this.f16794e0))).intValue();
                    }
                    float f31 = f18 / 2.0f;
                    float f32 = this.f16803j;
                    if (fD >= f31 + f32 + f27 && fD < f28) {
                        iIntValue2 = ((Integer) this.f16793d0.evaluate(MathUtils.clamp((((fD - f31) - f32) - f27) / (((f28 - f31) - f27) - f32), 0.0f, 1.0f), Integer.valueOf(this.f16804j0), Integer.valueOf(this.f16796f0))).intValue();
                    }
                    iIntValue = iIntValue2;
                } else {
                    i11 = count;
                    i12 = -1;
                    iIntValue = i12;
                }
                this.f16821s.f16839h = fD;
                if (this.f16834c != bVar2) {
                    canvas.translate(f10, fD);
                } else {
                    canvas.translate(fD, f11);
                }
                f13 = fD;
                i13 = i11;
                i14 = realCount;
                i15 = i16;
                this.b.draw(this.f16821s, i16, canvas, false, 0, 0.0f, iIntValue);
                canvas.restore();
                boolean z7 = this.f16799h;
                if (z7) {
                    f14 = 0.0f;
                    if (this.f16790a0 < 0.0f) {
                        count = 0;
                    }
                    i16 = i15 + 1;
                    realCount = i14;
                    f15 = f13;
                } else {
                    f14 = 0.0f;
                }
                if (z7 || this.f16790a0 <= f14) {
                    if ((z7 && this.f16790a0 > f14) || (!z7 && this.f16790a0 < f14)) {
                        count = this.b.getCount() - 1;
                    } else if (Math.abs(f13 - f12) <= d(i15) / 2.0f) {
                        count = i15;
                    }
                }
                i16 = i15 + 1;
                realCount = i14;
                f15 = f13;
            } else {
                canvas.restore();
                if (this.f16799h) {
                    break;
                }
                f13 = fD;
                i13 = count;
                i14 = realCount;
                i15 = i16;
            }
            count = i13;
            i16 = i15 + 1;
            realCount = i14;
            f15 = f13;
        }
        int i18 = count;
        AbstractC1571c.b bVar3 = this.f16834c;
        float f33 = bVar3 != bVar2 ? f10 : f11;
        if (this.f16823u) {
            if (bVar3 == AbstractC1571c.b.f16844c) {
                canvas.save();
                canvas.translate(0.0f, f12);
                canvas.drawRect(0.0f, 0.0f, this.b.getIndicatorHeight(f33), this.f16815p, this.f16811n);
                canvas.restore();
                canvas.save();
                canvas.rotate(180.0f, this.b.getIndicatorHeight(f33) / 2.0f, f12);
                canvas.translate(0.0f, f12);
                canvas.drawRect(0.0f, 0.0f, this.b.getIndicatorHeight(f33), this.f16815p, this.f16811n);
                canvas.restore();
            } else if (bVar3 == AbstractC1571c.b.b) {
                canvas.save();
                canvas.translate(0.0f, f12);
                canvas.drawRect(this.b.getIndicatorHeight(f33), 0.0f, getWidth(), this.f16815p, this.f16811n);
                canvas.restore();
                canvas.save();
                canvas.rotate(180.0f, getWidth() - ((getWidth() - this.b.getIndicatorHeight(f33)) / 2.0f), f12);
                canvas.translate(0.0f, f12);
                canvas.drawRect(this.b.getIndicatorHeight(f33), 0.0f, getWidth(), this.f16815p, this.f16811n);
                canvas.restore();
            } else {
                canvas.save();
                canvas.translate(f12, 0.0f);
                canvas.drawRect(0.0f, 0.0f, this.f16815p, this.b.getIndicatorHeight(f33), this.f16811n);
                canvas.restore();
                canvas.save();
                canvas.rotate(180.0f, f12, this.b.getIndicatorHeight(f33) / 2.0f);
                canvas.translate(f12, 0.0f);
                canvas.drawRect(0.0f, 0.0f, this.f16815p, this.b.getIndicatorHeight(f33), this.f16811n);
                canvas.restore();
            }
        }
        if (this.f16834c != bVar2) {
            canvas.save();
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.f16817q, this.f16813o);
            canvas.restore();
            canvas.save();
            canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2.0f);
            canvas.drawRect(0.0f, 0.0f, getWidth(), this.f16817q, this.f16813o);
            canvas.restore();
        } else {
            canvas.save();
            canvas.drawRect(0.0f, 0.0f, this.f16817q, getHeight(), this.f16813o);
            canvas.restore();
            canvas.save();
            canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2.0f);
            canvas.drawRect(0.0f, 0.0f, this.f16817q, getHeight(), this.f16813o);
            canvas.restore();
        }
        this.b.drawEdge(this.f16821s, canvas);
        if (!this.f16823u || this.b.getCount() <= 0) {
            return;
        }
        canvas.save();
        if (this.f16834c != bVar2) {
            canvas.translate(f10, f12);
        } else {
            canvas.translate(f12, f11);
        }
        this.b.draw(MathUtils.clamp(i18, 0, this.b.getCount() - 1), canvas, true, 0, 0.0f);
        canvas.restore();
    }

    public final Paint b(float f10) {
        LinearGradient linearGradient = this.f16834c != AbstractC1571c.b.f16843a ? new LinearGradient(0.0f, 0.0f, 0.0f, f10, new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, f10, 0.0f, new int[]{ViewCompat.MEASURED_STATE_MASK, ViewCompat.MEASURED_STATE_MASK, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        return paint;
    }

    public final float c(float f10) {
        int i10;
        if (this.f16833a != 1) {
            return e(1) * f10;
        }
        float fE = 0.0f;
        int i11 = 0;
        while (true) {
            i10 = (int) f10;
            if (i11 > i10) {
                break;
            }
            fE += e(i11);
            i11++;
        }
        if (i10 == this.b.getCount() - 1) {
            return fE;
        }
        return (e((int) (f10 + 1.0f)) * (f10 - i10)) + fE;
    }

    public final float d(int i10) {
        AbstractC1571c.a aVar = this.b;
        if (aVar == null || i10 >= Math.max(aVar.getCount(), this.b.getRealCount())) {
            return 0.0f;
        }
        return this.b.measureGapMm(i10);
    }

    public final float e(int i10) {
        float fD = d(i10);
        return (this.f16833a == 0 || !((this.b.needVirtual() || this.b.needSample()) && i10 == 1)) ? this.b.needVirtual() ? fD * this.b.mRealInterval : this.b.needSample() ? fD / this.b.mSampleInterval : fD : this.b.measureGapMm(i10);
    }

    public final void f() {
        this.f16807l = -1.0f;
        int i10 = com.android.camera.module.L.f15593a;
        if ((i10 == 167 || i10 == 169 || i10 == 180) && this.f16833a != 1) {
            this.f16807l = 0.0f;
        }
        this.f16809m = 0.0f;
        this.f16823u = true;
        this.f16789W = 0.0f;
        this.f16790a0 = 0.0f;
        ValueAnimator valueAnimator = this.f16791b0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f16791b0.cancel();
        this.f16791b0 = null;
    }

    public final void g() {
        AtomicBoolean atomicBoolean = this.f16816p0;
        atomicBoolean.compareAndSet(false, true);
        HashMap<Boolean, ArrayList<c>> map = this.f16818q0;
        Boolean bool = Boolean.TRUE;
        ArrayList<c> arrayList = map.containsKey(bool) ? map.get(bool) : map.get(Boolean.FALSE);
        if (arrayList == null || arrayList.isEmpty()) {
            atomicBoolean.compareAndSet(true, false);
            return;
        }
        arrayList.forEach(new C0690h1(this, 13));
        invalidate();
        postDelayed(new RunnableC0567h0(this, 24), 50L);
    }

    public AbstractC1571c.a getDrawAdapter() {
        return this.b;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        return 1.0f;
    }

    public int getSlideForm() {
        return this.f16833a;
    }

    public final void h(float f10, int i10, int i11) {
        J j10 = this.b;
        if (j10 == null || !(j10 instanceof AbstractC1571c.InterfaceC0218c)) {
            return;
        }
        ((AbstractC1571c.InterfaceC0218c) j10).onPositionSelect(this, f10, 3, i10, i11);
        removeCallbacks(this.f16826y);
        postDelayed(this.f16826y, 500L);
    }

    public final void i(AbstractC1571c.a aVar, int i10) {
        if (C0628t2.f402f.d) {
            setClickable(true);
        }
        this.f16824w = aVar.mSlideType;
        f();
        this.b = aVar;
        setRotate(i10);
        this.b.setSlideForm(this.f16833a);
        this.b.setLayoutType(this.f16834c);
    }

    public final void j(float f10) {
        AbstractC1571c.a aVar = this.b;
        if (aVar == null) {
            return;
        }
        boolean z4 = this.f16823u;
        final float f11 = this.f16807l;
        if (!TextUtils.isEmpty(aVar.mSlideType) && !this.b.mSlideType.equals(this.f16824w)) {
            f();
        }
        if (f10 == -3.0f || f10 == -2.0f) {
            z = f10 == -3.0f;
            this.f16823u = z;
            AbstractC1571c.a aVar2 = this.b;
            aVar2.setCurrentValue(z ? (String) ((com.android.camera.fragment.manually.adapter.b) aVar2).mapPositionToValue(this.f16807l) : null);
            invalidate();
            if (z4 == this.f16823u && this.f16807l == f11) {
                return;
            }
            post(this.f16826y);
            return;
        }
        AbstractC1571c.a aVar3 = this.b;
        AbstractC1571c.a.b bVar = aVar3.mLineColor;
        if (bVar == null) {
            this.f16802i0 = -1;
        } else {
            this.f16802i0 = 1;
            this.f16804j0 = bVar.e;
            this.f16794e0 = bVar.f16841a;
            this.f16796f0 = bVar.b;
            this.f16798g0 = bVar.f16842c;
            this.f16800h0 = bVar.d;
        }
        if (!aVar3.needFuzzy()) {
            f10 = Math.round(f10);
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 >= this.b.getRealCount()) {
            f10 = this.b.getRealCount() - 1;
        }
        this.f16823u = true;
        AbstractC1571c.a aVar4 = this.b;
        aVar4.setCurrentValue((String) ((com.android.camera.fragment.manually.adapter.b) aVar4).mapPositionToValue(f10));
        this.f16807l = f10;
        this.f16790a0 = 0.0f;
        this.f16789W = 0.0f;
        ValueAnimator valueAnimator = this.f16791b0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f16791b0.cancel();
            this.f16791b0 = null;
        }
        invalidate();
        if (f11 >= 0.0f && this.f16807l != f11) {
            z = true;
        }
        if (z4 != this.f16823u || z) {
            if (this.f16833a == 1 && z && Math.abs(this.f16807l - f11) < 2.0f && !this.b.needSample()) {
                post(new Runnable() { // from class: com.android.camera.ui.C0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZoomViewMM zoomViewMM = this.f15964a;
                        float f12 = zoomViewMM.f16807l;
                        boolean z7 = f12 > f11;
                        HashMap<Boolean, ArrayList<ZoomViewMM.c>> map = zoomViewMM.f16818q0;
                        boolean z10 = !z7;
                        if (map.get(Boolean.valueOf(z10)) != null) {
                            map.remove(Boolean.valueOf(z10));
                        }
                        ArrayList<ZoomViewMM.c> arrayList = map.get(Boolean.valueOf(z7));
                        if (arrayList != null && arrayList.size() > 0) {
                            arrayList.removeIf(new D0(4));
                        }
                        if (arrayList == null || arrayList.size() == 0) {
                            map.clear();
                            arrayList = new ArrayList<>();
                            map.put(Boolean.valueOf(z7), arrayList);
                        }
                        float fMapRealToLineIndex = zoomViewMM.b.mapRealToLineIndex(f12);
                        ZoomViewMM.c cVar = new ZoomViewMM.c();
                        cVar.f16829a = fMapRealToLineIndex;
                        cVar.b = 0.0f;
                        arrayList.add(cVar);
                        if (zoomViewMM.f16816p0.get()) {
                            return;
                        }
                        zoomViewMM.g();
                    }
                });
            }
            post(this.f16826y);
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.f16791b0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f16791b0.cancel();
        }
        if (Math.abs(this.f16790a0) < 0.01f) {
            this.f16790a0 = 0.0f;
            return;
        }
        long jAbs = (long) ((Math.abs(this.f16790a0) * 700.0f) / this.f16812n0);
        if (jAbs < 150) {
            jAbs = 150;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(this.f16790a0, 0.0f).setDuration(jAbs);
        this.f16791b0 = duration;
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f16791b0.addUpdateListener(new a());
        this.f16791b0.addListener(new b());
        this.f16791b0.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16818q0.clear();
        removeCallbacks(this.f16825x);
        removeCallbacks(this.f16826y);
        ValueAnimator valueAnimator = this.f16791b0;
        if (valueAnimator != null) {
            this.f16790a0 = 0.0f;
            valueAnimator.cancel();
            this.f16791b0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int paddingLeft;
        int i10;
        int width;
        int paddingRight;
        float height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.f16806k0;
        AbstractC1571c.b bVar = this.f16834c;
        if (bVar != AbstractC1571c.b.b) {
            if (bVar == AbstractC1571c.b.f16844c) {
                paddingLeft = getPaddingLeft();
                i10 = this.f16810m0;
            }
            float f10 = height;
            if (this.b != null) {
                return;
            }
            float f11 = this.f16801i;
            AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
            if (f11 == 0.0f) {
                if (this.f16834c != bVar2) {
                    width = getHeight() - getPaddingTop();
                    paddingRight = getPaddingBottom();
                } else {
                    width = getWidth() - getPaddingLeft();
                    paddingRight = getPaddingRight();
                }
                this.f16801i = width - paddingRight;
            }
            float f12 = this.f16817q;
            float f13 = (this.f16801i * 3.0f) / 10.0f;
            if (f12 != f13) {
                this.f16817q = f13;
                LinearGradient linearGradient = this.f16834c != bVar2 ? new LinearGradient(0.0f, 0.0f, 0.0f, f13, new int[]{ViewCompat.MEASURED_STATE_MASK, -1728053248, 0}, new float[]{0.0f, 0.3f, 1.0f}, Shader.TileMode.CLAMP) : new LinearGradient(0.0f, 0.0f, f13, 0.0f, new int[]{ViewCompat.MEASURED_STATE_MASK, -1728053248, 0}, new float[]{0.0f, 0.3f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                paint.setShader(linearGradient);
                this.f16813o = paint;
            }
            int i11 = this.f16799h ? -1 : 1;
            float f14 = this.f16803j;
            float fE = A.X.e(this.f16805k, f14, 2.0f, f14) + this.f16792c0;
            float fC = fE - (1 == this.f16788V ? ((c(this.f16807l) * i11) - this.f16789W) - this.f16790a0 : c(this.f16807l) * i11);
            if (this.f16834c != bVar2) {
                a(canvas, f10, fC, i11, fE);
                return;
            } else {
                a(canvas, fC, f10, i11, fE);
                return;
            }
        }
        paddingLeft = getPaddingLeft();
        i10 = this.f16808l0;
        height = paddingLeft + i10;
        float f102 = height;
        if (this.b != null) {
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.f16833a == 0 && this.b != null) {
            accessibilityNodeInfo.setScrollable(true);
            int i10 = (int) this.f16807l;
            if (isEnabled() && i10 > 0) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (isEnabled() && i10 < this.b.getRealCount() - 1) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, this.b.getRealCount(), i10));
            C2796a.f(accessibilityNodeInfo, getContext().getString(R.string.eu1));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        AbstractC1571c.b bVar = this.f16834c;
        AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
        if ((bVar != bVar2 ? View.MeasureSpec.getMode(i11) : View.MeasureSpec.getMode(i10)) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        setMeasuredDimension(size, size2);
        this.f16803j = this.f16834c != bVar2 ? getPaddingTop() : getPaddingLeft();
        float paddingTop = this.f16834c != bVar2 ? size2 - getPaddingTop() : size - getPaddingRight();
        this.f16805k = paddingTop;
        AbstractC1571c.a.C0217a c0217a = this.f16821s;
        float f10 = this.f16803j;
        float f11 = this.f16819r;
        c0217a.f16835a = f10 + f11;
        c0217a.b = paddingTop - f11;
        float paddingTop2 = this.f16834c != bVar2 ? (size2 - getPaddingTop()) - getPaddingBottom() : (size - getPaddingLeft()) - getPaddingRight();
        if (this.f16801i != paddingTop2) {
            this.f16822t = -2.14748365E9f;
            this.f16801i = paddingTop2;
        }
        this.f16812n0 = this.f16801i * 0.66f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x015e, code lost:
    
        if (r5 > 0.0f) goto L121;
     */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150  */
    @Override // com.android.camera.ui.AbstractC1571c, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4 = false;
        if (this.f16833a != 0 || !isShown() || !isEnabled() || !super.onTouchEvent(motionEvent) || this.b == null) {
            return false;
        }
        if (getContext() instanceof Camera) {
            Camera camera = (Camera) getContext();
            if (camera == null) {
                Log.w("ZoomViewMM", "onTouchEvent: no context", new Object[0]);
                return false;
            }
            com.android.camera.module.J j10 = camera.Si().f18266i;
            if (j10 != null && j10.getUserEventMgr().isIgnoreTouchEvent() && !j10.getCameraManager().i0()) {
                float f10 = this.f16807l;
                if ((f10 == 0.0f || f10 == this.b.getRealCount() - 1) && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
                    k();
                    invalidate();
                }
                this.f16789W = 0.0f;
                return false;
            }
        }
        int action = motionEvent.getAction();
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        if (action == 0) {
            Range<Integer> defaultPositionRange = this.b.getDefaultPositionRange();
            this.f16795f = defaultPositionRange;
            if (defaultPositionRange != null) {
                this.f16797g = ((((Integer) this.f16795f.getUpper()).intValue() - ((Integer) this.f16795f.getLower()).intValue()) / 2) + ((Integer) defaultPositionRange.getLower()).intValue();
            }
            if (!C0628t2.f402f.d) {
                this.f16809m = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
            }
            float f11 = this.f16807l;
            this.f16822t = f11;
            this.f16814o0 = Math.abs(f11 - this.f16797g);
            this.f16789W = 0.0f;
            ValueAnimator valueAnimator = this.f16791b0;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                Log.i("ZoomViewMM", "in spring, ignore touch", new Object[0]);
                return false;
            }
            this.f16790a0 = 0.0f;
            E2 e2 = this.f16825x;
            if (e2 != null) {
                removeCallbacks(e2);
            }
            if (!this.f16823u) {
                this.f16823u = true;
                float fClamp = MathUtils.clamp(this.f16807l, 0.0f, this.b.getRealCount() - 1);
                this.f16807l = fClamp;
                h(fClamp, !this.b.isIndexSample(fClamp) ? 1 : 0, 0);
                invalidate();
            }
        } else if (action == 1) {
            this.f16809m = 0.0f;
            this.f16822t = -2.14748365E9f;
            if (1 == this.f16788V) {
                float f12 = this.f16807l;
                if (!this.b.needSample() && !this.b.needFuzzy()) {
                    if (Math.abs(this.f16789W) >= e(1) / 2.0f) {
                        if (this.f16799h) {
                            this.f16807l += this.f16789W > 0.0f ? 1 : -1;
                        } else {
                            this.f16807l += this.f16789W <= 0.0f ? 1 : -1;
                        }
                    }
                    this.f16807l = MathUtils.clamp(this.f16807l, 0.0f, this.b.getRealCount() - 1);
                }
                this.f16789W = 0.0f;
                float f13 = this.f16807l;
                if (f12 != f13) {
                    h(f13, 0, 1);
                }
                float f14 = this.f16807l;
                if (f14 == 0.0f || f14 == this.b.getRealCount() - 1) {
                    k();
                } else {
                    this.f16790a0 = 0.0f;
                }
                invalidate();
            }
            E2 e22 = this.f16825x;
            if (e22 != null) {
                postDelayed(e22, 1000L);
            }
            AbstractC1571c.e eVar = this.d;
            if (eVar != null) {
                eVar.onTouchUpState(3);
            }
        } else if (action == 2) {
            if (C0628t2.f402f.d && this.f16809m == 0.0f) {
                this.f16809m = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
            }
            if (this.f16822t == -2.14748365E9f) {
                float f15 = this.f16807l;
                this.f16822t = f15;
                this.f16814o0 = Math.abs(f15 - this.f16797g);
                this.f16809m = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
                this.f16789W = 0.0f;
            }
            float y10 = (this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16809m;
            AbstractC1571c.a aVar = this.b;
            float fE = (aVar == null || !aVar.needFuzzy()) ? (int) (y10 / e(1)) : y10 / e(1);
            if (this.f16795f != null) {
                this.f16814o0 = Math.max(this.f16814o0, Math.abs(fE));
                float fIntValue = ((Integer) this.f16795f.getUpper()).intValue();
                float f16 = this.f16797g;
                float f17 = fIntValue - f16;
                float f18 = this.f16822t;
                if (f16 != f18) {
                    if (this.f16795f.contains(Integer.valueOf((int) (f18 + (this.f16799h ? fE : 0.0f - fE)))) && this.f16814o0 > f17) {
                        fE = this.f16799h ? ((int) this.f16797g) - ((int) this.f16822t) : -(((int) this.f16797g) - ((int) this.f16822t));
                        y10 = 0.0f;
                        z4 = true;
                    }
                } else if (this.f16799h || ((f16 != 0.0f || fE <= 0.0f) && (f16 != this.b.getRealCount() - 1 || fE >= 0.0f))) {
                    if (this.f16799h) {
                        float f19 = this.f16797g;
                        if (f19 != 0.0f) {
                            if (f19 == this.b.getRealCount() - 1) {
                            }
                        } else if (fE >= 0.0f) {
                        }
                    }
                    if (this.f16814o0 < f17) {
                        return true;
                    }
                    fE = fE > 0.0f ? 1.0f : -1.0f;
                    z4 = true;
                }
            }
            AbstractC1571c.a aVar2 = this.b;
            float fE2 = (aVar2 == null || !aVar2.needFuzzy()) ? y10 % e(1) : 0.0f;
            if (this.f16799h) {
                if (y10 < 0.0f) {
                    float fAbs = Math.abs(fE);
                    float f20 = this.f16822t;
                    if (fAbs >= f20) {
                        this.f16790a0 = (e(1) * (f20 - Math.abs(fE))) + fE2;
                    }
                } else if (fE >= (this.b.getRealCount() - this.f16822t) - 1.0f) {
                    this.f16790a0 = (e(1) * (fE - ((this.b.getRealCount() - this.f16822t) - 1.0f))) + fE2;
                }
            } else if (y10 >= 0.0f) {
                float f21 = this.f16822t;
                if (fE >= f21) {
                    this.f16790a0 = (e(1) * (fE - f21)) + fE2;
                }
            } else if (Math.abs(fE) >= (this.b.getRealCount() - this.f16822t) - 1.0f) {
                this.f16790a0 = (e(1) * (((this.b.getRealCount() - this.f16822t) - 1.0f) - Math.abs(fE))) + fE2;
            }
            float f22 = this.f16790a0;
            float f23 = this.f16812n0;
            float fClamp2 = MathUtils.clamp(f22, 0.0f - f23, f23);
            this.f16790a0 = fClamp2;
            float fAbs2 = Math.abs(fClamp2);
            float f24 = this.f16812n0;
            float f25 = fAbs2 / f24;
            float f26 = (f25 - ((f25 * f25) / 2.0f)) * f24;
            if (fClamp2 <= 0.0f) {
                f26 = 0.0f - f26;
            }
            this.f16790a0 = f26;
            if (!this.f16799h) {
                fE = 0.0f - fE;
            }
            float f27 = this.f16807l;
            float f28 = this.f16822t + fE;
            this.f16807l = f28;
            float fClamp3 = MathUtils.clamp(f28, 0.0f, this.b.getRealCount() - 1);
            this.f16807l = fClamp3;
            if (1 == this.f16788V) {
                this.f16789W = fE2;
                if (fClamp3 == this.b.getRealCount() - 1) {
                    if (this.f16799h) {
                        if (y10 > 0.0f) {
                            this.f16789W = 0.0f;
                        }
                    } else if (y10 < 0.0f) {
                        this.f16789W = 0.0f;
                    }
                } else if (this.f16807l != 0.0f) {
                    this.f16790a0 = 0.0f;
                } else if (this.f16799h) {
                    if (y10 < 0.0f) {
                        this.f16789W = 0.0f;
                    }
                } else if (y10 > 0.0f) {
                    this.f16789W = 0.0f;
                }
            }
            float f29 = this.f16807l;
            if (f27 != f29) {
                this.f16823u = true;
                h(f29, !this.b.isIndexSample(f29) ? 1 : 0, 2);
            }
            if (z4) {
                float f30 = this.f16807l;
                this.f16822t = f30;
                this.f16814o0 = Math.abs(f30 - this.f16797g);
                this.f16809m = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
            }
            invalidate();
        } else if (action == 3) {
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (this.f16833a != 0 || !isEnabled()) {
            return false;
        }
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        int i11 = (int) this.f16807l;
        if (i10 == 8192 && i11 > 0) {
            float f10 = i11 - 1;
            J j10 = this.b;
            if (j10 != null && (j10 instanceof AbstractC1571c.InterfaceC0218c)) {
                ((AbstractC1571c.InterfaceC0218c) j10).onPositionSelect(this, f10, 7, 0);
                removeCallbacks(this.f16826y);
                postDelayed(this.f16826y, 500L);
            }
            j(f10);
        } else if (i10 == 4096 && i11 < this.b.getRealCount() - 1) {
            float f11 = i11 + 1;
            J j11 = this.b;
            if (j11 != null && (j11 instanceof AbstractC1571c.InterfaceC0218c)) {
                ((AbstractC1571c.InterfaceC0218c) j11).onPositionSelect(this, f11, 7, 0);
                removeCallbacks(this.f16826y);
                postDelayed(this.f16826y, 500L);
            }
            j(f11);
        }
        return true;
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence charSequence) {
        if (charSequence == null || charSequence.equals(this.e)) {
            return;
        }
        this.e = charSequence.toString();
        post(this.f16826y);
    }

    public void setContentDescriptionAddValue(String str) {
        if (!this.f16823u) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str2 = this.e;
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) str2);
        }
        if (!str.isEmpty()) {
            try {
                TtsSpan ttsSpanBuild = new TtsSpan.CardinalBuilder().setNumber(Long.parseLong(str)).build();
                SpannableString spannableString = new SpannableString(str);
                spannableString.setSpan(ttsSpanBuild, 0, str.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            } catch (NumberFormatException unused) {
                spannableStringBuilder.append((CharSequence) str);
            }
        }
        if (spannableStringBuilder.length() == 0) {
            spannableStringBuilder.append((CharSequence) "-1");
        }
        super.setContentDescription(spannableStringBuilder);
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setLayoutType(AbstractC1571c.b bVar) {
        this.f16834c = bVar;
        this.f16799h = this.f16833a == 0 && (Xb.I.b(getContext()) || this.f16834c != AbstractC1571c.b.f16843a);
        this.f16811n = b(this.f16815p);
        super.setLayoutType(bVar);
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setRotate(int i10) {
        AbstractC1571c.a aVar = this.b;
        if (aVar != null) {
            aVar.setRotate(i10);
            invalidate();
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setSelectOffset(float f10) {
        this.f16792c0 = f10;
        invalidate();
    }

    public void setSlideForm(int i10) {
        if (this.f16833a != i10) {
            this.f16833a = i10;
            AbstractC1571c.a aVar = this.b;
            if (aVar != null) {
                aVar.setSlideForm(i10);
            }
            setLayoutType(this.f16834c);
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setTipsStatesChangesListener(AbstractC1571c.d dVar) {
    }

    public ZoomViewMM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
