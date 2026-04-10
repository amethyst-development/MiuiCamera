package com.android.camera.ui.zoom;

import A.C0581k;
import A.C0628t2;
import A.C0644w3;
import A.M2;
import A.N;
import A.X;
import A3.H2;
import A3.s2;
import L3.l;
import P5.C0998h;
import P5.O;
import Ui.f;
import Ui.g;
import V1.A;
import V3.R0;
import Xb.I;
import a2.o;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.W0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.common.primitives.Floats;
import f0.k0;
import f0.u0;
import gd.i;
import h2.C2675b;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import l2.C2863a;
import miuix.animation.utils.EaseManager;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomRatioToggleView extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f17109v0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f17110V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f17111W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17112a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Paint f17113a0;
    public boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Paint f17114b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17115c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Paint f17116c0;
    public CharSequence d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f17117d0;
    public int e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f17118e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17119f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f17120f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17121g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public List<Integer> f17122g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f17123h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public List<Float> f17124h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17125i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f17126i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17127j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final ValueAnimator[] f17128j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17129k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f17130k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f17131l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f17132l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17133m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f17134m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17135n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f17136n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AnimatorSet f17137o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f17138o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f17139p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f17140p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f17141q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f17142q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f17143r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f17144r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f17145s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f17146s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Handler f17147t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f17148t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float[] f17149u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final a f17150u0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17151w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17152x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f17153y;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z4 = C0628t2.f402f.d;
            ZoomRatioToggleView zoomRatioToggleView = ZoomRatioToggleView.this;
            if (!z4) {
                zoomRatioToggleView.setContentDescription(zoomRatioToggleView.d);
            } else if (zoomRatioToggleView.isShown()) {
                zoomRatioToggleView.announceForAccessibility(zoomRatioToggleView.d);
            }
        }
    }

    public interface b {
    }

    public interface c {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17155a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17156c;

        public d(int i10, int i11, boolean z4, boolean z7) {
            this.f17155a = i10;
            this.b = z4;
            this.f17156c = i11;
        }
    }

    public ZoomRatioToggleView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.f17115c = 1;
        this.e = 0;
        this.f17121g = false;
        this.f17129k = 163;
        this.f17143r = 0;
        this.f17145s = false;
        this.f17147t = new Handler(Looper.getMainLooper());
        this.f17111W = -1.0f;
        this.f17126i0 = -1;
        this.f17128j0 = new ValueAnimator[1];
        this.f17132l0 = false;
        this.f17134m0 = false;
        this.f17136n0 = true;
        this.f17138o0 = true;
        this.f17140p0 = false;
        this.f17142q0 = 23.0f;
        this.f17148t0 = false;
        this.f17150u0 = new a();
        c(context);
    }

    private int getEdge() {
        int childCount = getChildCount();
        int oneZoomRatioEdge = childCount == 5 ? this.f17133m / 4 : this.f17133m / 2;
        if (childCount == 1) {
            oneZoomRatioEdge = getOneZoomRatioEdge();
        }
        return getPaddingRight() + getPaddingLeft() + oneZoomRatioEdge;
    }

    private int getOneZoomRatioEdge() {
        return getContext().getResources().getDimensionPixelSize(C3290b.Y() ? R.dimen.df7 : R.dimen.ccx) - this.f17151w;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(int i10) {
        float f10;
        float f11;
        float f12;
        int viewWidth = getViewWidth();
        int viewHeight = getViewHeight();
        int itemWidth = getItemWidth();
        boolean z4 = this.f17112a;
        int childCount = getChildCount();
        float f13 = childCount / 2.0f;
        boolean z7 = this.b;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                f10 = viewHeight;
            } else if (z7) {
                f11 = (viewWidth / 2.0f) - (f13 * itemWidth);
                f12 = ((childCount - 1) - i10) * itemWidth;
            } else {
                f10 = viewWidth;
            }
            f11 = (f10 / 2.0f) - (f13 * itemWidth);
            f12 = i10 * itemWidth;
        }
        return f11 + f12;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float b(int i10) {
        float f10;
        float f11;
        float f12;
        int viewWidth = getViewWidth();
        int viewHeight = getViewHeight();
        int itemWidth = getItemWidth();
        boolean z4 = this.f17112a;
        int childCount = getChildCount();
        float f13 = childCount / 2.0f;
        boolean z7 = this.b;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                f10 = viewHeight;
            } else if (z7) {
                f11 = (viewWidth / 2.0f) - (f13 * itemWidth);
                f12 = ((childCount - 1) - i10) * itemWidth;
            } else {
                f10 = viewWidth;
            }
            f11 = (f10 / 2.0f) - (f13 * itemWidth);
            f12 = i10 * itemWidth;
        }
        return f11 + f12;
    }

    public final void c(Context context) {
        setImportantForAccessibility(2);
        setWillNotDraw(false);
        this.b = I.b(context) && !this.f17112a;
        this.f17152x = getResources().getDimensionPixelSize(C3290b.Y() ? R.dimen.dg9 : R.dimen.e1h);
        this.f17153y = getResources().getDimensionPixelSize(MiThemeCompat.getImpl().getOperationZoom().getZoomToggleBackgroundPaddingRes());
        if (C3290b.c()) {
            this.f17151w = getResources().getDimensionPixelSize(R.dimen.bwl);
        } else {
            this.f17151w = getResources().getDimensionPixelSize(R.dimen.e1g);
        }
        this.f17133m = this.f17152x + this.f17151w;
        Paint paint = new Paint();
        this.f17131l = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f17113a0 = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        boolean zI = Y.a.f10219f.i();
        this.f17113a0.setColor(Y.d.f10231c.a(R.color.zoom_button_background_select_color, zI));
        Paint paint3 = new Paint(1);
        this.f17114b0 = paint3;
        paint3.setStyle(style);
        this.f17114b0.setColor(Y.d.f10231c.a(R.color.zoom_button_digits_text_color_cv, zI));
        this.f17144r0 = this.f17114b0.getAlpha();
        Paint paint4 = new Paint(1);
        this.f17116c0 = paint4;
        paint4.setStyle(Paint.Style.STROKE);
        this.f17116c0.setColor(context.getColor(R.color.alpha24_black));
        this.f17146s0 = this.f17116c0.getAlpha();
        this.f17116c0.setStrokeWidth(context.getResources().getDimensionPixelSize(R.dimen.bf7));
        this.f17117d0 = context.getResources().getDimensionPixelSize(R.dimen.e25);
        this.f17118e0 = context.getResources().getDimensionPixelSize(R.dimen.e24);
        int i10 = this.f17125i;
        List<Integer> list = this.f17122g0;
        this.f17120f0 = list == null ? false : list.contains(Integer.valueOf(i10)) ? 0 : this.f17117d0;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f17137o = animatorSet;
        animatorSet.setInterpolator(new g());
        this.f17137o.setDuration(400L);
    }

    public final void d(boolean z4) {
        this.f17132l0 = z4;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            zoomTextImageView.getClass();
            zoomTextImageView.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public final boolean e() {
        List<Integer> list = this.f17122g0;
        if (list == null || list.isEmpty()) {
            return false;
        }
        final List<Float> listAsList = Floats.asList(h.P(this.f17129k, false));
        return listAsList.stream().filter(new Predicate() { // from class: s5.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.f28270a.f17122g0.contains(Integer.valueOf(listAsList.indexOf((Float) obj)));
            }
        }).toArray().length == this.f17122g0.size();
    }

    public final boolean f(int i10) {
        return ((List) IntStream.range(0, h.P(this.f17129k, false).length).filter(new IntPredicate() { // from class: s5.f
            @Override // java.util.function.IntPredicate
            public final boolean test(int i11) {
                return !this.f28271a.f17122g0.contains(Integer.valueOf(i11));
            }
        }).boxed().collect(Collectors.toList())).contains(Integer.valueOf(i10));
    }

    public final boolean g(int i10) {
        int i11 = this.f17143r;
        return (i11 == 1) || (i11 == 2 && i10 != -1);
    }

    public int getItemSize() {
        return this.f17152x;
    }

    public int getItemWidth() {
        return this.f17133m;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getLensZoomIndex() {
        float fFloatValue;
        String strF = j.f(this.f17129k);
        if ("ultra".equals(strF)) {
            fFloatValue = Wb.g.f9889a;
        } else if (!"wide".equals(strF)) {
            if ("tele".equals(strF)) {
                fFloatValue = Wb.g.d();
                if (e()) {
                    float fFloatValue2 = ((Float) H2.g(1, this.f17124h0)).floatValue();
                    if (this.f17127j >= fFloatValue2) {
                        fFloatValue = fFloatValue2;
                    }
                }
            } else {
                fFloatValue = "macro".equals(strF) ? ((Float) Wb.g.f9890c.getLower()).floatValue() : "Standalone".equals(strF) ? Wb.g.e() : 1.0f;
            }
        }
        int iF = h.F(this.f17129k, fFloatValue, this.f17112a, false);
        Log.d("ZoomRatioToggleView", C0644w3.i("getLensZoomIndex() index = ", iF), new Object[0]);
        return iF;
    }

    public int getPadZoomViewRightToScreenLeft() {
        int dimensionPixelSize;
        int width;
        Rect rectP = C3290b.p(C3294f.f28108n ? 4 : 0);
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                return getWidth() / 2;
            }
        }
        if (C3290b.d()) {
            dimensionPixelSize = C3290b.p(0).left;
            width = getWidth() / 2;
        } else {
            int i10 = this.f17129k;
            if (i10 != 167 && i10 != 180) {
                return (getWidth() / 2) + getResources().getDimensionPixelSize(R.dimen.bp6) + rectP.left;
            }
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d5a) + getResources().getDimensionPixelSize(R.dimen.bp6) + rectP.left;
            width = getWidth() / 2;
        }
        return width + dimensionPixelSize;
    }

    public int getPreVisibility() {
        return this.e;
    }

    public int getViewHeight() {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C3290b.Y() ? R.dimen.dg8 : R.dimen.e16);
        if (!this.f17112a) {
            return dimensionPixelSize;
        }
        return (getEdge() * 2) + (getChildCount() * this.f17133m);
    }

    public int getViewWidth() {
        return this.f17112a ? getContext().getResources().getDimensionPixelSize(R.dimen.e16) : (getEdge() * 2) + (getChildCount() * this.f17133m);
    }

    public float getZoomSelectedViewPosition() {
        return this.f17111W;
    }

    public float getZoomViewBgDelta() {
        return this.f17110V;
    }

    public final void h() {
        Log.d("ZoomRatioToggleView", "resetAnimators", new Object[0]);
        Arrays.asList(this.f17137o, this.f17128j0[0]).forEach(new C2863a(1));
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSwitchZoomButton", type = 0)
    public final void i() {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.d1(this.f17129k) || v.Z()) {
            return;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            if (this.f17145s) {
                setIgnoreFreshSuppress(false);
                o(zoomTextImageView);
            } else {
                zoomTextImageView.c(3, this.f17129k);
            }
            zoomTextImageView.setIsShowRatioAsFocalLens(false);
            zoomTextImageView.setZoomRatioFocal("");
        }
    }

    public final void j(int i10, boolean z4, boolean z7) {
        setCurrentMode(i10);
        float[] fArrP = h.P(this.f17129k, z7);
        int i11 = this.f17129k;
        int i12 = 0;
        this.f17130k0 = i11 == 180 || (i11 == 167 && !j.X()) || this.f17129k == 164;
        boolean zK = Z.a.f().K();
        boolean z10 = zK && !v.V();
        boolean z11 = (this.f17129k == 171 && (O.d(zK, h.o0()) || h.Q0(this.f17129k) || C0998h.z1())) || this.f17129k == 188;
        if (!z11 && (z4 || z10)) {
            fArrP = new float[]{1.0f};
        }
        int length = fArrP.length;
        Log.d("ZoomRatioToggleView", C0644w3.i("count = ", length), new Object[0]);
        if (length <= 0) {
            return;
        }
        if (this.f17112a) {
            for (int i13 = 0; i13 < fArrP.length / 2; i13++) {
                float f10 = fArrP[i13];
                fArrP[i13] = fArrP[(fArrP.length - 1) - i13];
                fArrP[(fArrP.length - 1) - i13] = f10;
            }
        }
        boolean zEquals = Arrays.equals(this.f17149u, fArrP);
        this.f17140p0 = !zEquals;
        if (this.f17149u != null && zEquals) {
            if (z4) {
                ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(0);
                if (zoomTextImageView != null && zoomTextImageView.getVisibility() != 8) {
                    o(zoomTextImageView);
                }
                this.f17125i = 0;
            }
            l(z4, false, z7);
            return;
        }
        StringBuilder sb2 = new StringBuilder("old supportedZoomRatios is ");
        sb2.append(Arrays.toString(this.f17149u));
        sb2.append(",new supportedZoomRatios is ");
        sb2.append(Arrays.toString(fArrP));
        sb2.append(",mIsZoomSliderUpdate is false,mCurrentModule is ");
        Log.d("ZoomRatioToggleView", A.b(this.f17129k, sb2), new Object[0]);
        this.f17149u = fArrP;
        ValueAnimator[] valueAnimatorArr = this.f17128j0;
        ValueAnimator valueAnimator = valueAnimatorArr[0];
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimatorArr[0].removeAllUpdateListeners();
            valueAnimatorArr[0].cancel();
            valueAnimatorArr[0] = null;
        }
        h();
        removeAllViews();
        this.f17111W = this.f17126i0;
        if (z4) {
            ZoomTextImageView zoomTextImageView2 = new ZoomTextImageView(getContext(), this.f17132l0, this.f17129k == 164);
            zoomTextImageView2.f17175j0 = true;
            o(zoomTextImageView2);
            zoomTextImageView2.setIsVerType(this.f17112a);
            zoomTextImageView2.setFocusable(false);
            if (z11 || this.f17130k0) {
                zoomTextImageView2.d(h.J(this.f17129k), false);
            } else {
                float f11 = this.f17127j;
                if (f11 == 0.0f) {
                    f11 = fArrP[0];
                }
                zoomTextImageView2.d(f11, false);
            }
            zoomTextImageView2.setTag(0);
            addView(zoomTextImageView2, new ViewGroup.LayoutParams(Math.round(this.f17152x + this.f17151w), -2));
            zoomTextImageView2.setOnClickListener(this);
        } else {
            int lensZoomIndex = this.f17130k0 ? getLensZoomIndex() : h.F(this.f17129k, this.f17127j, this.f17112a, z7);
            int i14 = 0;
            while (i14 < length) {
                ZoomTextImageView zoomTextImageView3 = new ZoomTextImageView(getContext(), this.f17132l0, this.f17129k == 164);
                zoomTextImageView3.invalidate();
                zoomTextImageView3.c(3, this.f17129k);
                zoomTextImageView3.d(fArrP[i14], false);
                zoomTextImageView3.e(i14 == lensZoomIndex, false);
                zoomTextImageView3.setTag(Integer.valueOf(i14));
                zoomTextImageView3.setFocusable(false);
                addView(zoomTextImageView3, new ViewGroup.LayoutParams(Math.round(this.f17152x + this.f17151w), -2));
                zoomTextImageView3.setOnClickListener(this);
                i14++;
            }
            i12 = lensZoomIndex;
        }
        this.f17125i = i12;
        if (z11 || this.f17130k0) {
            this.f17127j = h.J(this.f17129k);
        }
        float f12 = this.f17127j;
        float f13 = f12 == 0.0f ? 1.0f : f12;
        this.f17127j = f13;
        if (!z4) {
            this.f17115c = this.f17130k0 ? getLensZoomIndex() : h.F(this.f17129k, f13, this.f17112a, z7);
        }
        l(z4, true, z7);
    }

    public final void k(float f10, int i10, boolean z4) {
        if (!Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
            throw new IllegalStateException("setZoomRatio() must be called on main ui thread.");
        }
        int iF = h.F(this.f17129k, f10, this.f17112a, z4);
        this.f17127j = f10;
        if (!this.f17136n0) {
            this.f17136n0 = true;
            this.f17127j = h.J(this.f17129k);
        }
        LogU.i("ZoomRatioToggleView", "setZoomRatio(): a = " + s2.u(i10) + ",i = " + this.f17125i + ",z = " + this.f17127j + ",ti =" + iF + ",tz =" + f10);
    }

    public final void l(boolean z4, boolean z7, boolean z10) {
        if (this.f17148t0) {
            return;
        }
        Log.d("ZoomRatioToggleView", A.O.b("setSuppressed(): ", z4), new Object[0]);
        if (z4 == this.f17145s && !z7) {
            Log.d("ZoomRatioToggleView", A.O.b("setSuppressed() ignored: ", z4), new Object[0]);
            return;
        }
        this.f17145s = z4;
        if (z4) {
            getChildAt(0).setVisibility(0);
            return;
        }
        int lensZoomIndex = this.f17130k0 ? getLensZoomIndex() : h.F(this.f17129k, this.f17127j, this.f17112a, z10);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            if (i10 == lensZoomIndex) {
                zoomTextImageView.getClass();
                zoomTextImageView.d(this.f17127j, false);
                zoomTextImageView.e(true, false);
            } else {
                zoomTextImageView.e(false, false);
            }
            zoomTextImageView.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z4, int i10, boolean z7, boolean z10, boolean z11, int i11) {
        c cVar;
        float f10;
        float f11;
        float f12;
        float f13;
        ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
        ZoomTextImageView zoomTextImageView2 = (ZoomTextImageView) getChildAt(this.f17125i);
        float fE = h.E(this.f17129k, i10, this.f17112a, z11);
        float fE2 = h.E(this.f17129k, this.f17125i, this.f17112a, z11);
        boolean z12 = this.f17125i == i10;
        if (!z12) {
            ValueAnimator[] valueAnimatorArr = this.f17128j0;
            ValueAnimator valueAnimator = valueAnimatorArr[0];
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimatorArr[0].removeAllListeners();
                valueAnimatorArr[0].removeAllUpdateListeners();
                valueAnimatorArr[0].cancel();
                valueAnimatorArr[0] = null;
            }
            Log.d("ZoomRatioToggleView", A.O.b("showZoomChildView isLayoutChange :", z10), new Object[0]);
            if (z10 || this.f17119f) {
                setZoomSelectedViewPosition(a(i10));
            } else {
                int viewWidth = getViewWidth();
                int viewHeight = getViewHeight();
                int itemWidth = getItemWidth();
                boolean z13 = this.f17112a;
                int childCount = getChildCount();
                float f14 = childCount / 2.0f;
                boolean z14 = this.b;
                if (z13) {
                    boolean z15 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        float f15 = (viewHeight / 2.0f) - (f14 * itemWidth);
                        f13 = (this.f17125i * itemWidth) + f15;
                        f12 = f15 + (i10 * itemWidth);
                    } else {
                        float f16 = z14 ? ((viewWidth / 2.0f) - (itemWidth * f14)) + (((childCount - 1) - this.f17125i) * itemWidth) : ((viewWidth / 2.0f) - (itemWidth * f14)) + (this.f17125i * itemWidth);
                        if (z14) {
                            f10 = (viewWidth / 2.0f) - (f14 * itemWidth);
                            f11 = ((childCount - 1) - i10) * itemWidth;
                        } else {
                            f10 = (viewWidth / 2.0f) - (f14 * itemWidth);
                            f11 = i10 * itemWidth;
                        }
                        f12 = f10 + f11;
                        f13 = f16;
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f13, f12);
                    valueAnimatorArr[0] = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.addListener(new o(this, f12, 1));
                    valueAnimatorArr[0].addUpdateListener(new s5.h(this));
                    EaseManager.SpringInterpolator springInterpolator = new EaseManager.SpringInterpolator();
                    springInterpolator.setDamping(0.9f);
                    springInterpolator.setResponse(0.3f);
                    valueAnimatorArr[0].setInterpolator(springInterpolator);
                    valueAnimatorArr[0].setDuration(900L);
                    M2.i(valueAnimatorArr[0]);
                    valueAnimatorArr[0].start();
                }
            }
            if (this.f17139p != null && i11 == 1) {
                C1439d.f().k();
            }
            i();
            List<Integer> list = this.f17122g0;
            if (!(list == null ? false : list.contains(Integer.valueOf(i10))) || !f(this.f17125i)) {
                int i12 = this.f17125i;
                List<Integer> list2 = this.f17122g0;
                if ((list2 == null ? false : list2.contains(Integer.valueOf(i12))) && f(i10)) {
                    List<Integer> list3 = this.f17122g0;
                    boolean zContains = list3 == null ? false : list3.contains(Integer.valueOf(i10));
                    boolean z16 = !zContains;
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    valueAnimator2.setIntValues(!zContains ? 0 : this.f17117d0, !zContains ? this.f17117d0 : 0);
                    valueAnimator2.setDuration(200L);
                    valueAnimator2.setInterpolator(new f());
                    valueAnimator2.addUpdateListener(new d3.c(this, 1));
                    valueAnimator2.addListener(new s5.g(this, z16));
                    valueAnimator2.start();
                }
                this.f17125i = i10;
            }
        }
        if (zoomTextImageView2 != null) {
            zoomTextImageView2.e(false, false);
            if (((k0) Z.a.i().v(k0.class)) == null || this.f17130k0) {
                z12 = false;
            }
            zoomTextImageView2.d(fE2, z12 || this.f17121g);
            zoomTextImageView2.invalidate();
            zoomTextImageView2.invalidate();
        }
        if (zoomTextImageView != null) {
            zoomTextImageView.e(true, z4);
            if (!z7) {
                fE = this.f17127j;
            }
            zoomTextImageView.d(fE, false);
            if (z7 && (cVar = this.f17139p) != null) {
                int iIntValue = ((Integer) zoomTextImageView.getTag()).intValue();
                int i13 = this.f17129k;
                ((FragmentZoomToggle) cVar).Eg(iIntValue, (i13 == 167 || i13 == 180) ? 17 : 0);
            }
            if (zoomTextImageView2 != null) {
                zoomTextImageView2.invalidate();
                zoomTextImageView2.invalidate();
            }
            if (zoomTextImageView.f17177k0) {
                return;
            }
            CharSequence contentDescription = zoomTextImageView.getContentDescription();
            if (this.f17121g) {
                return;
            }
            this.d = contentDescription;
            Handler handler = this.f17147t;
            a aVar = this.f17150u0;
            handler.removeCallbacks(aVar);
            handler.postDelayed(aVar, 500L);
        }
    }

    public final void n(int i10, boolean z4) {
        this.f17115c = this.f17130k0 ? getLensZoomIndex() : h.F(this.f17129k, this.f17127j, this.f17112a, z4);
        if (this.f17145s) {
            if (((FragmentZoomToggle) this.f17141q).rf(this.f17129k) && i10 == 0) {
                return;
            }
            setSuppressedZoomRatio(this.f17127j);
            Log.d("ZoomRatioToggleView", "updateParamByZoomRatio(): mIsSuppressed", new Object[0]);
            return;
        }
        if (i10 == 0 || i10 == 6) {
            Log.d("ZoomRatioToggleView", "updateParamByZoomRatio(): ignored as source is toggle button", new Object[0]);
            return;
        }
        int iF = h.F(this.f17129k, this.f17127j, this.f17112a, z4);
        boolean z7 = iF == this.f17125i || getVisibility() != 0;
        if (this.f17130k0) {
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                iF = this.f17125i;
                if (e()) {
                    if (this.f17127j >= this.f17124h0.get(0).floatValue()) {
                        iF = getLensZoomIndex();
                    }
                }
            } else {
                iF = getLensZoomIndex();
            }
        }
        m(!z7, iF, false, i10 == 9, z4, i10);
    }

    public final void o(ZoomTextImageView zoomTextImageView) {
        int i10;
        if (this.f17148t0) {
            return;
        }
        zoomTextImageView.setIsShowRatioAsFocalLens(false);
        if (this.f17129k == 171 && O.d(Z.a.f().K(), h.o0())) {
            float[] fArrP = h.P(171, false);
            boolean z4 = C3593b.f29847h;
            int[] iArrF = C3593b.C0436b.f29857a.f(Z.a.f().K());
            if (fArrP.length != iArrF.length) {
                Log.e("ZoomRatioToggleView", "getZoomRatioSparseArray: invalid data! zoomArray = " + Arrays.toString(fArrP) + ", focalLengthArray = " + Arrays.toString(iArrF), new Object[0]);
            }
            int iMin = Math.min(fArrP.length, iArrF.length);
            float[] fArr = new float[iMin * 2];
            for (int i11 = 0; i11 < iMin; i11++) {
                int i12 = i11 * 2;
                fArr[i12] = fArrP[i11];
                fArr[i12 + 1] = iArrF[i11];
            }
            Log.d("ZoomRatioToggleView", A.O.d(new StringBuilder("updateFocalLengthMap: FocalLengthMap "), fArr), new Object[0]);
            zoomTextImageView.setFocalLengthMap(fArr);
            zoomTextImageView.setIsShowRatioAsFocalLens(true);
            i10 = 9;
        } else if (L.m(this.f17129k)) {
            zoomTextImageView.setIsShowRatioAsFocalLens(true);
            i10 = 7;
        } else {
            int i13 = this.f17129k;
            i10 = (((i13 == 188 || i13 == 175 || i13 == 173) && this.f17143r != 2) || Z.a.f().K()) ? 5 : 6;
        }
        zoomTextImageView.c(i10, this.f17129k);
        zoomTextImageView.setBaseFocalLens(this.f17142q0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZoomTextImageView zoomTextImageView;
        String componentValue;
        if (getVisibility() == 0) {
            Optional<U> map = a4.d.impl().map(new C2675b(6));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                v.t0(this.f17129k, true);
                int iIndexOfChild = indexOfChild(view);
                if (this.f17138o0 || iIndexOfChild != this.f17125i) {
                    boolean zH = Z3.a.h();
                    if (iIndexOfChild != -1) {
                        X.k(iIndexOfChild, "clickChildAtIndex: ", "ZoomRatioToggleView");
                        if (iIndexOfChild != this.f17125i) {
                            if (((Boolean) R0.impl().map(new C0581k(9)).orElse(bool)).booleanValue()) {
                                l.g().m("sat_switch");
                            }
                            if (this.f17129k == 171) {
                                boolean z4 = C3593b.f29847h;
                                if (C3593b.C0436b.f29857a.e.G4()) {
                                    W0 w0A = Z.a.a();
                                    if (w0A.g("pref_ultra_wide_bokeh_enabled", false)) {
                                        w0A.f();
                                        w0A.m("pref_ultra_wide_bokeh_enabled", false);
                                        w0A.b();
                                    } else {
                                        w0A.f();
                                        w0A.m("pref_ultra_wide_bokeh_enabled", true);
                                        w0A.b();
                                    }
                                }
                            }
                            m(true, iIndexOfChild, true, false, zH, -1);
                            return;
                        }
                        k0 k0Var = (k0) Z.a.i().v(k0.class);
                        if (!g(iIndexOfChild) || this.f17139p == null) {
                            if (!this.f17145s || (zoomTextImageView = (ZoomTextImageView) getChildAt(iIndexOfChild)) == null) {
                                return;
                            }
                            zoomTextImageView.d(this.f17127j, false);
                            c cVar = this.f17139p;
                            if (cVar != null) {
                                ((FragmentZoomToggle) cVar).Eg(((Integer) zoomTextImageView.getTag()).intValue(), 0);
                                return;
                            }
                            return;
                        }
                        if (!k0Var.isSupportMode(this.f17129k)) {
                            ((FragmentZoomToggle) this.f17139p).si();
                            return;
                        }
                        if (k0Var.m(this.f17112a ? (getChildCount() - 1) - iIndexOfChild : iIndexOfChild) && g(iIndexOfChild)) {
                            String componentValue2 = k0Var.getComponentValue(this.f17129k);
                            int i10 = this.f17129k;
                            if (!k0Var.isEmpty()) {
                                List<com.android.camera.data.data.d> items = k0Var.getItems();
                                if (items.size() >= 2) {
                                    float f10 = Float.parseFloat(k0Var.getComponentValue(i10));
                                    int size = items.size();
                                    int i11 = size - 1;
                                    while (true) {
                                        if (i11 < 0) {
                                            componentValue = null;
                                            break;
                                        } else if (Float.compare(f10, Float.parseFloat(items.get(i11).f12804p)) >= 0) {
                                            int i12 = 1 + i11;
                                            componentValue = (i12 >= size || items.get(i11).f12793c != items.get(i12).f12793c) ? items.get(k0Var.f21896i.get(i10)[items.get(i11).f12793c]).f12804p : items.get(i12).f12804p;
                                        } else {
                                            i11--;
                                        }
                                    }
                                } else {
                                    componentValue = k0Var.getComponentValue(i10);
                                }
                            } else {
                                componentValue = String.valueOf(1.0f);
                            }
                            Log.d("ZoomRatioToggleView", N.g("currentValue = ", componentValue2, " nextValue = ", componentValue), new Object[0]);
                            if (componentValue != null) {
                                k0Var.setComponentValue(this.f17129k, componentValue);
                                ((FragmentZoomToggle) this.f17141q).ah(Float.parseFloat(componentValue), iIndexOfChild);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        a aVar;
        super.onDetachedFromWindow();
        Handler handler = this.f17147t;
        if (handler == null || (aVar = this.f17150u0) == null) {
            return;
        }
        handler.removeCallbacks(aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0078, code lost:
    
        if (getPadZoomViewRightToScreenLeft() < s0.C3290b.p(r14).left) goto L34;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int iA;
        int i10;
        int i11 = this.f17115c;
        int childCount = getChildCount();
        float f10 = childCount / 2.0f;
        int width = getWidth();
        int height = getHeight();
        float zoomViewBgDelta = getZoomViewBgDelta();
        int itemWidth = getItemWidth();
        int itemSize = getItemSize();
        boolean z4 = this.f17112a;
        boolean z7 = this.b;
        float f11 = itemSize;
        float f12 = f11 / 2.0f;
        boolean zI = Y.a.f10219f.i();
        int iA2 = Y.d.f10231c.a((C3290b.c() || C3290b.U()) ? R.color.panel_entrance_bg_pad_color : R.color.zoom_ratio_toggle_view_bg_color, zI);
        if (C3290b.P() || C3290b.Q()) {
            iA = Y.d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
        } else if (C3294f.f28108n || zI) {
            i10 = iA2;
            iA = i10;
        } else {
            int iB = ((u0) Z.a.i().v(u0.class)).b();
            if (!this.f17112a) {
                i10 = iA2;
                if (!C3290b.Y() ? iB != 4 || C3290b.V() : iB == 4 || iB == 3) {
                    iA = i10;
                }
            }
            iA = Y.d.f10231c.a(R.color.zoom_ratio_toggle_view_square_bg_color, zI);
        }
        if (childCount > 1) {
            float zoomSelectedViewPosition = getZoomSelectedViewPosition();
            int iSave = canvas.save();
            this.f17113a0.setColor(iA);
            this.f17131l.setColor(iA);
            this.f17131l.setStyle(Paint.Style.FILL);
            float f13 = itemWidth;
            MiThemeCompat.getImpl().getOperationZoom().drawZoomToggleTotalBackground(canvas, z4, f11, f13, this.f17153y, width, height, f10, zoomViewBgDelta, this.f17131l);
            MiThemeCompat.getImpl().getOperationZoom().drawZoomToggleTotalBackgroundStroke(getContext(), canvas, z4, f11, f13, this.f17153y, width, height, f10, zoomViewBgDelta, this.f17131l);
            canvas.restoreToCount(iSave);
            MiThemeCompat.getImpl().getOperationZoom().drawZoomToggleSelectBackground(canvas, z4, z7, childCount, zoomSelectedViewPosition, this.f17153y, width, height, f13, i11, f12, this.f17113a0);
            if (e()) {
                float f14 = f13 / 2.0f;
                float fB = ((b(this.f17122g0.get(1).intValue()) + f14) + (b(this.f17122g0.get(0).intValue()) + f14)) / 2.0f;
                int i12 = this.f17120f0;
                float f15 = fB - i12;
                float f16 = i12 + fB;
                float f17 = height / 2.0f;
                int i13 = this.f17118e0;
                float f18 = f17 - i13;
                float f19 = f17 + i13;
                canvas.drawRoundRect(f15, f18, f16, f19, i13, i13, this.f17116c0);
                int i14 = this.f17118e0;
                canvas.drawRoundRect(f15, f18, f16, f19, i14, i14, this.f17114b0);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int width;
        int height;
        int i14;
        int i15;
        int i16;
        int childCount = getChildCount();
        if (childCount <= 0) {
            return;
        }
        this.f17135n = childCount == 5 ? this.f17133m / 4 : this.f17133m / 2;
        if (childCount == 1) {
            this.f17135n = getOneZoomRatioEdge();
        }
        float f10 = childCount / 2.0f;
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.f17135n;
        int i17 = 0;
        if (this.f17112a) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                height = ((getHeight() / 2) - Math.round(this.f17133m * f10)) - paddingRight;
                width = 0;
            } else {
                width = !this.b ? ((getWidth() / 2) - Math.round(this.f17133m * f10)) - paddingRight : Math.round(this.f17133m * f10) + (getWidth() / 2) + paddingRight;
                height = 0;
            }
        }
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            if (this.f17112a) {
                int i18 = this.f17151w / 2;
                int width2 = getWidth();
                int i19 = this.f17133m;
                int iB = androidx.appcompat.widget.a.b(width2, i19, 2, i18);
                if (childCount == 1) {
                    i16 = (paddingRight * 2) + i19;
                } else {
                    if (i17 == 0 || i17 == childCount - 1) {
                        i19 += paddingRight;
                    }
                    i16 = i19;
                }
                childAt.setLayoutParams(new ViewGroup.LayoutParams(getWidth(), i16));
                int i20 = i16 + height;
                childAt.layout(width, height, getWidth() + width, i20);
                int i21 = this.f17151w / 2;
                if (i17 == 0) {
                    i21 += paddingRight;
                }
                childAt.setPadding(iB, i21, iB, i17 == childCount + (-1) ? (this.f17151w / 2) + paddingRight : this.f17151w / 2);
                height = i20;
            } else {
                int i22 = this.f17151w / 2;
                int height2 = getHeight();
                int i23 = this.f17133m;
                int iB2 = androidx.appcompat.widget.a.b(height2, i23, 2, i22);
                if (this.b) {
                    if (childCount == 1) {
                        i14 = (paddingRight * 2) + i23;
                    } else {
                        if (i17 == 0 || i17 == childCount - 1) {
                            i23 += paddingRight;
                        }
                        i14 = i23;
                    }
                    width -= i14;
                    childAt.setLayoutParams(new ViewGroup.LayoutParams(i14, getHeight()));
                    childAt.layout(width, height, i14 + width, getHeight() + height);
                    int i24 = i17 == childCount + (-1) ? (this.f17151w / 2) + paddingRight : this.f17151w / 2;
                    int i25 = this.f17151w / 2;
                    if (i17 == 0) {
                        i25 += paddingRight;
                    }
                    childAt.setPadding(i24, iB2, i25, iB2);
                } else {
                    if (childCount == 1) {
                        i15 = (paddingRight * 2) + i23;
                    } else {
                        if (i17 == 0 || i17 == childCount - 1) {
                            i23 += paddingRight;
                        }
                        i15 = i23;
                    }
                    childAt.setLayoutParams(new ViewGroup.LayoutParams(i15, getHeight()));
                    int i26 = i15 + width;
                    childAt.layout(width, height, i26, getHeight() + height);
                    int i27 = this.f17151w / 2;
                    if (i17 == 0) {
                        i27 += paddingRight;
                    }
                    childAt.setPadding(i27, iB2, i17 == childCount + (-1) ? (this.f17151w / 2) + paddingRight : this.f17151w / 2, iB2);
                    width = i26;
                }
            }
            i17++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            if (getChildAt(i14).getVisibility() != 8) {
                if (this.f17112a) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        i13 += this.f17133m;
                    } else {
                        i12 += this.f17133m;
                    }
                }
            }
        }
        this.f17135n = childCount == 5 ? this.f17133m / 4 : this.f17133m / 2;
        if (childCount == 1) {
            this.f17135n = getOneZoomRatioEdge();
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + (this.f17112a ? this.f17133m : this.f17135n * 2) + i12, getSuggestedMinimumWidth()), i10, 0), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + (this.f17112a ? this.f17135n * 2 : this.f17133m) + i13, getSuggestedMinimumHeight()), i11, 0));
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view instanceof ZoomRatioToggleView) {
            Log.d("ZoomRatioToggleView", C0644w3.i("onVisibilityChanged = ", i10), new Object[0]);
            this.e = i10;
        }
    }

    public void setActionListener(c cVar) {
        this.f17139p = cVar;
    }

    public void setBackgroundColor(boolean z4) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((ZoomTextImageView) getChildAt(i10)).b(this.f17129k, z4);
        }
        invalidate();
    }

    public void setBaseFocalLens(String str) {
        this.f17142q0 = Float.parseFloat(str.replace("mm", ""));
    }

    public void setCurrentMode(int i10) {
        this.f17129k = i10;
    }

    public void setEnableStroke(boolean z4) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            if (zoomTextImageView != null) {
                zoomTextImageView.setEnableStroke(z4);
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        Log.d("ZoomRatioToggleView", A.O.b("setEnabled(): ", z4), new Object[0]);
    }

    public void setIgnoreAnnounceAccessibility(boolean z4) {
        this.f17121g = z4;
    }

    public void setIgnoreFreshSuppress(boolean z4) {
        this.f17148t0 = z4;
    }

    public void setIgnoreZoomSelectedAnimation(boolean z4) {
        this.f17119f = z4;
    }

    public void setIsSupportedPanelShow(boolean z4) {
        this.f17138o0 = z4;
    }

    public void setIsSwitchMode(boolean z4) {
    }

    public void setLensDefaultZoomValue(float f10) {
    }

    public void setLensType(String str) {
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                childAt.setRotation(f10);
            }
        }
    }

    public void setSuppressedZoomRatio(float f10) {
        ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(0);
        zoomTextImageView.d(f10, false);
        CharSequence contentDescription = zoomTextImageView.getContentDescription();
        if (this.f17121g) {
            return;
        }
        this.d = contentDescription;
        Handler handler = this.f17147t;
        a aVar = this.f17150u0;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 500L);
    }

    public void setSwitchLensListener(b bVar) {
        this.f17141q = bVar;
    }

    public void setUseSliderAllowed(int i10) {
        this.f17143r = i10;
    }

    public void setVerType(boolean z4) {
        if (this.f17112a != z4) {
            this.f17112a = z4;
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
                zoomTextImageView.f17190w = 0;
                zoomTextImageView.f17191x = 0;
                zoomTextImageView.f17192y = 0;
                zoomTextImageView.f17157V = 0;
                zoomTextImageView.f17158W = 0;
                zoomTextImageView.f17160a0 = 0;
                zoomTextImageView.invalidate();
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        StringBuilder sb2 = new StringBuilder("setVisibility(): ");
        sb2.append(i10 != 0 ? i10 != 4 ? i10 != 8 ? "UNKNOWN" : "GONE" : "INVISIBLE" : "VISIBLE");
        sb2.append(DumpTrace.getCallers(20));
        Log.d("ZoomRatioToggleView", sb2.toString(), new Object[0]);
        if (i10 != 0) {
            ((Activity) getContext()).runOnUiThread(new i(this, 6));
        }
    }

    public void setZoomSelectedViewPosition(float f10) {
        this.f17111W = f10;
        invalidate();
    }

    public void setZoomViewBgDelta(float f10) {
        this.f17110V = f10;
        invalidate();
    }

    public void setmDrawOpticalLineZoomToggleIndexes(List<Integer> list) {
        Log.d("ZoomRatioToggleView", "setmDrawOpticalLineZoomToggleIndexes = " + list, new Object[0]);
        this.f17122g0 = list;
    }

    public void setmDrawOpticalLineZoomToggleRatios(List<Float> list) {
        Log.d("ZoomRatioToggleView", "setmDrawOpticalLineZoomToggleRatios = " + list, new Object[0]);
        this.f17124h0 = list;
    }
}
