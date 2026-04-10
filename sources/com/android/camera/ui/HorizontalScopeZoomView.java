package com.android.camera.ui;

import A.C0542c0;
import A.C0589l2;
import A.E3;
import A.RunnableC0650y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.math.MathUtils;
import c3.C1418b;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import g6.C2634a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalScopeZoomView extends HorizontalZoomView {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ int f16366r0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f16367V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f16368W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f16369a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ValueAnimator f16370b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Paint f16371c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f16372d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f16373e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f16374f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f16375g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f16376h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f16377i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f16378j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f16379k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public String f16380l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f16381m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public ValueAnimator f16382n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ValueAnimator f16383o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f16384p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int f16385q0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f16386x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Paint f16387y;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16388a;
        public final /* synthetic */ boolean b;

        public a(int i10, boolean z4) {
            this.f16388a = i10;
            this.b = z4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            HorizontalScopeZoomView horizontalScopeZoomView = HorizontalScopeZoomView.this;
            horizontalScopeZoomView.f16399n = this.f16388a;
            horizontalScopeZoomView.f16407w = this.b ? 1.0f : 0.0f;
            horizontalScopeZoomView.invalidate();
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f16390a;

        public b(boolean z4) {
            this.f16390a = z4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            HorizontalScopeZoomView horizontalScopeZoomView = HorizontalScopeZoomView.this;
            horizontalScopeZoomView.f16386x.setTextSize(horizontalScopeZoomView.f16367V);
            horizontalScopeZoomView.f16387y.setTextSize(horizontalScopeZoomView.f16367V);
            horizontalScopeZoomView.f16377i0 = false;
            horizontalScopeZoomView.f16378j0 = false;
            horizontalScopeZoomView.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f16390a) {
                return;
            }
            HorizontalScopeZoomView horizontalScopeZoomView = HorizontalScopeZoomView.this;
            horizontalScopeZoomView.f16377i0 = false;
            horizontalScopeZoomView.f16378j0 = false;
        }
    }

    public HorizontalScopeZoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16373e0 = 0;
        this.f16374f0 = 20;
        this.f16379k0 = "1.0";
        this.f16380l0 = "3.0";
        this.f16381m0 = true;
        boolean zU = C3290b.U();
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        this.f16834c = zU ? AbstractC1571c.b.b : bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.BaseHorizontalZoomView);
        this.f16384p0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelSize(R.dimen.dhv));
        typedArrayObtainStyledAttributes.recycle();
        this.f16386x = new Paint(1);
        this.f16385q0 = getResources().getDimensionPixelSize(R.dimen.d6a);
        this.f16367V = getContext().getResources().getDimensionPixelSize(R.dimen.bhu);
        this.f16368W = getContext().getResources().getDimensionPixelSize(R.dimen.bht);
        this.f16369a0 = this.f16834c != bVar ? getContext().getResources().getDimensionPixelSize(R.dimen.e21) : getContext().getResources().getDimensionPixelSize(R.dimen.e20);
        this.f16386x.setTextSize(this.f16367V);
        this.f16386x.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        this.f16386x.setColor(-1);
        Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
        C2634a.h(this.f16386x, typefaceCreate);
        Paint paint = new Paint(1);
        this.f16387y = paint;
        paint.setTextSize(this.f16367V);
        this.f16387y.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        this.f16387y.setColor(-1);
        C2634a.h(this.f16387y, typefaceCreate);
        Paint paint2 = new Paint(1);
        this.f16371c0 = paint2;
        paint2.setColor(-1);
        this.f16371c0.setAlpha(77);
        this.f16371c0.setStyle(Paint.Style.FILL);
    }

    public String getLeftZoomRatio() {
        return this.f16372d0 ? this.f16380l0 : this.f16379k0;
    }

    public String getRightZoomRatio() {
        return this.f16372d0 ? this.f16379k0 : this.f16380l0;
    }

    @Override // com.android.camera.ui.HorizontalZoomView
    public final void j(boolean z4) {
        ValueAnimator valueAnimatorOfFloat;
        int i10 = this.f16368W;
        int i11 = this.f16367V;
        int i12 = 0;
        int i13 = this.f16398m;
        if (i13 == 2) {
            if (i13 == this.f16399n && (this.f16407w == (z4 ? 1.0f : 0.0f) || this.f16400o == z4)) {
                return;
            }
            ValueAnimator valueAnimator = this.f16406u;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f16406u.cancel();
            }
            ValueAnimator valueAnimator2 = this.f16370b0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f16370b0.cancel();
            }
            this.f16399n = i13;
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
            C0542c0.p(valueAnimatorOfFloat.setDuration(200L));
            this.f16406u.addUpdateListener(new A(this, i12));
            this.f16406u.addListener(new a(i13, z4));
            this.f16406u.start();
            ValueAnimator valueAnimatorOfFloat2 = z4 ? ValueAnimator.ofFloat(i11, i10) : ValueAnimator.ofFloat(i10, i11);
            this.f16370b0 = valueAnimatorOfFloat2;
            C0542c0.p(valueAnimatorOfFloat2.setDuration(200L));
            this.f16370b0.addUpdateListener(new B(this, 0));
            this.f16370b0.addListener(new b(z4));
            this.f16370b0.start();
        }
    }

    public final float n(int i10) {
        int i11;
        float fB;
        float fB2;
        boolean z4 = this.f16372d0;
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

    public final float o(float f10) {
        boolean z4 = this.f16372d0;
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

    /* JADX WARN: Removed duplicated region for block: B:111:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0244  */
    @Override // com.android.camera.ui.HorizontalZoomView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int height;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z4;
        int width;
        int paddingRight;
        AbstractC1571c.b bVar = this.f16834c;
        AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
        if (bVar != bVar2) {
            height = (getWidth() - getPaddingLeft()) - getPaddingRight();
            i10 = this.f16385q0;
        } else {
            height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            i10 = this.f16384p0;
        }
        float f10 = height - i10;
        if (this.b == null) {
            return;
        }
        if (this.f16392g == 0.0f) {
            if (this.f16834c != bVar2) {
                width = getHeight() - getPaddingTop();
                paddingRight = getPaddingBottom();
            } else {
                width = getWidth() - getPaddingLeft();
                paddingRight = getPaddingRight();
            }
            float f11 = width - paddingRight;
            this.f16392g = f11;
            this.b.setAvailableWidth(f11);
        }
        boolean z7 = this.f16372d0;
        int count = z7 ? this.b.getCount() - 1 : 0;
        int count2 = z7 ? 0 : this.b.getCount() - 1;
        int i15 = -1;
        int i16 = z7 ? -1 : 1;
        float fC = (c(count) / 2.0f) + this.f16393h;
        int i17 = this.f16373e0;
        if (i17 != -100 && this.f16374f0 != -100) {
            this.f16375g0 = n(i17);
            this.f16376h0 = n(this.f16374f0);
            this.f16373e0 = -100;
            this.f16374f0 = -100;
        }
        this.f16375g0 = h(this.f16375g0);
        this.f16376h0 = h(this.f16376h0);
        int iRound = Math.round(o(this.f16375g0));
        int iRound2 = Math.round(o(this.f16376h0));
        boolean z10 = Math.abs(iRound2 - iRound) == 10;
        String strH = A.W.h(new StringBuilder(), this.f16379k0, "X");
        String strH2 = A.W.h(new StringBuilder(), this.f16380l0, "X");
        float fMeasureText = this.f16386x.measureText(strH);
        float fMeasureText2 = this.f16387y.measureText(strH2);
        if (this.f16834c != bVar2) {
            float f12 = this.f16386x.getFontMetrics().top - this.f16386x.getFontMetrics().bottom;
            float f13 = this.f16387y.getFontMetrics().top - this.f16387y.getFontMetrics().bottom;
            canvas.drawText(strH, this.f16369a0 + f10, this.f16375g0 - (f12 / 2.0f), this.f16386x);
            canvas.drawText(strH2, this.f16369a0 + f10, this.f16376h0 - (f13 / 2.0f), this.f16387y);
        } else {
            canvas.drawText(strH, this.f16375g0 - (fMeasureText / 2.0f), f10 - this.f16369a0, this.f16386x);
            canvas.drawText(strH2, this.f16376h0 - (fMeasureText2 / 2.0f), f10 - this.f16369a0, this.f16387y);
        }
        if ((this.f16377i0 || this.f16378j0) && z10) {
            i11 = iRound2;
            i12 = iRound;
            i13 = count2;
        } else {
            float fN = n(iRound);
            float fN2 = n(iRound2);
            boolean z11 = this.f16375g0 < this.f16376h0;
            i11 = iRound2;
            i12 = iRound;
            i13 = count2;
            ((com.android.camera.fragment.manually.adapter.n) this.b).e(z11 ? fN : fN2, z11 ? fN2 : fN, f10, canvas, this.f16399n, this.f16371c0, this.f16834c != bVar2);
        }
        int i18 = 0;
        while (i18 < this.b.getCount()) {
            int i19 = (i18 * i16) + count;
            int i20 = i18 + 1;
            int i21 = (i20 * i16) + count;
            float fB = b(i19) + fC;
            float f14 = this.f16375g0;
            float f15 = fB - f14;
            float f16 = fB - this.f16376h0;
            if (f14 <= (c(count) / 2.0f) + this.f16393h) {
                i14 = count;
            } else if (this.f16376h0 >= this.f16394i - (c(i13) / 2.0f)) {
                i14 = i13;
            } else {
                if ((f15 <= 0.0f && (-f15) <= b(i21) / 2.0f) || (f15 >= 0.0f && f15 <= b(i19) / 2.0f)) {
                    i15 = i19;
                }
                i14 = ((f16 > 0.0f || (-f16) > b(i21) / 2.0f) && (f16 < 0.0f || f16 > b(i19) / 2.0f)) ? i15 : i19;
                canvas.save();
                if (this.f16834c == bVar2) {
                    canvas.translate(f10, fB);
                } else {
                    canvas.translate(fB, f10);
                }
                if (i19 >= i12 || i19 >= i11) {
                    z4 = false;
                    ((com.android.camera.fragment.manually.adapter.n) this.b).f(i19, i14 != i19, false);
                } else {
                    ((com.android.camera.fragment.manually.adapter.n) this.b).f(i19, i14 == i19, z10 && (this.f16378j0 || this.f16377i0));
                    z4 = false;
                }
                ((com.android.camera.fragment.manually.adapter.n) this.b).d(i19, canvas, (i12 != i19 || i11 == i19) ? true : z4, this.f16399n, this.f16407w, (i12 != i19 && this.f16377i0) || (i11 == i19 && this.f16378j0), this.f16834c == bVar2);
                canvas.restore();
                fC = fB;
                i18 = i20;
                i15 = i14;
            }
            canvas.save();
            if (this.f16834c == bVar2) {
            }
            if (i19 >= i12) {
                z4 = false;
                ((com.android.camera.fragment.manually.adapter.n) this.b).f(i19, i14 != i19, false);
            }
            ((com.android.camera.fragment.manually.adapter.n) this.b).d(i19, canvas, (i12 != i19 || i11 == i19) ? true : z4, this.f16399n, this.f16407w, (i12 != i19 && this.f16377i0) || (i11 == i19 && this.f16378j0), this.f16834c == bVar2);
            canvas.restore();
            fC = fB;
            i18 = i20;
            i15 = i14;
        }
    }

    @Override // com.android.camera.ui.HorizontalZoomView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if ((!C3290b.S() ? View.MeasureSpec.getMode(i11) : View.MeasureSpec.getMode(i10)) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        AbstractC1571c.b bVar = this.f16834c;
        AbstractC1571c.b bVar2 = AbstractC1571c.b.f16843a;
        this.f16393h = bVar != bVar2 ? getPaddingTop() : getPaddingLeft();
        this.f16394i = this.f16834c != bVar2 ? r4 - getPaddingTop() : r3 - getPaddingRight();
        float paddingTop = this.f16834c != bVar2 ? (r4 - getPaddingTop()) - getPaddingBottom() : (r3 - getPaddingLeft()) - getPaddingRight();
        this.f16392g = paddingTop;
        AbstractC1571c.a aVar = this.b;
        if (aVar == null || paddingTop <= 0.0f) {
            return;
        }
        aVar.setAvailableWidth(paddingTop);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0086, code lost:
    
        if (((r8.f16834c != r2 ? r9.getY() : r9.getX()) - r8.f16402q) < 0.0f) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009f, code lost:
    
        if (((r8.f16834c != r2 ? r9.getY() : r9.getX()) - r8.f16402q) > 0.0f) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0104, code lost:
    
        if (((r8.f16834c != r2 ? r9.getY() : r9.getX()) - r8.f16402q) > 0.0f) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x011d, code lost:
    
        if (((r8.f16834c != r2 ? r9.getY() : r9.getX()) - r8.f16402q) < 0.0f) goto L155;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a6  */
    @Override // com.android.camera.ui.HorizontalZoomView, com.android.camera.ui.AbstractC1571c, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float y10;
        if (!isShown()) {
            this.f16398m = 0;
            return false;
        }
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        if (action == 0) {
            ValueAnimator valueAnimator = this.f16406u;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f16406u.cancel();
            }
            this.f16404s = SystemClock.elapsedRealtime();
            float y11 = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
            this.f16401p = y11;
            if (Math.abs(y11 - this.f16375g0) < 60.0f) {
                this.f16377i0 = true;
            } else if (Math.abs(this.f16401p - this.f16376h0) < 60.0f) {
                this.f16378j0 = true;
            }
            if (this.f16398m == 2) {
                j(true);
            } else {
                this.f16398m = 1;
            }
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    AbstractC1571c.e eVar = this.d;
                    if (eVar != null) {
                        eVar.onTouchUpState(3);
                    }
                    this.f16398m = 0;
                    this.f16378j0 = false;
                    this.f16377i0 = false;
                }
            } else if (this.f16378j0 || this.f16377i0) {
                if (this.f16398m == 1) {
                    l(motionEvent);
                }
                if (this.f16398m == 2) {
                    boolean z4 = Math.abs(Math.round(o(this.f16376h0)) - Math.round(o(this.f16375g0))) <= 10;
                    if (this.f16377i0) {
                        if (this.f16372d0) {
                            if (z4) {
                            }
                            this.f16375g0 += (this.f16834c == bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q;
                            if (Math.abs(Math.round(o(this.f16376h0)) - Math.round(o(this.f16375g0))) <= 10) {
                                this.f16375g0 = n(Math.round(o(this.f16376h0)) - 10);
                            }
                        } else {
                            if (z4) {
                            }
                            this.f16375g0 += (this.f16834c == bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q;
                            if (Math.abs(Math.round(o(this.f16376h0)) - Math.round(o(this.f16375g0))) <= 10) {
                            }
                        }
                        Log.d("HorizontalScopeZoomView", " mSelectPointXLeft = " + this.f16375g0 + " mSelectPointXRight = " + this.f16376h0 + " mTouchX = " + this.f16402q + " event.getX() " + motionEvent.getX(), new Object[0]);
                        if (this.f16377i0) {
                            q(this.f16375g0, motionEvent.getAction());
                        } else if (this.f16378j0) {
                            q(this.f16376h0, motionEvent.getAction());
                        }
                        invalidate();
                    } else if (this.f16378j0) {
                        if (this.f16372d0) {
                            if (z4) {
                            }
                            y10 = this.f16376h0 + ((this.f16834c == bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q);
                            this.f16376h0 = y10;
                            if (Math.abs(Math.round(o(y10)) - Math.round(o(this.f16375g0))) <= 10) {
                                this.f16376h0 = n(Math.round(o(this.f16375g0)) + 10);
                            }
                        } else {
                            if (z4) {
                            }
                            y10 = this.f16376h0 + ((this.f16834c == bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q);
                            this.f16376h0 = y10;
                            if (Math.abs(Math.round(o(y10)) - Math.round(o(this.f16375g0))) <= 10) {
                            }
                        }
                        Log.d("HorizontalScopeZoomView", " mSelectPointXLeft = " + this.f16375g0 + " mSelectPointXRight = " + this.f16376h0 + " mTouchX = " + this.f16402q + " event.getX() " + motionEvent.getX(), new Object[0]);
                        if (this.f16377i0) {
                        }
                        invalidate();
                    } else {
                        Log.d("HorizontalScopeZoomView", " mSelectPointXLeft = " + this.f16375g0 + " mSelectPointXRight = " + this.f16376h0 + " mTouchX = " + this.f16402q + " event.getX() " + motionEvent.getX(), new Object[0]);
                        if (this.f16377i0) {
                        }
                        invalidate();
                    }
                }
            }
        } else {
            if (SystemClock.elapsedRealtime() - this.f16404s > ViewConfiguration.getLongPressTimeout() && this.f16398m != 2) {
                this.f16398m = 0;
                return true;
            }
            if (this.f16398m == 2) {
                if (this.f16377i0) {
                    this.f16375g0 += (this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q;
                } else if (this.f16378j0) {
                    this.f16376h0 += (this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX()) - this.f16402q;
                }
                if (this.f16377i0) {
                    q(this.f16375g0, motionEvent.getAction());
                } else if (this.f16378j0) {
                    q(this.f16376h0, motionEvent.getAction());
                }
                j(false);
            }
            AbstractC1571c.e eVar2 = this.d;
            if (eVar2 != null) {
                eVar2.onTouchUpState(3);
            }
            this.f16398m = 0;
        }
        this.f16402q = this.f16834c != bVar ? motionEvent.getY() : motionEvent.getX();
        return true;
    }

    public final void p() {
        this.f16402q = 0.0f;
        this.f16400o = false;
        this.f16399n = 0;
        this.f16407w = 1.0f;
        this.f16377i0 = false;
        this.f16378j0 = false;
        this.f16386x.setTextSize(this.f16367V);
        this.f16387y.setTextSize(this.f16367V);
    }

    public final void q(float f10, int i10) {
        float fClamp = MathUtils.clamp(o(h(f10)), 0.0f, this.b.getCount() - 1);
        if (i10 == 1) {
            fClamp = Math.round(fClamp);
        }
        int iRound = Math.round(o(h(this.f16375g0)));
        int iRound2 = Math.round(o(h(this.f16376h0)));
        this.f16379k0 = String.valueOf(Math.round(Float.parseFloat((String) this.b.mapPositionToValue(iRound)) * 10.0f) / 10.0f);
        this.f16380l0 = String.valueOf(Math.round(Float.parseFloat((String) this.b.mapPositionToValue(iRound2)) * 10.0f) / 10.0f);
        Log.d("HorizontalScopeZoomView", "selectByPointX(): index = " + fClamp + " leftIndex = " + iRound + " rightIndex = " + iRound2 + " leftZoomRatio = " + this.f16379k0 + " rightZoomRatio = " + this.f16380l0, new Object[0]);
        int i11 = iRound2 - iRound;
        if (Math.abs(i11) == 10 && i10 == 2 && this.f16381m0) {
            this.f16381m0 = false;
            if (!Z3.a.h()) {
                C1439d.f().k();
            }
        } else if (Math.abs(i11) > 10) {
            this.f16381m0 = true;
        }
        J j10 = this.b;
        if (j10 == null || !(j10 instanceof AbstractC1571c.InterfaceC0218c)) {
            return;
        }
        ((AbstractC1571c.InterfaceC0218c) j10).onPositionSelect(this, fClamp, 3, 0);
    }

    public final boolean r(String str, String str2, boolean z4, boolean z7) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.f16382n0;
        int i10 = 0;
        if ((valueAnimator2 != null && valueAnimator2.isRunning()) || ((valueAnimator = this.f16383o0) != null && valueAnimator.isRunning())) {
            return false;
        }
        this.f16372d0 = z4;
        this.b.mIsRSL = z4;
        Log.d("HorizontalScopeZoomView", "setIsAdverse(): isAdverse = " + z4 + " leftRatio = " + str + " rightRatio = " + str2 + " isByClick = " + z7 + " isFinalRTL = " + this.f16372d0, new Object[0]);
        int iMapValueToPosition = (int) ((com.android.camera.fragment.manually.adapter.n) this.b).mapValueToPosition(str);
        int iMapValueToPosition2 = (int) ((com.android.camera.fragment.manually.adapter.n) this.b).mapValueToPosition(str2);
        if (z7) {
            float fN = n(z4 ? iMapValueToPosition2 : iMapValueToPosition);
            float fN2 = n(z4 ? iMapValueToPosition : iMapValueToPosition2);
            StringBuilder sbB = C0589l2.b(iMapValueToPosition, iMapValueToPosition2, "setIsAdverse(): leftIndex = ", " rightIndex = ", " leftTargetX = ");
            sbB.append(fN);
            sbB.append(" rightTargetX = ");
            sbB.append(fN2);
            Log.d("HorizontalScopeZoomView", sbB.toString(), new Object[0]);
            float f10 = this.f16375g0;
            float f11 = this.f16376h0;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, fN);
            this.f16382n0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L).setInterpolator(new Ui.f());
            this.f16382n0.addUpdateListener(new C1418b(this, 1));
            this.f16382n0.addListener(new D(this));
            this.f16382n0.start();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f11, fN2);
            this.f16383o0 = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(300L).setInterpolator(new Ui.f());
            this.f16383o0.addUpdateListener(new C(this, i10));
            this.f16383o0.addListener(new E(this));
            this.f16383o0.start();
        } else if (this.f16372d0) {
            this.f16373e0 = iMapValueToPosition2;
            this.f16374f0 = iMapValueToPosition;
            this.f16379k0 = str2;
            this.f16380l0 = str;
        } else {
            this.f16373e0 = iMapValueToPosition;
            this.f16374f0 = iMapValueToPosition2;
            this.f16379k0 = str;
            this.f16380l0 = str2;
        }
        invalidate();
        return true;
    }

    @Override // com.android.camera.ui.AbstractC1571c
    public void setLayoutType(AbstractC1571c.b bVar) {
        super.setLayoutType(bVar);
        post(new RunnableC0650y(this, 24));
    }

    public void setLeftZoomRatio(String str) {
        this.f16379k0 = str;
        int iMapValueToPosition = (int) ((com.android.camera.fragment.manually.adapter.n) this.b).mapValueToPosition(str);
        this.f16373e0 = iMapValueToPosition;
        this.f16375g0 = n(iMapValueToPosition);
    }

    public void setRightZoomRatio(String str) {
        this.f16380l0 = str;
        int iMapValueToPosition = (int) ((com.android.camera.fragment.manually.adapter.n) this.b).mapValueToPosition(str);
        this.f16374f0 = iMapValueToPosition;
        this.f16376h0 = n(iMapValueToPosition);
    }
}
