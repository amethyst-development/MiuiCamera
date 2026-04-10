package ki;

import android.content.Context;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Locale;
import ji.AbstractC2822b;
import ji.C2821a;
import ji.C2823c;
import ji.f;
import ji.g;
import ki.d;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f f23378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C2823c f23379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0331b f23380r;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23381a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f23382c;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(int i10, int i11, int i12) {
            this.f23381a = i10;
            this.b = i11;
            this.f23382c = i12;
        }
    }

    /* JADX INFO: renamed from: ki.b$b, reason: collision with other inner class name */
    public static class C0331b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2822b<?> f23383a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23384c;
        public final int d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f23386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f23387h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f23388i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f23389j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final a f23390k = new a();

        /* JADX INFO: renamed from: ki.b$b$a */
        public class a implements AbstractC2822b.d {
            public a() {
            }

            @Override // ji.AbstractC2822b.d
            public final void a(AbstractC2822b abstractC2822b, float f10, float f11) {
                C0331b c0331b = C0331b.this;
                c0331b.e = f11;
                c0331b.f23385f = c0331b.b + ((int) f10);
                Object[] objArr = {abstractC2822b.getClass().getSimpleName(), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(c0331b.f23387h), Float.valueOf(c0331b.f23388i)};
                if (c.b) {
                    Log.v("OverScroll", String.format(Locale.US, "%s updating value(%f), velocity(%f), min(%f), max(%f)", objArr));
                }
            }
        }

        public C0331b(AbstractC2822b<?> abstractC2822b, int i10, float f10) {
            this.f23383a = abstractC2822b;
            abstractC2822b.c(-3.4028235E38f);
            abstractC2822b.b(Float.MAX_VALUE);
            this.b = i10;
            this.e = f10;
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            if (i10 > 0) {
                i12 = Integer.MIN_VALUE + i10;
            } else if (i10 < 0) {
                i11 = Integer.MAX_VALUE + i10;
            }
            this.f23384c = i12;
            this.d = i11;
            abstractC2822b.b = 0.0f;
            abstractC2822b.f23091c = true;
            abstractC2822b.e(f10);
        }

        public final void a(int i10) {
            int i11 = this.d;
            if (i10 > i11) {
                i10 = i11;
            }
            float fMax = Math.max(i10 - this.b, 0);
            this.f23383a.b(fMax);
            this.f23388i = fMax;
        }

        public final void b(int i10) {
            int i11 = this.f23384c;
            if (i10 < i11) {
                i10 = i11;
            }
            float fMin = Math.min(i10 - this.b, 0);
            this.f23383a.c(fMin);
            this.f23387h = fMin;
        }

        public final void c() {
            AbstractC2822b<?> abstractC2822b = this.f23383a;
            if (abstractC2822b.e) {
                throw new UnsupportedOperationException("Error: Update listeners must be added beforethe miuix.animation.");
            }
            ArrayList<AbstractC2822b.d> arrayList = abstractC2822b.f23097k;
            a aVar = this.f23390k;
            if (!arrayList.contains(aVar)) {
                arrayList.add(aVar);
            }
            if (!C2821a.a().b().c()) {
                throw new AndroidRuntimeException("Animations may only be started on the main thread");
            }
            boolean z4 = abstractC2822b.e;
            if (!z4 && !z4) {
                abstractC2822b.e = true;
                if (!abstractC2822b.f23091c) {
                    abstractC2822b.b = abstractC2822b.d.f23098a.f23104a;
                }
                float f10 = abstractC2822b.b;
                if (f10 > abstractC2822b.f23092f || f10 < abstractC2822b.f23093g) {
                    throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                }
            }
            this.f23389j = 0L;
        }
    }

    public b(Context context) {
        ViewConfiguration.getScrollFriction();
        this.f23401h = 0;
        this.f23400g = true;
        float f10 = context.getResources().getDisplayMetrics().density;
        ji.d dVar = new ji.d();
        dVar.f23104a = 0.0f;
        f fVar = new f(dVar);
        fVar.f23106l = null;
        fVar.f23107m = Float.MAX_VALUE;
        this.f23378p = fVar;
        fVar.f23106l = new g();
        fVar.f23095i = 0.5f;
        g gVar = fVar.f23106l;
        gVar.b = 0.97f;
        gVar.f23109c = false;
        gVar.a(130.5f);
        fVar.f23106l.getClass();
        C2823c c2823c = new C2823c(dVar, this);
        this.f23379q = c2823c;
        c2823c.f23095i = 0.5f;
        c2823c.f23100l.b = 0.375f * 62.5f;
        C2823c.a aVar = c2823c.f23100l;
        aVar.f23102a = -2.0f;
        aVar.d = 1.0d - Math.pow(2.718281828459045d, -2.0f);
    }

    public final boolean c() {
        a aVar;
        C0331b c0331b = this.f23380r;
        if (c0331b == null || (aVar = c0331b.f23386g) == null) {
            return false;
        }
        float f10 = c0331b.f23385f;
        float f11 = c0331b.e;
        Float fValueOf = Float.valueOf(f10);
        Float fValueOf2 = Float.valueOf(f11);
        int i10 = aVar.f23381a;
        Integer numValueOf = Integer.valueOf(i10);
        int i11 = aVar.b;
        c.b("fling finished: value(%f), velocity(%f), scroller boundary(%d, %d)", fValueOf, fValueOf2, numValueOf, Integer.valueOf(i11));
        b bVar = b.this;
        C2823c c2823c = bVar.f23379q;
        C0331b c0331b2 = bVar.f23380r;
        c2823c.b = c0331b2.f23385f;
        c2823c.f23091c = true;
        c2823c.f23090a = c0331b2.e;
        float fG = c2823c.g();
        if (((int) f10) == 0 || (fG <= i11 && fG >= i10)) {
            c.a("fling finished, no more work.");
            return false;
        }
        c.a("fling destination beyound boundary, start spring");
        bVar.h();
        bVar.e(2, (int) bVar.b, (int) bVar.f23398c, aVar.f23382c, (float) bVar.d);
        c.a("checking have more work when finish");
        k();
        return true;
    }

    public final void d(int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int iLog;
        C2823c c2823c = this.f23379q;
        c2823c.b = 0.0f;
        c2823c.f23091c = true;
        float f10 = i11;
        c2823c.f23090a = f10;
        long jG = ((long) i10) + ((long) c2823c.g());
        long j10 = i13;
        C2823c.a aVar = c2823c.f23100l;
        if (jG > j10) {
            float f11 = (i13 - i10) - c2823c.b;
            float f12 = c2823c.f23090a;
            float f13 = aVar.f23102a;
            iLog = (int) ((Math.log((((f12 / f13) + f11) * f13) / f12) * 1000.0d) / ((double) aVar.f23102a));
            i15 = i13;
        } else if (jG < i12) {
            float f14 = (i12 - i10) - c2823c.b;
            float f15 = c2823c.f23090a;
            float f16 = aVar.f23102a;
            iLog = (int) ((Math.log((((f15 / f16) + f14) * f16) / f15) * 1000.0d) / ((double) aVar.f23102a));
            i15 = i12;
        } else {
            i15 = (int) jG;
            iLog = (int) ((Math.log((Math.signum(c2823c.f23090a) * aVar.b) / c2823c.f23090a) * 1000.0d) / ((double) aVar.f23102a));
        }
        this.f23400g = false;
        this.d = f10;
        this.e = Ui.a.a();
        double d = i10;
        this.b = d;
        this.f23397a = d;
        this.f23399f = iLog;
        this.f23398c = i15;
        this.f23401h = 0;
        int iMin = Math.min(i12, i10);
        int iMax = Math.max(i13, i10);
        C0331b c0331b = new C0331b(c2823c, i10, f10);
        this.f23380r = c0331b;
        c0331b.f23386g = new a(i12, i13, i14);
        c0331b.b(iMin);
        this.f23380r.a(iMax);
        this.f23380r.c();
    }

    public final void e(int i10, int i11, int i12, int i13, float f10) {
        if (f10 > 8000.0f) {
            c.b("%f is too fast for spring, slow down", Float.valueOf(f10));
            f10 = 8000.0f;
        }
        this.f23400g = false;
        this.d = f10;
        this.e = Ui.a.a();
        double d = i11;
        this.b = d;
        this.f23397a = d;
        this.f23399f = Integer.MAX_VALUE;
        this.f23398c = i12;
        this.f23401h = i10;
        f fVar = this.f23378p;
        C0331b c0331b = new C0331b(fVar, i11, f10);
        this.f23380r = c0331b;
        fVar.f23106l.f23111g = i12 - c0331b.b;
        if (i13 != 0) {
            if (f10 < 0.0f) {
                c0331b.b(i12 - i13);
                this.f23380r.a(Math.max(i12, i11));
            } else {
                c0331b.b(Math.min(i12, i11));
                this.f23380r.a(i12 + i13);
            }
        }
        this.f23380r.c();
    }

    public final void f() {
        c.a("finish scroller");
        this.b = (int) this.f23398c;
        this.f23400g = true;
        h();
    }

    public final void g(int i10, int i11, int i12, int i13, int i14) {
        c.b("FLING: start(%d) velocity(%d) boundary(%d, %d) over(%d)", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
        h();
        if (i11 == 0) {
            double d = i10;
            this.b = d;
            this.f23397a = d;
            this.f23398c = d;
            this.f23399f = 0;
            this.f23400g = true;
            return;
        }
        double dAbs = Math.abs(i11);
        f fVar = this.f23378p;
        if (dAbs <= 5000.0d) {
            fVar.f23106l.a(246.7f);
        } else {
            fVar.f23106l.a(130.5f);
        }
        if (i10 > i13 || i10 < i12) {
            j(i10, i12, i13, i11, i14);
        } else {
            d(i10, i11, i12, i13, i14);
        }
    }

    public final void h() {
        if (this.f23380r != null) {
            c.b("resetting current handler: state(%d), anim(%s), value(%d), velocity(%f)", Integer.valueOf(this.f23401h), this.f23380r.f23383a.getClass().getSimpleName(), Integer.valueOf(this.f23380r.f23385f), Float.valueOf(this.f23380r.e));
            C0331b c0331b = this.f23380r;
            c0331b.f23389j = 0L;
            AbstractC2822b<?> abstractC2822b = c0331b.f23383a;
            abstractC2822b.getClass();
            if (!C2821a.a().b().c()) {
                throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
            }
            if (abstractC2822b.e) {
                abstractC2822b.a(true);
            }
            C0331b.a aVar = c0331b.f23390k;
            ArrayList<AbstractC2822b.d> arrayList = abstractC2822b.f23097k;
            int iIndexOf = arrayList.indexOf(aVar);
            if (iIndexOf >= 0) {
                arrayList.set(iIndexOf, null);
            }
            this.f23380r = null;
        }
    }

    public final boolean i(int i10, int i11, int i12) {
        c.b("SPRING_BACK start(%d) boundary(%d, %d)", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
        if (this.f23380r != null) {
            h();
        }
        if (i10 < i11) {
            e(1, i10, i11, 0, 0.0f);
        } else if (i10 > i12) {
            e(1, i10, i12, 0, 0.0f);
        } else {
            double d = i10;
            this.b = d;
            this.f23397a = d;
            this.f23398c = d;
            this.f23399f = 0;
            this.f23400g = true;
        }
        return !this.f23400g;
    }

    public final void j(int i10, int i11, int i12, int i13, int i14) {
        c.b("startAfterEdge: start(%d) velocity(%d) boundary(%d, %d) over(%d)", Integer.valueOf(i10), Integer.valueOf(i13), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i14));
        if (i10 > i11 && i10 < i12) {
            this.f23400g = true;
            return;
        }
        boolean z4 = i10 > i12;
        int i15 = z4 ? i12 : i11;
        int i16 = i10 - i15;
        if (i13 != 0 && Integer.signum(i16) * i13 >= 0) {
            c.a("spring forward");
            e(2, i10, i15, i14, i13);
            return;
        }
        C2823c c2823c = this.f23379q;
        c2823c.b = i10;
        c2823c.f23091c = true;
        float f10 = i13;
        c2823c.f23090a = f10;
        float fG = c2823c.g();
        if ((!z4 || fG >= i12) && (z4 || fG <= i11)) {
            c.a("spring backward");
            e(1, i10, i15, i14, f10);
        } else {
            c.a("fling to content");
            d(i10, i13, i11, i12, i14);
        }
    }

    public final boolean k() {
        boolean z4;
        C0331b c0331b = this.f23380r;
        if (c0331b == null) {
            c.a("no handler found, aborting");
            return false;
        }
        long j10 = c0331b.f23389j;
        long jA = Ui.a.a();
        AbstractC2822b<?> abstractC2822b = c0331b.f23383a;
        if (jA == j10) {
            if (c.b) {
                Log.v("OverScroll", "update done in this frame, dropping current update request");
            }
            z4 = !abstractC2822b.e;
        } else {
            boolean zDoAnimationFrame = abstractC2822b.doAnimationFrame(jA);
            if (zDoAnimationFrame) {
                Object[] objArr = {abstractC2822b.getClass().getSimpleName(), Integer.valueOf(c0331b.f23385f), Float.valueOf(c0331b.e)};
                if (c.b) {
                    Log.v("OverScroll", String.format(Locale.US, "%s finishing value(%d) velocity(%f)", objArr));
                }
                C0331b.a aVar = c0331b.f23390k;
                ArrayList<AbstractC2822b.d> arrayList = abstractC2822b.f23097k;
                int iIndexOf = arrayList.indexOf(aVar);
                if (iIndexOf >= 0) {
                    arrayList.set(iIndexOf, null);
                }
            }
            c0331b.f23389j = jA;
            z4 = zDoAnimationFrame;
        }
        int i10 = this.f23380r.f23385f;
        this.b = i10;
        this.d = r1.e;
        if (this.f23401h == 2) {
            if (Math.signum(this.f23380r.e) * Math.signum(i10) < 0.0f) {
                c.a("State Changed: BALLISTIC -> CUBIC");
                this.f23401h = 1;
            }
        }
        return !z4;
    }
}
