package ji;

import ji.AbstractC2822b;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public double d;
    public double e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f23110f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f23108a = Math.sqrt(1500.0d);
    public double b = 0.5d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23109c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f23111g = Double.MAX_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AbstractC2822b.C0322b f23112h = new AbstractC2822b.C0322b();

    public final void a(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f23108a = Math.sqrt(f10);
        this.f23109c = false;
    }

    public final AbstractC2822b.C0322b b(double d, double d10, long j10) {
        double dSin;
        double dCos;
        double d11;
        if (!this.f23109c) {
            if (this.f23111g == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the miuix.animation starts");
            }
            double d12 = this.b;
            if (d12 > 1.0d) {
                double d13 = this.f23108a;
                this.d = (Math.sqrt((d12 * d12) - 1.0d) * d13) + ((-d12) * d13);
                double d14 = this.b;
                double d15 = this.f23108a;
                this.e = ((-d14) * d15) - (Math.sqrt((d14 * d14) - 1.0d) * d15);
            } else if (d12 >= 0.0d && d12 < 1.0d) {
                this.f23110f = Math.sqrt(1.0d - (d12 * d12)) * this.f23108a;
            }
            this.f23109c = true;
        }
        double d16 = j10 / 1.0E9d;
        double d17 = d - this.f23111g;
        double d18 = this.b;
        if (d18 > 1.0d) {
            double d19 = this.e;
            double d20 = ((d19 * d17) - d10) / (d19 - this.d);
            double d21 = d17 - d20;
            dSin = (Math.pow(2.718281828459045d, this.d * d16) * d20) + (Math.pow(2.718281828459045d, d19 * d16) * d21);
            double d22 = this.e;
            double dPow = Math.pow(2.718281828459045d, d22 * d16) * d21 * d22;
            double d23 = this.d;
            dCos = (Math.pow(2.718281828459045d, d23 * d16) * d20 * d23) + dPow;
        } else if (d18 == 1.0d) {
            double d24 = this.f23108a;
            double d25 = (d24 * d17) + d10;
            double d26 = (d25 * d16) + d17;
            double dPow2 = Math.pow(2.718281828459045d, (-d24) * d16) * d26;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f23108a) * d16) * d26;
            double d27 = -this.f23108a;
            dCos = (Math.pow(2.718281828459045d, d27 * d16) * d25) + (dPow3 * d27);
            dSin = dPow2;
        } else {
            double d28 = 1.0d / this.f23110f;
            double d29 = this.f23108a;
            double d30 = ((d18 * d29 * d17) + d10) * d28;
            dSin = ((Math.sin(this.f23110f * d16) * d30) + (Math.cos(this.f23110f * d16) * d17)) * Math.pow(2.718281828459045d, (-d18) * d29 * d16);
            double d31 = this.f23108a;
            double d32 = this.b;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d16);
            double d33 = this.f23110f;
            double dSin2 = Math.sin(d33 * d16) * (-d33) * d17;
            double d34 = this.f23110f;
            dCos = (((Math.cos(d34 * d16) * d30 * d34) + dSin2) * dPow4) + ((-d31) * dSin * d32);
        }
        if (Math.abs(dSin) < 0.6000000238418579d) {
            d11 = 0.0d;
            dCos = 0.0d;
        } else {
            d11 = dSin;
        }
        float f10 = (float) (d11 + this.f23111g);
        AbstractC2822b.C0322b c0322b = this.f23112h;
        c0322b.f23099a = f10;
        c0322b.b = (float) dCos;
        return c0322b;
    }
}
