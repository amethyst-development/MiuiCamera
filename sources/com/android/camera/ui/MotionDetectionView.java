package com.android.camera.ui;

import A.C0593m1;
import V3.c1;
import V3.e1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.LinkedHashMap;
import java.util.Locale;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MotionDetectionView extends View {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Rect f16434j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f16435k0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ValueAnimator f16436V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ValueAnimator f16437W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f16438a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ValueAnimator f16439a0;
    public float b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ValueAnimator f16440b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16441c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ValueAnimator f16442c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ValueAnimator f16443d0;
    public float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ValueAnimator f16444e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16445f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ValueAnimator f16446f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16447g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f16448g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f16449h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f16450h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f16451i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public a f16452i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f16453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f16455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f16458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f16459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MotionEvent f16460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f16462s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f16463t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ValueAnimator f16464u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ValueAnimator f16465w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ValueAnimator f16466x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ValueAnimator f16467y;

    public interface a {
        void W3(float f10, float f11, float f12, float f13);
    }

    static {
        Rect rectP = C3290b.p(1);
        f16434j0 = rectP;
        int i10 = rectP.right;
        f16435k0 = (i10 / 3) + (((i10 * 8) / 720) * 2);
    }

    public MotionDetectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = 0.0f;
        this.f16441c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f16445f = 0.0f;
        this.f16447g = 0.0f;
        this.f16460q = null;
        this.f16462s = com.android.camera.data.data.v.f().width();
        this.f16463t = com.android.camera.data.data.v.f().height() + f16434j0.top;
        this.f16450h0 = false;
        this.f16438a = getResources().getDimensionPixelSize(R.dimen.cxg);
        this.b = getResources().getDimensionPixelSize(R.dimen.cxf);
        this.f16441c = getResources().getDimensionPixelSize(R.dimen.cxf);
        this.d = getResources().getDimensionPixelSize(R.dimen.cxf);
        this.e = getResources().getDimensionPixelSize(R.dimen.cxf);
        this.f16445f = getResources().getDimensionPixelSize(R.dimen.cxe);
        this.f16447g = getResources().getDimensionPixelSize(R.dimen.cxf);
        Paint paint = new Paint();
        this.f16449h = paint;
        paint.setColor(-1);
        this.f16449h.setAntiAlias(true);
        this.f16449h.setStrokeWidth(this.f16438a);
        this.f16449h.setAlpha(127);
        this.f16449h.setStyle(Paint.Style.STROKE);
        this.f16453j = new RectF();
        float f10 = C3290b.p(1).right;
        float f11 = (f10 / 720.0f) * 8.0f;
        float f12 = f10 / 3.0f;
        float f13 = r9.bottom / 3.0f;
        float f14 = (r9.top / 3.0f) * 2.0f;
        String[] strArrSplit = Z.a.i().l("pref_camera_motion_detection_range", (f12 - f11) + " " + ((f14 + f13) - f11) + " " + ((2.0f * f12) + f11) + " " + (f12 + f13 + f14 + f11)).split(" ");
        float[] fArr = new float[4];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            fArr[i10] = Float.parseFloat(strArrSplit[i10]);
        }
        Log.d("RunningUtil", "position[i]  = " + fArr[0] + "  " + fArr[1] + "  " + fArr[2] + "  " + fArr[3], new Object[0]);
        RectF rectF = new RectF(fArr[0], fArr[1], fArr[2], fArr[3]);
        this.f16453j.set(rectF);
        i(rectF);
        Paint paint2 = new Paint();
        this.f16451i = paint2;
        paint2.setColor(-1);
        this.f16451i.setAntiAlias(true);
        this.f16451i.setStrokeWidth(10.0f);
        this.f16451i.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    @JacocoForceIgnore
    public static void a(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    public static boolean f(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - f12) >= 30.0f && Math.abs(f11 - f13) >= 30.0f;
    }

    public static boolean g(float f10, float f11, float f12, float f13) {
        return f10 > f12 - 80.0f && f10 < f12 + 80.0f && f11 > f13 - 80.0f && f11 < f13 + 80.0f;
    }

    public static void i(@NonNull RectF rectF) {
        e0.q qVarF = Z.a.f();
        if (com.android.camera.data.data.j.M(qVarF.B(qVarF.f21573r))) {
            String str = String.format(Locale.ENGLISH, "[%f %f %f %f]", Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.bottom));
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_slow_motion_mode";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(str, "attr_motion_detection_rect_position");
            iVar.d();
        }
    }

    @JacocoForceIgnore
    public final float b(float f10, float f11, float f12) {
        return ((f11 <= 0.0f || (f10 < f12 && this.f16453j.top > 0.0f)) && (f11 >= 0.0f || this.f16453j.top > 0.0f)) ? Math.min(f10 + f11, f12) : f10;
    }

    @JacocoForceIgnore
    public final float c(float f10, float f11) {
        float f12 = this.f16462s;
        return ((f11 >= 0.0f || (f10 > 0.0f && this.f16453j.right < f12)) && (f11 <= 0.0f || this.f16453j.right < f12)) ? Math.max(f10 + f11, 0.0f) : f10;
    }

    @JacocoForceIgnore
    public final float d(float f10, float f11, float f12) {
        return ((f11 <= 0.0f || (f10 < f12 && this.f16453j.left > 0.0f)) && (f11 >= 0.0f || this.f16453j.left > 0.0f)) ? Math.min(f10 + f11, f12) : f10;
    }

    @JacocoForceIgnore
    public final float e(float f10, float f11) {
        float f12 = this.f16463t;
        return ((f11 >= 0.0f || (f10 > 0.0f && this.f16453j.bottom < f12)) && (f11 <= 0.0f || this.f16453j.bottom < f12)) ? Math.max(f10 + f11, 0.0f) : f10;
    }

    public final void h() {
        Handler handler = getHandler();
        if (handler == null || handler.getLooper().getThread() != Thread.currentThread()) {
            postInvalidate();
        } else {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawRect(this.f16453j, this.f16449h);
        RectF rectF = this.f16453j;
        canvas.drawCircle(rectF.left, rectF.top, this.b, this.f16451i);
        RectF rectF2 = this.f16453j;
        canvas.drawCircle(rectF2.left, rectF2.bottom, this.f16441c, this.f16451i);
        RectF rectF3 = this.f16453j;
        canvas.drawCircle(rectF3.right, rectF3.top, this.d, this.f16451i);
        RectF rectF4 = this.f16453j;
        canvas.drawCircle(rectF4.right, rectF4.bottom, this.e, this.f16451i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        if (((r2.bottom - r15) + r3) >= r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d1, code lost:
    
        if ((r5 - r2.top) >= r15) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x011f, code lost:
    
        if ((r6 - r2.top) >= r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0173, code lost:
    
        if (((r2.bottom - r5) + r3) >= r6) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        float f10;
        float fC;
        float fD;
        float fE;
        float fB;
        RectF rectF = this.f16453j;
        this.f16454k = motionEvent.getX();
        this.f16455l = motionEvent.getY();
        if (this.f16450h0 || this.f16449h.getAlpha() == 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16460q = motionEvent;
            c1.a();
            this.f16461r = g(rectF.left, rectF.top, this.f16454k, this.f16455l) ? 1 : g(rectF.left, rectF.bottom, this.f16454k, this.f16455l) ? 2 : g(rectF.right, rectF.top, this.f16454k, this.f16455l) ? 4 : g(rectF.right, rectF.bottom, this.f16454k, this.f16455l) ? 3 : rectF.contains(this.f16454k, this.f16455l) ? 5 : 0;
            float x2 = motionEvent.getX();
            this.f16458o = x2;
            this.f16456m = x2;
            float y10 = motionEvent.getY();
            this.f16459p = y10;
            this.f16457n = y10;
            int i10 = this.f16461r;
            if ((i10 != 5 && i10 != 1 && i10 != 2 && i10 != 4 && i10 != 3) || ((Boolean) e1.impl().map(new C0593m1(0)).orElse(Boolean.FALSE)).booleanValue()) {
                return false;
            }
            Log.d("MotionDetectionView", "onAnimationUpdate   mCurrentPosition = " + this.f16461r, new Object[0]);
            int i11 = this.f16461r;
            if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
                a(this.f16442c0);
                if (this.f16442c0 == null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16442c0 = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(200L);
                    this.f16442c0.setInterpolator(new Ui.j());
                    this.f16442c0.addUpdateListener(new W(this));
                }
                this.f16442c0.start();
            }
            int i12 = this.f16461r;
            if (i12 == 1) {
                a(this.f16464u);
                if (this.f16464u == null) {
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16464u = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.setDuration(200L);
                    this.f16464u.setInterpolator(new Ui.j());
                    this.f16464u.addUpdateListener(new Y(this));
                }
                this.f16464u.start();
            } else if (i12 == 2) {
                a(this.f16466x);
                if (this.f16466x == null) {
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16466x = valueAnimatorOfFloat3;
                    valueAnimatorOfFloat3.setDuration(200L);
                    this.f16466x.setInterpolator(new Ui.j());
                    this.f16466x.addUpdateListener(new Z(this));
                }
                this.f16466x.start();
            } else if (i12 == 3) {
                a(this.f16467y);
                if (this.f16467y == null) {
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16467y = valueAnimatorOfFloat4;
                    valueAnimatorOfFloat4.setDuration(200L);
                    this.f16467y.setInterpolator(new Ui.j());
                    this.f16467y.addUpdateListener(new C1570b0(this));
                }
                this.f16467y.start();
            } else if (i12 == 4) {
                a(this.f16465w);
                if (this.f16465w == null) {
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16465w = valueAnimatorOfFloat5;
                    valueAnimatorOfFloat5.setDuration(200L);
                    this.f16465w.setInterpolator(new Ui.j());
                    this.f16465w.addUpdateListener(new C1568a0(this));
                }
                this.f16465w.start();
            }
            return true;
        }
        if (action == 1) {
            int i13 = this.f16461r;
            if (i13 == 1 || i13 == 2 || i13 == 3 || i13 == 4) {
                a(this.f16443d0);
                if (this.f16443d0 == null) {
                    ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16443d0 = valueAnimatorOfFloat6;
                    valueAnimatorOfFloat6.setDuration(200L);
                    this.f16443d0.setInterpolator(new Ui.j());
                    this.f16443d0.addUpdateListener(new X(this));
                }
                this.f16443d0.start();
            }
            int i14 = this.f16461r;
            if (i14 == 1) {
                a(this.f16436V);
                if (this.f16436V == null) {
                    ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16436V = valueAnimatorOfFloat7;
                    valueAnimatorOfFloat7.setDuration(200L);
                    this.f16436V.setInterpolator(new Ui.j());
                    this.f16436V.addUpdateListener(new O(this));
                }
                this.f16436V.start();
            } else if (i14 == 2) {
                a(this.f16439a0);
                if (this.f16439a0 == null) {
                    ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16439a0 = valueAnimatorOfFloat8;
                    valueAnimatorOfFloat8.setDuration(200L);
                    this.f16439a0.setInterpolator(new Ui.j());
                    this.f16439a0.addUpdateListener(new P(this));
                }
                this.f16439a0.start();
            } else if (i14 == 3) {
                a(this.f16440b0);
                if (this.f16440b0 == null) {
                    ValueAnimator valueAnimatorOfFloat9 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16440b0 = valueAnimatorOfFloat9;
                    valueAnimatorOfFloat9.setDuration(200L);
                    this.f16440b0.setInterpolator(new Ui.j());
                    this.f16440b0.addUpdateListener(new S(this));
                }
                this.f16440b0.start();
            } else if (i14 == 4) {
                a(this.f16437W);
                if (this.f16437W == null) {
                    ValueAnimator valueAnimatorOfFloat10 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16437W = valueAnimatorOfFloat10;
                    valueAnimatorOfFloat10.setDuration(200L);
                    this.f16437W.setInterpolator(new Ui.j());
                    this.f16437W.addUpdateListener(new Q(this));
                }
                this.f16437W.start();
            }
            RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
            Z.a.i().q("pref_camera_motion_detection_range", rectF2.left + " " + rectF2.top + " " + rectF2.right + " " + rectF2.bottom);
            i(rectF2);
            this.f16452i0.W3(rectF.left, rectF.top, rectF.right, rectF.bottom);
            if (Math.abs(motionEvent.getY() - this.f16459p) + Math.abs(motionEvent.getX() - this.f16458o) < 5.0f && (getContext() instanceof ActivityBase) && (motionEvent2 = this.f16460q) != null) {
                motionEvent2.setAction(0);
                w0.b((ActivityBase) getContext()).d(this.f16460q);
                this.f16460q.setAction(1);
                w0.b((ActivityBase) getContext()).d(this.f16460q);
            }
        } else if (action == 2) {
            float f11 = this.f16454k - this.f16456m;
            float f12 = this.f16455l - this.f16457n;
            int i15 = this.f16461r;
            float fMax = Math.max(Math.abs(f11), Math.abs(f12));
            float f13 = this.f16463t;
            float f14 = this.f16462s;
            int i16 = f16435k0;
            if (i15 == 1) {
                if (fMax == Math.abs(f11)) {
                    float f15 = rectF.top;
                    if (f15 + f11 >= 0.0f) {
                        float f16 = rectF.left;
                        if (f16 + f11 >= 0.0f) {
                            float f17 = (rectF.right - f16) + f11;
                            float f18 = i16;
                            if (f17 >= f18) {
                            }
                        }
                    }
                }
                if (fMax == Math.abs(f12)) {
                    float f19 = rectF.top + f12;
                    if (f19 >= 0.0f) {
                        float f20 = rectF.left + f12;
                        if (f20 >= 0.0f) {
                            float f21 = rectF.right - f20;
                            float f22 = i16;
                            if (f21 < f22 || rectF.bottom - f19 < f22) {
                            }
                        }
                    }
                }
                f10 = 0.0f;
            } else if (i15 == 2) {
                if (fMax == Math.abs(f11)) {
                    float f23 = rectF.left;
                    if (f23 + f11 >= 0.0f) {
                        float f24 = rectF.bottom - f11;
                        if (f24 <= f13) {
                            float f25 = (rectF.right - f23) - f11;
                            float f26 = i16;
                            if (f25 >= f26) {
                            }
                        }
                    }
                }
                if (fMax == Math.abs(f12)) {
                    float f27 = rectF.left;
                    if (f27 - f12 >= 0.0f) {
                        float f28 = rectF.bottom + f12;
                        if (f28 <= f13) {
                            float f29 = (rectF.right - f27) + f12;
                            float f30 = i16;
                            if (f29 < f30 || f28 - rectF.top < f30) {
                            }
                        }
                    }
                }
                f10 = 0.0f;
            } else if (i15 != 3) {
                if (i15 == 4) {
                    if (fMax == Math.abs(f11)) {
                        float f31 = rectF.right + f11;
                        if (f31 <= f14) {
                            float f32 = rectF.top;
                            if (f32 - f11 >= 0.0f) {
                                float f33 = i16;
                                if (f31 - rectF.left >= f33) {
                                }
                            }
                        }
                    }
                    if (fMax == Math.abs(f12)) {
                        float f34 = rectF.right - f12;
                        if (f34 <= f14) {
                            float f35 = rectF.top;
                            if (f35 + f12 >= 0.0f) {
                                float f36 = i16;
                                if (f34 - rectF.left >= f36 && (rectF.bottom - f35) - f12 >= f36) {
                                    f10 = f12;
                                }
                            }
                        }
                    }
                }
                f10 = 0.0f;
            } else {
                if (fMax == Math.abs(f11)) {
                    float f37 = rectF.bottom + f11;
                    if (f37 <= f13) {
                        float f38 = rectF.right + f11;
                        if (f38 <= f14) {
                            float f39 = i16;
                            if (f38 - rectF.left >= f39) {
                            }
                        }
                    }
                }
                if (fMax == Math.abs(f12)) {
                    float f40 = rectF.bottom + f11;
                    if (f40 <= f13) {
                        float f41 = rectF.right + f11;
                        if (f41 <= f14) {
                            float f42 = i16;
                            if (f41 - rectF.left < f42 || f40 - rectF.top < f42) {
                            }
                        }
                    }
                }
                f10 = 0.0f;
            }
            this.f16456m = this.f16454k;
            this.f16457n = this.f16455l;
            float fC2 = rectF.left;
            float fE2 = rectF.top;
            float fD2 = rectF.right;
            float fB2 = rectF.bottom;
            int i17 = this.f16461r;
            Rect rect = f16434j0;
            if (i17 == 1) {
                float fC3 = c(fC2, f10);
                float fE3 = e(rectF.top, f10);
                float f43 = fB2 - fE3;
                float f44 = i16;
                if (f43 >= f44) {
                    float f45 = fD2 - fC3;
                    if (f45 >= f44 && fE3 > rect.top && Math.abs(f43 - f45) <= 0.1f && f(fC3, fE3, rect.left, rect.top)) {
                        rectF.set(fC3, fE3, fD2, fB2);
                    }
                }
                h();
            } else if (i17 == 2) {
                if (f10 == f11) {
                    fC2 = c(fC2, f10);
                    fB2 = b(rectF.bottom, 0.0f - f10, f13);
                } else if (f10 == f12) {
                    fC2 = c(fC2, 0.0f - f10);
                    fB2 = b(rectF.bottom, f10, f13);
                }
                float f46 = fB2 - fE2;
                float f47 = i16;
                if (f46 >= f47) {
                    float f48 = fD2 - fC2;
                    if (f48 >= f47 && Math.abs(f46 - f48) <= 0.1f && f(fC2, fB2, rect.left, rect.bottom)) {
                        rectF.set(fC2, fE2, fD2, fB2);
                    }
                }
                h();
            } else if (i17 == 3) {
                float fD3 = d(fD2, f10, f14);
                float fB3 = b(rectF.bottom, f10, f13);
                float f49 = fB3 - fE2;
                float f50 = i16;
                if (f49 >= f50) {
                    float f51 = fD3 - fC2;
                    if (f51 >= f50 && Math.abs(f49 - f51) <= 0.1f && f(fD3, fB3, rect.right, rect.bottom)) {
                        rectF.set(fC2, fE2, fD3, fB3);
                    }
                }
                h();
            } else if (i17 == 4) {
                if (f10 == f11) {
                    fD2 = d(fD2, f10, f14);
                    fE2 = e(rectF.top, 0.0f - f10);
                } else if (f10 == f12) {
                    fD2 = d(fD2, 0.0f - f10, f14);
                    fE2 = e(rectF.top, f10);
                }
                float f52 = fB2 - fE2;
                float f53 = i16;
                if (f52 >= f53) {
                    float f54 = fD2 - fC2;
                    if (f54 >= f53 && fE2 > rect.top && Math.abs(f52 - f54) <= 0.1f && f(fD2, fE2, rect.right, rect.top)) {
                        rectF.set(fC2, fE2, fD2, fB2);
                    }
                }
                h();
            } else if (i17 == 5) {
                if (fC2 + f11 <= 30.0f || fD2 + f11 >= f14 - 30.0f) {
                    fC = c(fC2, 0.0f);
                    fD = d(rectF.right, 0.0f, f14);
                } else {
                    fC = c(fC2, f11);
                    fD = d(rectF.right, f11, f14);
                }
                float f55 = rectF.top;
                if (f55 + f12 <= rect.top + 30 || rectF.bottom + f12 >= rect.bottom - 30) {
                    fE = e(f55, 0.0f);
                    fB = b(rectF.bottom, 0.0f, f13);
                } else {
                    fE = e(f55, f12);
                    fB = b(rectF.bottom, f12, f13);
                }
                if (fE > C3290b.p(1).top && fB < C3290b.p(1).bottom + C3290b.p(1).top && Math.abs((fD - fC) - (rectF.right - rectF.left)) <= 0.001d && Math.abs((fB - fE) - (rectF.bottom - rectF.top)) <= 0.001d) {
                    rectF.set(fC, fE, fD, fB);
                }
                h();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setMotionDetectionRectListener(a aVar) {
        this.f16452i0 = aVar;
    }
}
