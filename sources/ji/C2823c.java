package ji;

import ji.AbstractC2822b;

/* JADX INFO: renamed from: ji.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2823c extends AbstractC2822b<C2823c> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f23100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ki.b f23101m;

    /* JADX INFO: renamed from: ji.c$a */
    public static final class a {
        public float b;
        public double d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f23102a = -4.2f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC2822b.C0322b f23103c = new AbstractC2822b.C0322b();
    }

    public C2823c(d dVar, ki.b bVar) {
        super(dVar);
        a aVar = new a();
        this.f23100l = aVar;
        aVar.b = this.f23095i * 0.75f * 62.5f;
        this.f23101m = bVar;
    }

    @Override // ji.AbstractC2822b
    public final void b(float f10) {
        this.f23092f = f10;
    }

    @Override // ji.AbstractC2822b
    public final void c(float f10) {
        this.f23093g = f10;
    }

    @Override // ji.AbstractC2822b
    public final void e(float f10) {
        this.f23090a = f10;
    }

    @Override // ji.AbstractC2822b
    public final boolean f(long j10) {
        float f10 = this.b;
        float f11 = this.f23090a;
        a aVar = this.f23100l;
        double d = j10 / 1.0E9d;
        float fPow = (float) (((double) f11) * Math.pow(1.0d - aVar.d, d));
        AbstractC2822b.C0322b c0322b = aVar.f23103c;
        c0322b.b = fPow;
        c0322b.f23099a = (float) ((((double) fPow) * d) + ((double) f10));
        if (Math.abs(fPow) < aVar.b) {
            c0322b.b = 0.0f;
        }
        float f12 = c0322b.f23099a;
        this.b = f12;
        float f13 = c0322b.b;
        this.f23090a = f13;
        float f14 = this.f23093g;
        if (f12 < f14) {
            this.b = f14;
            return true;
        }
        float f15 = this.f23092f;
        if (f12 > f15) {
            this.b = f15;
            return true;
        }
        if (f12 < f15 && f12 > f14 && Math.abs(f13) >= aVar.b) {
            return false;
        }
        int i10 = (int) this.b;
        ki.b bVar = this.f23101m;
        bVar.f23398c = ((int) bVar.f23397a) + i10;
        bVar.f23400g = false;
        return true;
    }

    public final float g() {
        float fSignum = Math.signum(this.f23090a);
        float f10 = this.b;
        float f11 = this.f23090a;
        a aVar = this.f23100l;
        float f12 = aVar.f23102a;
        return ((fSignum * aVar.b) / f12) + (f10 - (f11 / f12));
    }
}
