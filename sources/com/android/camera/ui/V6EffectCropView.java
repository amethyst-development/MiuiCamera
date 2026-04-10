package com.android.camera.ui;

import A.C0542c0;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.lang.ref.WeakReference;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class V6EffectCropView extends View {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f16717p0 = C3294f.b(64.0f);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f16718q0 = C3294f.b(10.0f) * C3294f.b(10.0f);

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final float f16719r0 = C3294f.b(30.0f) * C3294f.b(30.0f);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f16720s0 = C3294f.b(18.0f);

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f16721t0 = C3294f.b(36.0f);

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f16722u0 = C3294f.b(20.0f);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f16723v0 = C3294f.b(5.0f);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f16724V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f16725W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16726a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f16727a0;
    public final RectF b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f16728b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f16729c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f16730c0;
    public final RectF d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Ui.g f16731d0;
    public final RectF e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f16732e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RectF f16733f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f16734f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16735g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f16736g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16737h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public HandlerThread f16738h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16739i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public P5.Y f16740i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f16741j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public v0 f16742j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16743k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f16744k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16745l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final ObjectAnimator f16746l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Point f16747m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final ObjectAnimator f16748m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Point f16749n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f16750n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Point f16751o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public PointF f16752o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final PointF f16753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final PointF f16754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16755r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double f16756s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f16757t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16758u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16759w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Paint f16760x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f16761y;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            V6EffectCropView v6EffectCropView = V6EffectCropView.this;
            if (v6EffectCropView.f16748m0.isRunning()) {
                v6EffectCropView.f16744k0 = false;
            }
        }
    }

    public V6EffectCropView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new RectF();
        this.f16729c = new RectF();
        this.d = new RectF();
        this.e = new RectF();
        this.f16733f = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
        this.f16747m = new Point();
        this.f16749n = new Point();
        this.f16751o = new Point();
        this.f16753p = new PointF();
        this.f16754q = new PointF();
        this.f16757t = 0.0f;
        this.f16758u = 0;
        this.f16759w = 0;
        this.f16731d0 = new Ui.g();
        this.f16732e0 = 0;
        this.f16734f0 = 0;
        a aVar = new a();
        Paint paint = new Paint();
        this.f16726a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        paint.setStrokeWidth(C3594c.f29859c ? 4 : 2);
        Paint paint2 = new Paint();
        this.f16760x = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f16761y = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
        ObjectAnimator objectAnimator = (ObjectAnimator) AnimatorInflater.loadAnimator(context, R.animator.ck);
        this.f16746l0 = objectAnimator;
        ObjectAnimator objectAnimator2 = (ObjectAnimator) AnimatorInflater.loadAnimator(context, R.animator.cl);
        this.f16748m0 = objectAnimator2;
        objectAnimator.setTarget(EffectController.q());
        objectAnimator.setValues(PropertyValuesHolder.ofKeyframe(objectAnimator.getPropertyName(), Keyframe.ofFloat(0.0f), Keyframe.ofFloat(0.3f, 1.0f), Keyframe.ofFloat(1.0f, 1.0f)));
        objectAnimator2.setTarget(EffectController.q());
        objectAnimator2.addListener(aVar);
    }

    public static float b(PointF pointF, float f10, PointF pointF2, float f11) {
        float f12 = pointF.x;
        float f13 = pointF.y;
        float f14 = pointF2.x;
        float f15 = pointF2.y;
        if (f12 == f14) {
            float f16 = f10 - f12;
            return f16 * f16;
        }
        if (f13 == f15) {
            float f17 = f11 - f13;
            return f17 * f17;
        }
        float f18 = f14 - f12;
        float f19 = f15 - f13;
        float fD = C0542c0.d(f11, f13, f19, (f10 - f12) * f18) / ((f19 * f19) + (f18 * f18));
        float f20 = f10 - ((f18 * fD) + f12);
        float f21 = ((f19 * fD) + f13) - f11;
        return (f21 * f21) + (f20 * f20);
    }

    public static boolean e(Point[] pointArr, int i10, int i11) {
        if (pointArr.length != 0) {
            for (Point point : pointArr) {
                if (point == null) {
                    return false;
                }
                if (point.x == i10 || point.y == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @JacocoForceIgnore
    public static boolean f(float f10, float f11) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if ((!C3594c.d() || C3294f.u()) && !C3594c.c()) {
            return C3290b.p(((f0.u0) Z.a.i().v(f0.u0.class)).b()).contains((int) f10, (int) f11);
        }
        return true;
    }

    private Rect getPreviewRect() {
        f0.u0 u0Var = (f0.u0) Z.a.i().v(f0.u0.class);
        return (u0Var == null ? 0 : u0Var.b()) == 5 ? C3290b.t(1) : com.android.camera.data.data.v.i();
    }

    private int getTiltCircleAnimStart() {
        Rect previewRect = getPreviewRect();
        return (previewRect.height() + previewRect.width()) / 2;
    }

    private int getTiltCircleDefaultRadius() {
        Rect previewRect = getPreviewRect();
        return ((previewRect.height() + previewRect.width()) * 9) / 56;
    }

    private int getTiltParallelAnimStart() {
        return com.android.camera.data.data.v.i().height();
    }

    private int getTiltParallelDefaultWidth() {
        return com.android.camera.data.data.v.i().height() / 3;
    }

    public static int h(Point point, Point point2) {
        int i10 = point.x - point2.x;
        int i11 = point.y - point2.y;
        return (i11 * i11) + (i10 * i10);
    }

    public final void a(Point point, Point point2) {
        int i10;
        if (h(point, point2) < f16718q0) {
            return;
        }
        RectF rectF = this.e;
        int iWidth = (int) rectF.width();
        int iHeight = (int) rectF.height();
        int i11 = point.x;
        int i12 = point2.x;
        Point point3 = this.f16749n;
        Point point4 = this.f16747m;
        if (i11 == i12) {
            int iClamp = MathUtils.clamp(i11, 0, iWidth);
            point4.set(iClamp, 0);
            point3.set(iClamp, iHeight);
            return;
        }
        int i13 = point.y;
        if (i13 == point2.y) {
            int iClamp2 = MathUtils.clamp(i13, 0, iHeight);
            point4.set(0, iClamp2);
            point3.set(iWidth, iClamp2);
            return;
        }
        Point[] pointArr = new Point[2];
        float f10 = (r13 - i13) / (i12 - i11);
        int i14 = (int) (i11 - (i13 / f10));
        if (i14 < 0 || i14 > iWidth) {
            i10 = 0;
        } else {
            pointArr[0] = new Point(i14, 0);
            i10 = 1;
        }
        int i15 = (int) (((iHeight - point.y) / f10) + point.x);
        if (i15 >= 0 && i15 <= iWidth) {
            pointArr[i10] = new Point(i15, iHeight);
            i10++;
        }
        int i16 = (int) (point.y - (point.x * f10));
        if (i16 >= 0 && i16 <= iHeight && !e(pointArr, 0, i16)) {
            pointArr[i10] = new Point(0, i16);
            i10++;
        }
        int i17 = (int) (((iWidth - point.x) * f10) + point.y);
        if (i17 >= 0 && i17 <= iHeight && !e(pointArr, iWidth, i17)) {
            pointArr[i10] = new Point(iWidth, i17);
            i10++;
        }
        if (i10 == 1) {
            pointArr[i10] = new Point(pointArr[0]);
            i10++;
        }
        if (i10 == 2) {
            int i18 = f16717p0;
            if (i18 * i18 <= h(pointArr[0], pointArr[1])) {
                Point point5 = pointArr[0];
                point4.set(point5.x, point5.y);
                Point point6 = pointArr[1];
                point3.set(point6.x, point6.y);
            }
        }
    }

    public final void c() {
        if (this.f16741j) {
            this.f16741j = false;
            setVisibility(4);
            EffectController effectControllerQ = EffectController.q();
            P0.c cVar = effectControllerQ.f12956y;
            cVar.f6462a.set(0.0f, 0.0f, 0.0f, 0.0f);
            cVar.b.set(0.0f, 0.0f);
            cVar.f6463c.set(0.0f, 0.0f);
            cVar.e = 0.0f;
            WeakReference<e0> weakReference = effectControllerQ.f12932D;
            e0 e0Var = weakReference != null ? weakReference.get() : null;
            if (e0Var != null) {
                e0Var.d("circle".equals(((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160)) ? De.d.f1959j : De.d.f1960k, cVar, Float.valueOf(effectControllerQ.f12955x));
            }
            EffectController.q().O(0);
        }
    }

    public final void d() {
        boolean z4 = !com.android.camera.data.data.v.e0();
        boolean zEquals = com.android.camera.data.data.v.e0() ? ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160).equals("circle") : false;
        if (this.f16741j && this.f16743k == z4 && this.f16745l == zEquals) {
            return;
        }
        this.f16741j = true;
        this.f16739i = 0;
        setVisibility(0);
        this.f16743k = z4;
        this.f16745l = zEquals;
        boolean zE0 = com.android.camera.data.data.v.e0();
        RectF rectF = this.b;
        if (zE0) {
            Point point = this.f16747m;
            RectF rectF2 = this.e;
            point.set(0, ((int) rectF2.height()) / 2);
            this.f16749n.set((int) rectF2.width(), ((int) rectF2.height()) / 2);
            this.f16758u = getTiltParallelAnimStart();
            this.f16759w = getTiltCircleAnimStart();
            this.f16725W = System.currentTimeMillis();
            this.f16730c0 = 600L;
            int tiltParallelDefaultWidth = getTiltParallelDefaultWidth();
            int i10 = this.f16758u;
            this.f16732e0 = tiltParallelDefaultWidth - i10;
            this.f16727a0 = i10;
            int tiltCircleDefaultRadius = getTiltCircleDefaultRadius();
            int i11 = this.f16759w;
            this.f16734f0 = tiltCircleDefaultRadius - i11;
            this.f16728b0 = i11;
            RectF rectF3 = this.d;
            float fCenterX = rectF3.centerX();
            float fCenterY = rectF3.centerY();
            float f10 = this.f16759w;
            rectF.set(fCenterX - f10, fCenterY - f10, fCenterX + f10, fCenterY + f10);
            v0 v0Var = this.f16742j0;
            if (v0Var != null) {
                v0Var.sendEmptyMessage(1);
            }
            P5.Y y10 = this.f16740i0;
            if (y10 != null) {
                y10.sendEmptyMessage(zEquals ? 2 : 1);
            }
            invalidate();
        } else {
            rectF.set(this.f16729c);
            setLayerType(2, null);
        }
        EffectController.q().O(0);
        g();
    }

    public final void g() {
        RectF rectF = this.e;
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        RectF rectF2 = this.f16733f;
        RectF rectF3 = this.b;
        rectF2.set(rectF3.left / fWidth, rectF3.top / fHeight, rectF3.right / fWidth, rectF3.bottom / fHeight);
        PointF pointF = this.f16753p;
        Point point = this.f16747m;
        pointF.set(point.x / fWidth, point.y / fHeight);
        PointF pointF2 = this.f16754q;
        Point point2 = this.f16749n;
        pointF2.set(point2.x / fWidth, point2.y / fHeight);
        this.f16755r = h(point, point2);
        int i10 = this.f16758u;
        Point point3 = new Point();
        int i11 = point.x;
        if (i11 == point2.x) {
            point3.set(i11 - i10, point.y);
        } else {
            int i12 = point.y;
            if (i12 == point2.y) {
                point3.set(i11, i12 - i10);
            } else {
                float fSqrt = (float) Math.sqrt(this.f16755r);
                int i13 = point.y;
                int i14 = point.x;
                point3.set(i14 + ((int) (((i13 - point2.y) * i10) / fSqrt)), i13 - ((int) (((i14 - point2.x) * i10) / fSqrt)));
            }
        }
        this.f16757t = (float) Math.sqrt(b(pointF, point3.x / rectF.width(), pointF2, point3.y / rectF.height()));
        EffectController effectControllerQ = EffectController.q();
        float f10 = this.f16757t;
        P0.c cVar = effectControllerQ.f12956y;
        cVar.f6462a.set(rectF2);
        cVar.b.set(pointF);
        cVar.f6463c.set(pointF2);
        cVar.e = f10;
        WeakReference<e0> weakReference = effectControllerQ.f12932D;
        e0 e0Var = weakReference != null ? weakReference.get() : null;
        if (e0Var != null) {
            e0Var.d("circle".equals(((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160)) ? De.d.f1959j : De.d.f1960k, cVar, Float.valueOf(effectControllerQ.f12955x));
        }
        if (this.f16743k) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f16741j && this.f16743k) {
            RectF rectF = this.b;
            canvas.drawRect(rectF, this.f16726a);
            float f10 = rectF.left;
            float f11 = rectF.top;
            float f12 = f16723v0;
            Paint paint = this.f16760x;
            canvas.drawCircle(f10, f11, f12, paint);
            canvas.drawCircle(rectF.right, rectF.top, f12, paint);
            canvas.drawCircle(rectF.left, rectF.bottom, f12, paint);
            canvas.drawCircle(rectF.right, rectF.bottom, f12, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        int iHeight;
        int i14;
        Point point;
        Rect previewRect = getPreviewRect();
        if (C3294f.z() && C3299k.g()) {
            this.f16750n0 = C3294f.f((Activity) getContext());
            int iWidth = previewRect.width();
            int iHeight2 = previewRect.height();
            if (C3299k.g() && C3294f.z()) {
                if (iWidth > iHeight2) {
                    iWidth = iHeight2;
                    iHeight2 = iWidth;
                }
                point = new Point(iWidth, iHeight2);
            } else {
                point = new Point(iWidth, iHeight2);
            }
            i14 = point.x;
            iHeight = point.y;
        } else {
            int iWidth2 = previewRect.width();
            iHeight = previewRect.height();
            i14 = iWidth2;
        }
        float f10 = i14;
        float f11 = iHeight;
        this.e.set(0.0f, 0.0f, f10, f11);
        RectF rectF = this.f16729c;
        rectF.set((i14 * 3) / 8, (iHeight * 3) / 8, (i14 * 5) / 8, (iHeight * 5) / 8);
        float tiltCircleDefaultRadius = getTiltCircleDefaultRadius();
        RectF rectF2 = this.d;
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        rectF2.set(f12 - tiltCircleDefaultRadius, f13 - tiltCircleDefaultRadius, f12 + tiltCircleDefaultRadius, f13 + tiltCircleDefaultRadius);
        RectF rectF3 = this.b;
        if (!this.f16743k) {
            rectF = rectF2;
        }
        rectF3.set(rectF);
        int i15 = iHeight / 2;
        this.f16747m.set(0, i15);
        this.f16749n.set(i14, i15);
        this.f16736g0 = (iHeight * 2) / 3;
        this.f16758u = this.f16741j ? getTiltParallelDefaultWidth() : getTiltParallelAnimStart();
        g();
    }
}
