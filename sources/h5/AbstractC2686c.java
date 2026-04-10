package h5;

import A.C0542c0;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import com.google.android.material.color.utilities.Contrast;
import l5.r;

/* JADX INFO: renamed from: h5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2686c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f22337A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f22338B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public float f22339C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public float f22340D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public float f22341E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f22342F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public float f22343G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f22344H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f22345a;
    public boolean b;
    public int e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f22348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f22354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @ColorInt
    public int f22355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f22357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f22358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f22359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f22360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f22361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f22362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f22364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f22365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f22366y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f22367z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22346c = true;
    public boolean d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f22347f = new Paint();

    public AbstractC2686c(Context context) {
        c(context);
    }

    public abstract void a(Canvas canvas);

    public final void b(Canvas canvas) {
        if (this.e == 8) {
            return;
        }
        a(canvas);
    }

    public abstract void c(Context context);

    public void d() {
        this.f22345a = 0.0f;
        this.f22346c = true;
        this.b = false;
        this.d = true;
    }

    public void e(int i10) {
        this.f22356o = i10;
        this.f22347f.setAlpha(i10);
    }

    public void f(int i10) {
        this.f22355n = i10;
        this.f22347f.setColor(i10);
    }

    public void g(float f10, float f11, float f12) {
        this.f22366y = f10;
        this.f22341E = f10;
        this.f22338B = f10;
        this.f22367z = f11;
        this.f22342F = f11;
        this.f22339C = f11;
        this.f22337A = f12;
        this.f22343G = f12;
        this.f22340D = f12;
        this.f22352k = f10;
        this.f22353l = f11;
    }

    public void h() {
        this.f22354m = this.f22358q;
        int i10 = this.f22359r;
        this.f22355n = i10;
        this.f22356o = this.f22360s;
        this.f22357p = this.f22361t;
        this.f22366y = this.f22338B;
        this.f22367z = this.f22339C;
        this.f22337A = this.f22340D;
        Paint paint = this.f22347f;
        paint.setColor(i10);
        paint.setAlpha(this.f22356o);
        paint.setStrokeWidth(this.f22357p);
        this.f22362u = this.f22354m;
        this.f22363v = this.f22355n;
        this.f22364w = this.f22356o;
        this.f22365x = this.f22357p;
        this.f22341E = this.f22366y;
        this.f22342F = this.f22367z;
        this.f22343G = this.f22337A;
    }

    public void i(int i10) {
        this.f22360s = i10;
        this.f22364w = this.f22356o;
    }

    public final void j(int i10) {
        this.f22359r = i10;
        this.f22363v = this.f22355n;
    }

    public final void k(float f10) {
        this.f22361t = f10;
        this.f22365x = this.f22357p;
    }

    public final void l(float f10, float f11, @ColorInt int i10, int i11) {
        this.f22348g = f10;
        this.f22349h = f11;
        this.f22350i = i11;
        this.f22351j = i10;
        this.f22358q = f10;
        this.f22359r = i10;
        this.f22360s = i11;
        this.f22361t = f11;
        float f12 = this.f22354m;
        this.f22362u = f12;
        this.f22363v = this.f22355n;
        int i12 = this.f22356o;
        this.f22364w = i12;
        this.f22365x = this.f22357p;
        if (f10 != f12) {
            if (i11 == 0 && i12 > 0) {
                this.f22364w = 5;
                this.f22356o = 5;
            }
            if (this instanceof r) {
                this.f22363v = i10;
            }
        }
    }

    public AbstractC2686c m(float f10) {
        this.f22358q = f10;
        this.f22362u = this.f22354m;
        return this;
    }

    public void n(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        float f11 = this.f22338B;
        float f12 = this.f22341E;
        float f13 = this.f22339C;
        float f14 = this.f22342F;
        float f15 = this.f22340D;
        float f16 = this.f22343G;
        this.f22366y = ((f11 - f12) * f10) + f12;
        this.f22367z = ((f13 - f14) * f10) + f14;
        this.f22337A = ((f15 - f16) * f10) + f16;
        float f17 = this.f22358q;
        float f18 = this.f22362u;
        this.f22354m = C0542c0.d(f17, f18, f10, f18);
        float f19 = this.f22361t;
        float f20 = this.f22365x;
        float fD = C0542c0.d(f19, f20, f10, f20);
        this.f22357p = fD;
        Paint paint = this.f22347f;
        paint.setStrokeWidth(fD);
        if (this.f22355n != this.f22359r) {
            int iIntValue = ((Integer) new ArgbEvaluator().evaluate(f10, Integer.valueOf(this.f22363v), Integer.valueOf(this.f22359r))).intValue();
            this.f22355n = iIntValue;
            paint.setColor(iIntValue);
        }
        if (this.f22356o != this.f22360s) {
            this.f22356o = Math.round(((r2 - r0) * f10) + this.f22364w);
        }
        paint.setAlpha(this.f22356o);
        if (f10 == 1.0f) {
            h();
        }
    }
}
