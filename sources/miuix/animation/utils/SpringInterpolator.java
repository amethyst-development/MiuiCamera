package miuix.animation.utils;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes6.dex */
public class SpringInterpolator implements Interpolator {
    private float acceleration;
    private float dampingRatio;
    private long duration;
    private long fakeDuration;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f24443g;
    private float inputScale;
    private float mass;
    private double omega;
    private final double overDampThreshold;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f24444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f24445q;
    private float response;
    private SpringSolution solution;
    private final double underDampThreshold;
    private float velocity;
    private final double velocityThreshold;
    private double xStar;
    private double zeta;

    public static class CriticalDampingSolution extends SpringSolution {

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private final double f24446c1;

        /* JADX INFO: renamed from: c2, reason: collision with root package name */
        private final double f24447c2;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final double f24448r;
        private final double xStar;

        public CriticalDampingSolution(double d, double d10, double d11, double d12, double d13) {
            double d14 = (-d11) / 2.0d;
            this.f24448r = d14;
            this.f24446c1 = d10;
            this.f24447c2 = d12 - (d10 * d14);
            this.xStar = d13;
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double dX(float f10) {
            double d = this.f24446c1;
            double d10 = this.f24448r;
            double d11 = this.f24447c2;
            double d12 = f10;
            return Math.exp(d10 * d12) * ((((d10 * d12) + 1.0d) * d11) + (d * d10));
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double x(float f10) {
            double d = f10;
            return (Math.exp(this.f24448r * d) * ((this.f24447c2 * d) + this.f24446c1)) + this.xStar;
        }
    }

    public static class OverDampingSolution extends SpringSolution {

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private final double f24449c1;

        /* JADX INFO: renamed from: c2, reason: collision with root package name */
        private final double f24450c2;

        /* JADX INFO: renamed from: r1, reason: collision with root package name */
        private final double f24451r1;

        /* JADX INFO: renamed from: r2, reason: collision with root package name */
        private final double f24452r2;
        private final double xStar;

        public OverDampingSolution(double d, double d10, double d11, double d12, double d13) {
            double dSqrt = Math.sqrt(d);
            double d14 = (dSqrt - d11) / 2.0d;
            this.f24451r1 = d14;
            double d15 = ((-dSqrt) - d11) / 2.0d;
            this.f24452r2 = d15;
            this.f24449c1 = (d12 - (d10 * d15)) / dSqrt;
            this.f24450c2 = (-(d12 - (d14 * d10))) / dSqrt;
            this.xStar = d13;
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double dX(float f10) {
            double d = this.f24449c1;
            double d10 = this.f24451r1;
            double d11 = f10;
            double dExp = Math.exp(d10 * d11) * d * d10;
            double d12 = this.f24450c2;
            double d13 = this.f24452r2;
            return (Math.exp(d13 * d11) * d12 * d13) + dExp;
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double x(float f10) {
            double d = f10;
            return (Math.exp(this.f24452r2 * d) * this.f24450c2) + (Math.exp(this.f24451r1 * d) * this.f24449c1) + this.xStar;
        }
    }

    public static abstract class SpringSolution {
        public abstract double dX(float f10);

        public double solve(double d, double d10, double d11, double d12) {
            float f10 = (float) d;
            double dX = x(f10);
            double dDX = dX(f10);
            return ((dDX * dDX) + ((d10 * dX) * dX)) - ((dX - d12) * (d11 * 2.0d));
        }

        public abstract double x(float f10);
    }

    public static class UnderDampingSolution extends SpringSolution {
        private final double alpha;
        private final double beta;

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        private final double f24453c1;

        /* JADX INFO: renamed from: c2, reason: collision with root package name */
        private final double f24454c2;
        private final double xStar;

        public UnderDampingSolution(double d, double d10, double d11, double d12, double d13) {
            double d14 = (-d11) / 2.0d;
            this.alpha = d14;
            double dSqrt = Math.sqrt(-d) / 2.0d;
            this.beta = dSqrt;
            this.f24453c1 = d10;
            this.f24454c2 = (d12 - (d10 * d14)) / dSqrt;
            this.xStar = d13;
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double dX(float f10) {
            double d = f10;
            double dExp = Math.exp(this.alpha * d);
            double d10 = this.f24453c1 * this.alpha;
            double d11 = this.f24454c2;
            double d12 = this.beta;
            double dCos = Math.cos(d12 * d) * ((d11 * d12) + d10);
            double d13 = this.f24454c2 * this.alpha;
            double d14 = this.f24453c1;
            double d15 = this.beta;
            return ((Math.sin(d15 * d) * (d13 - (d14 * d15))) + dCos) * dExp;
        }

        @Override // miuix.animation.utils.SpringInterpolator.SpringSolution
        public double x(float f10) {
            double d = f10;
            return (((Math.sin(this.beta * d) * this.f24454c2) + (Math.cos(this.beta * d) * this.f24453c1)) * Math.exp(this.alpha * d)) + this.xStar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SpringInterpolator() {
        this(0.85f, 0.3f);
    }

    private double solveDuration(double d) {
        double d10;
        double dX = 0.0d;
        double d11 = d >= 0.0d ? 0.001d : 1.0E-4d;
        double d12 = this.f24443g;
        double d13 = 1.0d;
        if (d12 == 0.0d) {
            float f10 = 0.0f;
            while (Math.abs(dX - 1.0d) > d11) {
                f10 += 0.001f;
                dX = this.solution.x(f10);
                double dDX = this.solution.dX(f10);
                if (Math.abs(dX - 1.0d) <= d11 && dDX <= 5.0E-4d) {
                    break;
                }
            }
            return f10;
        }
        double dSolve = this.solution.solve(0.0d, this.f24445q, d12, this.xStar);
        double d14 = this.f24445q;
        double d15 = this.xStar;
        double d16 = d14 * d15 * d15;
        double d17 = (dSolve - d16) * d11;
        double d18 = 1.0d;
        double dSolve2 = this.solution.solve(1.0d, d14, this.f24443g, d15);
        double d19 = 0.0d;
        while (true) {
            d10 = d16 + d17;
            if (dSolve2 <= d10) {
                break;
            }
            double d20 = d18 + d13;
            d19 = d18;
            d13 = 1.0d;
            d18 = d20;
            dSolve2 = this.solution.solve(d20, this.f24445q, this.f24443g, this.xStar);
            d17 = d17;
        }
        do {
            double d21 = (d19 + d18) / 2.0d;
            if (this.solution.solve(d21, this.f24445q, this.f24443g, this.xStar) > d10) {
                d19 = d21;
            } else {
                d18 = d21;
            }
        } while (d18 - d19 >= d11);
        return d18;
    }

    private void updateParameters() {
        double d = this.dampingRatio;
        this.zeta = d;
        double d10 = 6.283185307179586d / ((double) this.response);
        this.omega = d10;
        float f10 = this.mass;
        double d11 = (((d * 2.0d) * d10) * ((double) f10)) / ((double) f10);
        this.f24444p = d11;
        double d12 = ((d10 * d10) * ((double) f10)) / ((double) f10);
        this.f24445q = d12;
        double d13 = this.acceleration;
        this.f24443g = d13;
        double d14 = ((-d13) / d12) + 1.0d;
        this.xStar = d14;
        double d15 = (d11 * d11) - (d12 * 4.0d);
        double d16 = 0.0d - d14;
        if (d15 > 0.0d) {
            this.solution = new OverDampingSolution(d15, d16, d11, this.velocity, d14);
        } else if (d15 == 0.0d) {
            this.solution = new CriticalDampingSolution(d15, d16, d11, this.velocity, d14);
        } else {
            this.solution = new UnderDampingSolution(d15, d16, d11, this.velocity, d14);
        }
        long jSolveDuration = (long) (solveDuration(d15) * 1000.0d);
        this.duration = jSolveDuration;
        this.inputScale = jSolveDuration / 1000.0f;
    }

    public float getDamping() {
        return this.dampingRatio;
    }

    public long getDuration() {
        return this.duration;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 == 1.0f) {
            return 1.0f;
        }
        float f11 = f10 * this.inputScale;
        float fX = (float) this.solution.x(f11);
        this.velocity = (float) this.solution.dX(f11);
        return fX;
    }

    public float getResponse() {
        return this.response;
    }

    public SpringInterpolator setAcceleration(float f10) {
        this.acceleration = f10;
        updateParameters();
        return this;
    }

    public SpringInterpolator setDamping(float f10) {
        this.dampingRatio = f10;
        updateParameters();
        return this;
    }

    public SpringInterpolator setDampingAndResponse(float f10, float f11) {
        this.dampingRatio = f10;
        this.response = f11;
        updateParameters();
        return this;
    }

    public SpringInterpolator setFakeDuration(long j10) {
        this.fakeDuration = j10;
        updateParameters();
        this.inputScale = this.fakeDuration / 1000.0f;
        return this;
    }

    public SpringInterpolator setMass(float f10) {
        this.mass = f10;
        updateParameters();
        return this;
    }

    public SpringInterpolator setResponse(float f10) {
        this.response = f10;
        updateParameters();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public SpringInterpolator(float f10, float f11) {
        this(f10, f11, 1.0f);
    }

    public SpringInterpolator(float f10, float f11, float f12) {
        this(f10, f11, f12, 0.0f);
    }

    public SpringInterpolator(float f10, float f11, float f12, float f13) {
        this.underDampThreshold = 1.0E-4d;
        this.overDampThreshold = 0.001d;
        this.velocityThreshold = 5.0E-4d;
        this.fakeDuration = 1000L;
        this.duration = 1000L;
        this.inputScale = 1.0f;
        this.velocity = 0.0f;
        this.dampingRatio = f10;
        this.response = f11;
        this.mass = f12;
        this.acceleration = f13;
        updateParameters();
    }
}
