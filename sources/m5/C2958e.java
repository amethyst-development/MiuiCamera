package m5;

import A.C0542c0;
import A.M2;
import Ui.g;
import Xb.x;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ZoomView;
import s0.C3290b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: m5.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class C2958e extends Drawable implements Animatable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float[] f24083r = {0.2f, 0.3f, 0.6f, 1.1f, 1.8f, 1.9f, 2.0f, 2.5f, 4.0f};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float[] f24084s = {0.6f, 1.0f, 3.0f, 6.0f, 9.0f, 10.0f, 12.0f, 14.0f, 15.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x.a f24085a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f24086c;
    public ValueAnimator d;
    public ValueAnimator e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f24087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2955b f24088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f24089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f24090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f24091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f24092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f24093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f24094m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f24095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f24096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f24097p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f24098q;

    /* JADX INFO: renamed from: m5.e$a */
    public class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f24099a;

        public a(boolean z4) {
            this.f24099a = z4;
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2958e c2958e = C2958e.this;
            C2955b c2955b = c2958e.f24088g;
            if (c2955b.f24067Z == 5) {
                if (this.f24099a) {
                    c2955b.o(interpolation);
                }
                boolean zU = C3290b.U();
                Point point = c2955b.f24065X;
                Point point2 = c2955b.f24066Y;
                Point point3 = c2955b.f24060S;
                Rect rect = c2955b.f24061T;
                if (zU) {
                    point3.y = (int) ((point.y * interpolation) + ((1.0f - interpolation) * point2.y));
                    rect.set(0, Math.round(r9 - c2955b.f24077j0) - 1, c2955b.f24072e0, Math.round(point3.y + c2955b.f24077j0) + 1);
                } else {
                    point3.x = (int) ((point.x * interpolation) + ((1.0f - interpolation) * point2.x));
                    rect.set(Math.round(r9 - c2955b.f24077j0) - 1, 0, Math.round(point3.x + c2955b.f24077j0) + 1, c2955b.f24070c0);
                }
                if (interpolation >= 1.0f) {
                    c2955b.f24067Z = 0;
                }
            }
            c2958e.invalidateSelf();
            if (f10 == 0.0f && c2958e.f24096o) {
                c2958e.e(c2958e.f24097p, c2958e.f24098q, false);
            }
            c2958e.f24096o = false;
            return interpolation;
        }
    }

    @JacocoForceIgnore
    public static void a(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    public final void b() {
        this.b = 0.0f;
        this.f24086c = 1.0f;
        a(this.d);
        a(this.e);
        a(this.f24087f);
        C2955b c2955b = this.f24088g;
        if (c2955b != null) {
            c2955b.f24057P.setAlpha(255);
            c2955b.f24057P.setShadowLayer(c2955b.f24051I, 0.0f, 0.0f, c2955b.f24052J);
            c2955b.f24075h0 = c2955b.f24076i0;
            c2955b.f24067Z = 0;
            boolean zU = C3290b.U();
            Point point = c2955b.f24060S;
            Rect rect = c2955b.f24061T;
            if (zU) {
                point.y = c2955b.f24070c0 / 2;
                rect.set(0, Math.round(r1 - c2955b.f24077j0) - 1, c2955b.f24072e0, Math.round(point.y + c2955b.f24077j0) + 1);
            } else {
                point.x = c2955b.f24072e0 / 2;
                rect.set(Math.round(r1 - c2955b.f24077j0) - 1, 0, Math.round(point.x + c2955b.f24077j0) + 1, c2955b.f24070c0);
            }
        }
    }

    @JacocoForceIgnore
    public final void c(ZoomView.b bVar, boolean z4) {
        this.f24094m = 0.0f;
        if (z4) {
            a(this.e);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.e = valueAnimatorOfFloat;
            C0542c0.p(valueAnimatorOfFloat);
            this.e.setDuration(200L);
            this.e.addUpdateListener(new C2956c(this));
            this.e.start();
        }
        a(this.d);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setRepeatCount(-1);
        this.d.addUpdateListener(new C2957d(this, bVar));
        M2.i(this.d);
        this.d.start();
    }

    @JacocoForceIgnore
    public final void d(boolean z4) {
        a(this.d);
        a(this.e);
        a(this.f24087f);
        C2955b c2955b = this.f24088g;
        c2955b.f24067Z = 5;
        boolean zU = C3290b.U();
        Point point = c2955b.f24060S;
        Point point2 = c2955b.f24066Y;
        if (zU) {
            point2.y = point.y;
        } else {
            point2.x = point.x;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f24087f = valueAnimatorOfFloat;
        C0542c0.p(valueAnimatorOfFloat);
        this.f24087f.setDuration(400L);
        this.f24087f.setInterpolator(new a(z4));
        this.b = 0.0f;
        this.f24087f.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        canvas.save();
        this.f24088g.b(canvas);
        canvas.restore();
    }

    public final void e(float f10, float f11, boolean z4) {
        this.f24096o = z4;
        if (z4) {
            this.f24097p = f10;
            this.f24098q = f11;
        } else {
            this.f24089h = f10;
            this.f24090i = f11;
        }
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final boolean isRunning() {
        ValueAnimator valueAnimator = this.d;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final void start() {
    }

    @Override // android.graphics.drawable.Animatable
    @JacocoForceIgnore
    public final void stop() {
    }
}
