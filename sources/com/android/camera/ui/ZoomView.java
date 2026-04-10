package com.android.camera.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import m5.C2955b;
import m5.C2958e;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class ZoomView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16776a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2958e f16777c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f16778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f16779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Point f16781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f16783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f16785m;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CharSequence f16786a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(CharSequence charSequence) {
            this.f16786a = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ZoomView.this.setAnnounceForAccessibility(this.f16786a);
        }
    }

    public interface b {
        void D(float f10);

        void L4();

        void a1();

        void y7();
    }

    public ZoomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16784l = false;
        this.f16785m = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void setAnnounceForAccessibility(CharSequence charSequence) {
        super.announceForAccessibility(charSequence);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final void announceForAccessibility(CharSequence charSequence) {
        Runnable runnable = this.b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(charSequence);
        this.b = aVar;
        postDelayed(aVar, 500L);
    }

    public final void b() {
        if (this.d) {
            return;
        }
        setLayerType(1, null);
        this.d = true;
        this.f16777c.e(this.f16778f, this.f16779g, false);
        this.f16781i = new Point();
        c();
    }

    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f16785m;
        if (j10 == 0 || jCurrentTimeMillis - j10 >= 16) {
            this.f16785m = jCurrentTimeMillis;
            invalidate();
        }
    }

    public final void d(float f10, boolean z4) {
        C2958e c2958e = this.f16777c;
        if (c2958e != null) {
            c2958e.f24086c = f10;
            C2955b c2955b = c2958e.f24088g;
            c2955b.getClass();
            StringBuilder sb2 = new StringBuilder();
            float fZ = Ag.a.z(f10);
            int i10 = (int) fZ;
            if (((int) ((10.0f * fZ) - (i10 * 10))) == 0) {
                sb2.append(i10);
            } else {
                sb2.append(fZ);
            }
            sb2.append("X");
            c2955b.f24064W = sb2.toString();
            int iA = Y.d.f10231c.a(R.color.white, true);
            c2955b.f24063V = iA;
            c2955b.f24056O.setColor(iA);
            if (z4) {
                invalidate();
            } else {
                c();
            }
        }
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.b;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C2958e c2958e;
        if (this.f16776a && this.d && (c2958e = this.f16777c) != null) {
            c2958e.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        float f10;
        float f11;
        if (!this.f16776a || !this.d || this.f16777c == null || this.f16783k == null) {
            return false;
        }
        this.f16781i.set((int) motionEvent.getX(), (int) motionEvent.getY());
        if (motionEvent.getActionMasked() == 0) {
            C2958e c2958e = this.f16777c;
            Point point = this.f16781i;
            if (!c2958e.f24088g.f24061T.contains(point.x, point.y)) {
                return false;
            }
            this.f16777c.c(this.f16783k, true);
            this.f16780h = true;
            this.f16783k.a1();
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16782j = (int) (this.e ? motionEvent.getY() : motionEvent.getX());
            this.f16783k.L4();
        } else if (action == 1) {
            this.f16782j = 0;
            this.f16783k.y7();
            if (!this.f16780h) {
                return false;
            }
            this.f16780h = false;
            this.f16777c.d(true);
        } else if (action != 2) {
            if (action == 3) {
            }
        } else {
            if (!this.f16780h) {
                return false;
            }
            C2958e c2958e2 = this.f16777c;
            Point point2 = this.f16781i;
            int i10 = this.f16782j;
            ValueAnimator valueAnimator = c2958e2.d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                boolean z7 = c2958e2.f24092k;
                int i11 = z7 ? point2.y : point2.x;
                if (z7) {
                    float f12 = c2958e2.f24086c;
                    if (f12 == c2958e2.f24090i) {
                        float f13 = c2958e2.f24094m;
                        z4 = f13 == 0.0f || f13 - ((float) i11) > 0.0f;
                    } else {
                        if (f12 == c2958e2.f24089h) {
                            float f14 = c2958e2.f24094m;
                            if (f14 == 0.0f || f14 - i11 < 0.0f) {
                            }
                        }
                    }
                } else {
                    float f15 = c2958e2.f24086c;
                    if (f15 == c2958e2.f24090i) {
                        boolean z10 = c2958e2.f24095n;
                        if (!z10) {
                            float f16 = c2958e2.f24094m;
                            if (f16 != 0.0f && i11 - f16 <= 0.0f) {
                                if (z10) {
                                    float f17 = c2958e2.f24094m;
                                    if (f17 == 0.0f || i11 - f17 < 0.0f) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (f15 == c2958e2.f24089h) {
                            boolean z11 = c2958e2.f24095n;
                            if (!z11) {
                                float f18 = c2958e2.f24094m;
                                if (f18 != 0.0f && i11 - f18 >= 0.0f) {
                                    if (z11) {
                                        float f19 = c2958e2.f24094m;
                                        if (f19 == 0.0f || i11 - f19 > 0.0f) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                c2958e2.f24094m = z7 ? point2.y : point2.x;
                C2955b c2955b = c2958e2.f24088g;
                if (!z4) {
                    float f20 = i10;
                    c2955b.getClass();
                    boolean zU = C3290b.U();
                    Point point3 = c2955b.f24058Q;
                    if (zU) {
                        if (f20 == 0.0f) {
                            f10 = (i11 - point3.y) - c2955b.f24076i0;
                            f11 = c2955b.f24074g0;
                            f20 = f11 / 2.0f;
                        }
                        f10 = i11;
                    } else {
                        if (f20 == 0.0f) {
                            f10 = (i11 - point3.x) - c2955b.f24076i0;
                            f11 = c2955b.f24074g0;
                            f20 = f11 / 2.0f;
                        }
                        f10 = i11;
                    }
                    c2958e2.b = ((f10 - f20) / c2955b.f24074g0) * 0.1f * (c2958e2.f24095n ? -1 : 1);
                }
                float f21 = i10;
                c2955b.f24067Z = 1;
                boolean zU2 = C3290b.U();
                Point point4 = c2955b.f24065X;
                Point point5 = c2955b.f24059R;
                Point point6 = c2955b.f24058Q;
                Point point7 = c2955b.f24060S;
                Rect rect = c2955b.f24061T;
                if (zU2) {
                    if (f21 == 0.0f) {
                        point7.y = MathUtils.clamp(point2.y, point6.y, point5.y);
                    } else {
                        point7.y = MathUtils.clamp((int) (point2.y + (point4.y - f21)), point6.y, point5.y);
                    }
                    rect.set(0, Math.round(point7.y - c2955b.f24077j0) - 1, c2955b.f24072e0, Math.round(point7.y + c2955b.f24077j0) + 1);
                } else {
                    if (f21 == 0.0f) {
                        point7.x = MathUtils.clamp(point2.x, point6.x, point5.x);
                    } else {
                        point7.x = MathUtils.clamp((int) (point2.x + (point4.x - f21)), point6.x, point5.x);
                    }
                    rect.set(Math.round(point7.x - c2955b.f24077j0) - 1, 0, Math.round(point7.x + c2955b.f24077j0) + 1, c2955b.f24070c0);
                }
                c2958e2.invalidateSelf();
            }
        }
        return true;
    }

    public void setOrientation(int i10) {
        C2958e c2958e = this.f16777c;
        if (c2958e == null || i10 == c2958e.f24093l) {
            return;
        }
        c2958e.f24088g.f24079l0 = i10;
        c2958e.f24093l = i10;
        c2958e.invalidateSelf();
    }

    public void setZoomValueChangeListener(b bVar) {
        this.f16783k = bVar;
    }
}
