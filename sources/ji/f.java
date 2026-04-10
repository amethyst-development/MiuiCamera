package ji;

import ji.AbstractC2822b;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends AbstractC2822b<f> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public g f23106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f23107m;

    @Override // ji.AbstractC2822b
    public final boolean f(long j10) {
        if (this.f23107m != Float.MAX_VALUE) {
            g gVar = this.f23106l;
            double d = gVar.f23111g;
            long j11 = j10 / 2;
            AbstractC2822b.C0322b c0322bB = gVar.b(this.b, this.f23090a, j11);
            g gVar2 = this.f23106l;
            gVar2.f23111g = this.f23107m;
            this.f23107m = Float.MAX_VALUE;
            AbstractC2822b.C0322b c0322bB2 = gVar2.b(c0322bB.f23099a, c0322bB.b, j11);
            this.b = c0322bB2.f23099a;
            this.f23090a = c0322bB2.b;
        } else {
            AbstractC2822b.C0322b c0322bB3 = this.f23106l.b(this.b, this.f23090a, j10);
            this.b = c0322bB3.f23099a;
            this.f23090a = c0322bB3.b;
        }
        float fMax = Math.max(this.b, this.f23093g);
        this.b = fMax;
        this.b = Math.min(fMax, this.f23092f);
        float f10 = this.f23090a;
        this.f23106l.getClass();
        if (Math.abs(f10) >= 0.0d || Math.abs(r1 - ((float) r3.f23111g)) >= 0.0d) {
            return false;
        }
        this.b = (float) this.f23106l.f23111g;
        this.f23090a = 0.0f;
        return true;
    }
}
