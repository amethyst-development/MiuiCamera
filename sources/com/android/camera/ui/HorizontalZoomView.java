package com.android.camera.ui;

import A.C0542c0;
import A.E3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class HorizontalZoomView extends AbstractC1571c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f16391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16397l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16398m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16399n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16400o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16401p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f16402q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f16403r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f16404s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f16405t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ValueAnimator f16406u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f16407w;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(boolean z4) {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            HorizontalZoomView horizontalZoomView = HorizontalZoomView.this;
            horizontalZoomView.f16407w = fFloatValue;
            horizontalZoomView.getClass();
            horizontalZoomView.invalidate();
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16409a;
        public final /* synthetic */ boolean b;

        public b(int i10, boolean z4) {
            this.f16409a = i10;
            this.b = z4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            HorizontalZoomView horizontalZoomView = HorizontalZoomView.this;
            horizontalZoomView.f16399n = this.f16409a;
            horizontalZoomView.f16407w = this.b ? 1.0f : 0.0f;
            horizontalZoomView.invalidate();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CharSequence f16411a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(CharSequence charSequence) {
            this.f16411a = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HorizontalZoomView.this.setAnnounceForAccessibility(this.f16411a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HorizontalZoomView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, -1);
        this.f16393h = -1.0f;
        this.f16394i = -1.0f;
        this.f16395j = -100;
        this.f16396k = -100.0f;
        this.f16398m = 0;
        this.f16399n = 0;
        this.f16407w = 1.0f;
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.BaseHorizontalZoomView);
        typedArrayObtainStyledAttributes.getDimension(1, 100.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.f16405t = Xb.I.b(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void setAnnounceForAccessibility(CharSequence charSequence) {
        super.announceForAccessibility(charSequence);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final void announceForAccessibility(CharSequence charSequence) {
        Runnable runnable = this.f16391f;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        c cVar = new c(charSequence);
        this.f16391f = cVar;
        postDelayed(cVar, 500L);
    }

    public final float b(int i10) {
        AbstractC1571c.a aVar = this.b;
        if (aVar == null || i10 >= aVar.getCount()) {
            return 0.0f;
        }
        return this.b.measureGap(i10);
    }

    public final float c(int i10) {
        AbstractC1571c.a aVar = this.b;
        if (aVar == null || i10 >= aVar.getCount()) {
            return 0.0f;
        }
        return this.b.measureWidth(i10);
    }

    public final float d(int i10) {
        int i11;
        float fB;
        float fB2;
        boolean z4 = this.f16405t;
        int count = z4 ? this.b.getCount() - 1 : 0;
        int i12 = z4 ? -1 : 1;
        float fC = (c(count) / 2.0f) + this.f16393h;
        if (count == i10 || this.b == null) {
            return fC;
        }
        for (int i13 = 0; i13 < this.b.getCount(); i13++) {
            int i14 = (i13 * i12) + count;
            if (z4) {
                if (i14 > i10) {
                    fB2 = b(i14);
                    fC = fB2 + fC;
                } else {
                    i11 = i10 - i14;
                    if (i11 >= 0 && i11 <= 1) {
                        fB = b(i14);
                        return fC + (fB * (1 - i11));
                    }
                }
            } else if (i14 < i10) {
                fB2 = b(i14);
                fC = fB2 + fC;
            } else {
                i11 = i14 - i10;
                if (i11 >= 0 && i11 <= 1) {
                    fB = b(i14);
                    return fC + (fB * (1 - i11));
                }
            }
        }
        return fC;
    }

    public final float e(float f10) {
        boolean z4 = this.f16405t;
        int i10 = 0;
        int count = z4 ? this.b.getCount() - 1 : 0;
        int count2 = z4 ? 0 : this.b.getCount() - 1;
        int i11 = z4 ? -1 : 1;
        float fC = (c(count) / 2.0f) + this.f16393h;
        if (f10 <= fC) {
            return count;
        }
        if (f10 >= this.f16394i - (c(count2) / 2.0f)) {
            return count2;
        }
        if (this.b != null) {
            while (i10 < this.b.getCount()) {
                int i12 = (i10 * i11) + count;
                i10++;
                int i13 = (i10 * i11) + count;
                fC += b(i12);
                float f11 = fC - f10;
                if (f11 >= 0.0f && f11 <= b(i12) / 2.0f) {
                    return i12 - ((i11 * f11) / b(i12));
                }
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    if (f12 <= b(i13) / 2.0f) {
                        return ((i11 * f12) / b(i13)) + i12;
                    }
                }
            }
        }
        return 0.0f;
    }

    public final void f(float f10, int i10) {
        J j10 = this.b;
        if (j10 == null || !(j10 instanceof AbstractC1571c.InterfaceC0218c)) {
            return;
        }
        ((AbstractC1571c.InterfaceC0218c) j10).onPositionSelect(this, f10, i10, 0);
    }

    public final void g(float f10) {
        float fClamp = MathUtils.clamp(e(h(f10)), 0.0f, this.b.getCount() - 1);
        J j10 = this.b;
        if (j10 == null || !(j10 instanceof AbstractC1571c.InterfaceC0218c)) {
            return;
        }
        ((AbstractC1571c.InterfaceC0218c) j10).onPositionSelect(this, fClamp, 3, 0);
    }

    public AbstractC1571c.a getDrawAdapter() {
        return this.b;
    }

    public float getSelectPointX() {
        return this.f16397l;
    }

    public final float h(float f10) {
        return MathUtils.clamp(f10, (c(0) / 2.0f) + this.f16393h, this.f16394i - (c(this.b.getCount() - 1) / 2.0f));
    }

    public final void i(float f10) {
        if (this.b != null) {
            if (f10 >= r0.getCount()) {
                f10 = this.b.getCount() - 1;
            }
            this.b.setCurrentValue(null);
            int i10 = (int) f10;
            this.f16395j = i10;
            if (i10 == -1) {
                this.f16397l = -1.0f;
            }
            invalidate();
        }
    }

    public void j(boolean z4) {
        ValueAnimator valueAnimatorOfFloat;
        int i10 = this.f16398m;
        if (i10 == 2) {
            if (i10 == this.f16399n && (this.f16407w == (z4 ? 1.0f : 0.0f) || this.f16400o == z4)) {
                return;
            }
            ValueAnimator valueAnimator = this.f16406u;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f16406u.cancel();
            }
            this.f16399n = i10;
            this.f16400o = z4;
            float[] fArr = {1.0f, 0.0f};
            if (z4) {
                // fill-array-data instruction
                fArr[0] = 0.0f;
                fArr[1] = 1.0f;
                valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            }
            this.f16406u = valueAnimatorOfFloat;
            C0542c0.p(valueAnimatorOfFloat.setDuration(z4 ? 200L : 400L));
            this.f16406u.addUpdateListener(new a(z4));
            this.f16406u.addListener(new b(i10, z4));
            this.f16406u.start();
        }
    }

    public final void k(float f10) {
        if (this.f16397l == -1.0f && this.f16395j == -1) {
            this.f16397l = f10;
            invalidate();
            return;
        }
        ValueAnimator valueAnimator = this.f16406u;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f16406u.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f16397l, f10);
        this.f16406u = valueAnimatorOfFloat;
        C0542c0.p(valueAnimatorOfFloat.setDuration(200));
        this.f16406u.addUpdateListener(new F(this));
        this.f16406u.addListener(new G(this, f10));
        this.f16406u.start();
    }

    public final void l(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        float f10 = x2;
        float f11 = this.f16401p;
        if (f10 >= f11 - 10.0f && f10 <= f11 + 10.0f) {
            float f12 = y10;
            float f13 = this.f16403r;
            if (f12 >= f13 - 10.0f && f12 <= f13 + 10.0f) {
                return;
            }
        }
        this.f16398m = 2;
        j(true);
    }

    public final void m(float f10, boolean z4) {
        float fH = h(f10);
        int iRound = Math.round(e(fH));
        boolean zIsSingleValueLine = this.b.isSingleValueLine(iRound);
        if (z4) {
            if (zIsSingleValueLine) {
                f(iRound, 3);
                this.f16397l = d(iRound);
            } else {
                g(fH);
            }
            j(false);
            return;
        }
        if (zIsSingleValueLine) {
            f(iRound, 3);
        } else {
            g(fH);
        }
        AbstractC1571c.e eVar = this.d;
        if (eVar != null) {
            eVar.onTouchUpState(3);
        }
        k(d(iRound));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f16391f;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        boolean z4;
        int i11 = -1;
        if (this.f16397l != -1.0f && this.f16395j == -1) {
            this.f16395j = -100;
        }
        float height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) / 2.0f;
        if (this.b == null) {
            return;
        }
        if (this.f16392g == 0.0f) {
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            this.f16392g = width;
            this.b.setAvailableWidth(width);
        }
        boolean z7 = this.f16405t;
        int count = z7 ? this.b.getCount() - 1 : 0;
        int count2 = z7 ? 0 : this.b.getCount() - 1;
        int i12 = z7 ? -1 : 1;
        float fC = (c(count) / 2.0f) + this.f16393h;
        if (this.f16395j != -100) {
            int i13 = 0;
            while (i13 < this.b.getCount()) {
                int i14 = (i13 * i12) + count;
                float fB = b(i14) + fC;
                canvas.save();
                canvas.translate(fB, height);
                this.b.draw(i14, canvas, this.f16395j == i14, this.f16399n, this.f16407w);
                canvas.restore();
                i13++;
                fC = fB;
            }
            int i15 = this.f16395j;
            if (i15 != -1) {
                this.f16397l = d(i15);
                this.f16395j = -100;
                return;
            }
            return;
        }
        float f10 = this.f16396k;
        if (f10 != -100.0f) {
            this.f16397l = d(MathUtils.clamp(Math.round(f10), 0, this.b.getCount() - 1));
            this.f16396k = -100.0f;
        }
        this.f16397l = h(this.f16397l);
        boolean z10 = true;
        int i16 = 0;
        while (i16 < this.b.getCount()) {
            int i17 = (i16 * i12) + count;
            int i18 = i16 + 1;
            int i19 = (i18 * i12) + count;
            float fB2 = b(i17) + fC;
            float f11 = this.f16397l;
            float f12 = fB2 - f11;
            if (z10) {
                if (f11 <= (c(count) / 2.0f) + this.f16393h) {
                    i10 = count;
                } else if (this.f16397l >= this.f16394i - (c(count2) / 2.0f)) {
                    i10 = count2;
                } else {
                    if ((f12 <= 0.0f && (-f12) <= b(i19) / 2.0f) || (f12 >= 0.0f && f12 <= b(i17) / 2.0f)) {
                        i10 = i17;
                    }
                    i10 = i11;
                    z4 = z10;
                }
                z4 = false;
            } else {
                i10 = i11;
                z4 = z10;
            }
            canvas.save();
            canvas.translate(fB2, height);
            this.b.draw(i17, canvas, !z4 && i10 == i17, this.f16399n, this.f16407w);
            canvas.restore();
            i16 = i18;
            z10 = z4;
            i11 = i10;
            fC = fB2;
            count2 = count2;
        }
        if (z10) {
            canvas.save();
            canvas.translate(this.f16397l, height);
            this.b.draw(-1, canvas, z10, this.f16399n, this.f16407w);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setScrollable(true);
        int iRound = Math.round(e(this.f16397l));
        if (isEnabled() && iRound > 0) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
        if (isEnabled() && iRound < this.b.getCount() - 1) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, -1.0f, this.b.getCount(), iRound));
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        setMeasuredDimension(size, View.MeasureSpec.getSize(i11));
        this.f16393h = getPaddingLeft();
        this.f16394i = size - getPaddingRight();
        float paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        this.f16392g = paddingLeft;
        AbstractC1571c.a aVar = this.b;
        if (aVar == null || paddingLeft <= 0.0f) {
            return;
        }
        aVar.setAvailableWidth(paddingLeft);
    }

    @Override // com.android.camera.ui.AbstractC1571c, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isShown()) {
            this.f16398m = 0;
            return false;
        }
        if (!isEnabled()) {
            return false;
        }
        if (!super.onTouchEvent(motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            ValueAnimator valueAnimator = this.f16406u;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f16406u.cancel();
            }
            this.f16404s = SystemClock.elapsedRealtime();
            this.f16401p = motionEvent.getX();
            this.f16403r = motionEvent.getY();
            if (this.f16398m == 2) {
                j(true);
            } else {
                this.f16398m = 1;
            }
        } else if (action != 1) {
            if (action == 2) {
                if (this.f16398m == 1) {
                    l(motionEvent);
                }
                if (this.f16398m == 2) {
                    float f10 = this.f16397l;
                    if (f10 == -1.0f && this.f16395j == -1) {
                        this.f16397l = motionEvent.getX();
                    } else {
                        this.f16397l = (motionEvent.getX() - this.f16402q) + f10;
                    }
                    g(this.f16397l);
                    invalidate();
                }
            } else if (action == 3) {
                AbstractC1571c.e eVar = this.d;
                if (eVar != null) {
                    eVar.onTouchUpState(3);
                }
                this.f16398m = 0;
            }
        } else {
            if (SystemClock.elapsedRealtime() - this.f16404s > ViewConfiguration.getLongPressTimeout() && this.f16398m != 2) {
                this.f16398m = 0;
                return true;
            }
            if (this.f16398m == 2) {
                float x2 = (motionEvent.getX() - this.f16402q) + this.f16397l;
                this.f16397l = x2;
                m(x2, true);
            } else {
                m(motionEvent.getX(), false);
            }
            AbstractC1571c.e eVar2 = this.d;
            if (eVar2 != null) {
                eVar2.onTouchUpState(3);
            }
            this.f16398m = 0;
        }
        this.f16402q = motionEvent.getX();
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (!isEnabled()) {
            return false;
        }
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        int iRound = Math.round(e(this.f16397l));
        if (i10 == 8192 && iRound > 0) {
            float f10 = iRound - 1;
            i(f10);
            f(f10, 7);
        } else if (i10 == 4096 && iRound < this.b.getCount() - 1) {
            float f11 = iRound + 1;
            i(f11);
            f(f11, 7);
        }
        return true;
    }

    public void setIndexButtonSelection(float f10) {
        if (this.b != null) {
            if (f10 >= r0.getCount()) {
                f10 = this.b.getCount() - 1;
            }
            this.b.setCurrentValue(null);
            f(f10, 4);
            AbstractC1571c.e eVar = this.d;
            if (eVar != null) {
                eVar.onTouchUpState(4);
            }
            k(d(Math.round(f10)));
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setRotate(int i10) {
        if (this.b != null) {
            invalidate();
        }
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setSelection(float f10) {
        this.b.setCurrentValue(null);
        if (this.f16392g == 0.0f) {
            this.f16396k = f10;
        } else {
            this.f16397l = d(MathUtils.clamp(Math.round(f10), 0, this.b.getCount() - 1));
        }
        this.f16395j = -100;
        Log.d("HorizontalZoomView", "setSelection   " + this.f16397l, new Object[0]);
        invalidate();
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setTipsStatesChangesListener(AbstractC1571c.d dVar) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public HorizontalZoomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
