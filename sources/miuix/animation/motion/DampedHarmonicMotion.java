package miuix.animation.motion;

import miuix.animation.function.CriticalDamping;
import miuix.animation.function.Differentiable;
import miuix.animation.function.OverDamping;
import miuix.animation.function.UnderDamping;

/* JADX INFO: loaded from: classes6.dex */
public class DampedHarmonicMotion extends BaseMotion implements Motion {
    private Differentiable function;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f24416g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f24417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final double f24418q;
    private final double xStar;

    public DampedHarmonicMotion(double d, double d10, double d11, double d12) {
        if (d == 0.0d) {
            throw new IllegalArgumentException("zeta must not be 0");
        }
        if (d10 == 0.0d) {
            throw new IllegalArgumentException("omega must not be 0");
        }
        this.f24417p = d * 2.0d * d10;
        double d13 = d10 * d10;
        this.f24418q = d13;
        this.f24416g = d12;
        this.xStar = ((-d12) / d13) + d11;
        this.function = null;
    }

    private void solveInternal() {
        double d = this.f24417p;
        double d10 = (d * d) - (this.f24418q * 4.0d);
        double initialX = getInitialX() - this.xStar;
        if (d10 > 0.0d) {
            double dSqrt = Math.sqrt(d10);
            double d11 = this.f24417p;
            double d12 = (dSqrt - d11) / 2.0d;
            double d13 = ((-dSqrt) - d11) / 2.0d;
            this.function = new OverDamping((getInitialV() - (initialX * d13)) / dSqrt, (-(getInitialV() - (initialX * d12))) / dSqrt, d12, d13, this.xStar);
            return;
        }
        if (d10 == 0.0d) {
            double d14 = (-this.f24417p) / 2.0d;
            this.function = new CriticalDamping(initialX, getInitialV() - (initialX * d14), d14, this.xStar);
        } else {
            double d15 = (-this.f24417p) / 2.0d;
            double dSqrt2 = Math.sqrt(-d10) / 2.0d;
            this.function = new UnderDamping(initialX, (getInitialV() - (initialX * d15)) / dSqrt2, d15, dSqrt2, this.xStar);
        }
    }

    @Override // miuix.animation.motion.Motion
    public double finishTime() {
        if (getInitialX() == stopPosition() && getInitialV() == stopSpeed()) {
            return 0.0d;
        }
        return super.finishTime();
    }

    @Override // miuix.animation.motion.BaseMotion
    public void onInitialVChanged() {
        super.onInitialVChanged();
        this.function = null;
    }

    @Override // miuix.animation.motion.BaseMotion
    public void onInitialXChanged() {
        super.onInitialXChanged();
        this.function = null;
    }

    @Override // miuix.animation.motion.Motion
    public Differentiable solve() {
        if (this.function == null) {
            solveInternal();
        }
        return this.function;
    }

    @Override // miuix.animation.motion.Motion
    public double stopPosition() {
        return (this.f24416g / this.f24417p) + this.xStar;
    }

    @Override // miuix.animation.motion.Motion
    public double stopSpeed() {
        return 0.0d;
    }
}
