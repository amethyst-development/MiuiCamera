package miuix.animation.motion;

import miuix.animation.function.Differentiable;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidDampedHarmonicMotion extends DampedHarmonicMotion implements AndroidMotion {
    private double finishTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f24408g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f24409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final double f24410q;
    private double threshold;
    private final double xStar;

    public AndroidDampedHarmonicMotion(double d, double d10, double d11, double d12) {
        super(d, d10, d11, d12);
        this.f24409p = d * 2.0d * d10;
        double d13 = d10 * d10;
        this.f24410q = d13;
        this.xStar = ((-d12) / d13) + d11;
        this.f24408g = d12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ double lambda$solveFinishTime$0(Differentiable differentiable, double d) {
        double dApply = differentiable.apply(d);
        double dApply2 = differentiable.derivative().apply(d);
        return ((dApply2 * dApply2) + ((this.f24410q * dApply) * dApply)) - ((dApply - this.xStar) * (this.f24408g * 2.0d));
    }

    private double solveFinishTime() {
        double d;
        double dFinishTime = super.finishTime();
        if (dFinishTime == 0.0d || this.threshold == 0.0d) {
            return dFinishTime;
        }
        Differentiable differentiableSolve = solve();
        if (this.f24408g == 0.0d) {
            return (-Math.log(this.threshold)) / this.f24409p;
        }
        double dLambda$solveFinishTime$0 = lambda$solveFinishTime$0(differentiableSolve, 0.0d);
        double d10 = this.f24410q;
        double d11 = this.xStar;
        double d12 = d10 * d11 * d11;
        double d13 = (dLambda$solveFinishTime$0 - d12) * this.threshold;
        double dLambda$solveFinishTime$02 = lambda$solveFinishTime$0(differentiableSolve, 1.0d);
        double d14 = 0.0d;
        double d15 = 1.0d;
        while (true) {
            d = d12 + d13;
            if (dLambda$solveFinishTime$02 <= d) {
                break;
            }
            double d16 = d15 + 1.0d;
            dLambda$solveFinishTime$02 = lambda$solveFinishTime$0(differentiableSolve, d16);
            double d17 = d15;
            d15 = d16;
            d14 = d17;
        }
        do {
            double d18 = (d14 + d15) / 2.0d;
            if (lambda$solveFinishTime$0(differentiableSolve, d18) > d) {
                d14 = d18;
            } else {
                d15 = d18;
            }
        } while (d15 - d14 >= this.threshold);
        return d15;
    }

    @Override // miuix.animation.motion.DampedHarmonicMotion, miuix.animation.motion.Motion
    public double finishTime() {
        if (Double.isNaN(this.finishTime)) {
            this.finishTime = solveFinishTime();
        }
        return this.finishTime;
    }

    @Override // miuix.animation.motion.DampedHarmonicMotion, miuix.animation.motion.BaseMotion
    public void onInitialVChanged() {
        super.onInitialVChanged();
        this.finishTime = Double.NaN;
    }

    @Override // miuix.animation.motion.DampedHarmonicMotion, miuix.animation.motion.BaseMotion
    public void onInitialXChanged() {
        super.onInitialXChanged();
        this.finishTime = Double.NaN;
    }

    @Override // miuix.animation.motion.AndroidMotion
    public void setThreshold(double d) {
        this.threshold = d;
        this.finishTime = Double.NaN;
    }
}
