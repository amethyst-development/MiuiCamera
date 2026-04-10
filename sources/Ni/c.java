package Ni;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5898a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f5899c;
    public double d;
    public b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f5900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f5901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f5902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f5903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f5904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f5905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f5906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f5907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5909o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5910p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5911q;

    public final boolean a() {
        if (this.e == null || this.f5909o) {
            return false;
        }
        int i10 = this.f5911q;
        if (i10 != 0) {
            if (this.f5908n == 1) {
                double d = i10;
                this.f5899c = d;
                this.f5901g = d;
            } else {
                double d10 = i10;
                this.d = d10;
                this.f5904j = d10;
            }
            this.f5911q = 0;
            return true;
        }
        if (this.f5910p) {
            this.f5909o = true;
            return true;
        }
        this.b = Ui.a.a();
        double dMin = Math.min((r0 - this.f5898a) / 1.0E9d, 0.01600000075995922d);
        double d11 = dMin != 0.0d ? dMin : 0.01600000075995922d;
        this.f5898a = this.b;
        if (this.f5908n == 2) {
            b bVar = this.e;
            double d12 = this.f5907m;
            double d13 = this.f5903i;
            double d14 = this.f5904j;
            double d15 = ((1.0d - (bVar.f5897a * d11)) * d12) + ((double) ((float) ((d13 - d14) * bVar.b * d11)));
            double d16 = (d11 * d15) + d14;
            this.d = d16;
            this.f5907m = d15;
            if (b(d16, this.f5905k, d13)) {
                this.f5910p = true;
                this.d = this.f5903i;
            } else {
                this.f5904j = this.d;
            }
            return true;
        }
        b bVar2 = this.e;
        double d17 = this.f5907m;
        double d18 = this.f5900f;
        double d19 = this.f5901g;
        double d20 = ((1.0d - (bVar2.f5897a * d11)) * d17) + ((double) ((float) ((d18 - d19) * bVar2.b * d11)));
        double d21 = (d11 * d20) + d19;
        this.f5899c = d21;
        this.f5907m = d20;
        if (!b(d21, this.f5902h, d18)) {
            this.f5901g = this.f5899c;
            return true;
        }
        this.f5910p = true;
        this.f5899c = this.f5900f;
        return true;
    }

    public final boolean b(double d, double d10, double d11) {
        if (d10 < d11 && d > d11) {
            return true;
        }
        if (d10 <= d11 || d >= d11) {
            return (d10 == d11 && Math.signum(this.f5906l) != Math.signum(d)) || Math.abs(d - d11) < 1.0d;
        }
        return true;
    }
}
