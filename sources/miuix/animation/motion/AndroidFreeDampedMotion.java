package miuix.animation.motion;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidFreeDampedMotion extends FreeDampedMotion implements AndroidMotion {
    private double finishTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f24411g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f24412p;
    private double threshold;

    public AndroidFreeDampedMotion(double d, double d10) {
        super(d, d10);
        this.f24412p = d;
        this.f24411g = d10;
    }

    private double solveFinishTime() {
        double dFinishTime = super.finishTime();
        if (dFinishTime == 0.0d) {
            return dFinishTime;
        }
        double d = this.threshold;
        return d == 0.0d ? dFinishTime : (-Math.log(d)) / this.f24412p;
    }

    @Override // miuix.animation.motion.FreeDampedMotion, miuix.animation.motion.Motion
    public double finishTime() {
        if (Double.isNaN(this.finishTime)) {
            this.finishTime = solveFinishTime();
        }
        return this.finishTime;
    }

    @Override // miuix.animation.motion.FreeDampedMotion, miuix.animation.motion.BaseMotion
    public void onInitialVChanged() {
        super.onInitialVChanged();
        this.finishTime = Double.NaN;
    }

    @Override // miuix.animation.motion.FreeDampedMotion, miuix.animation.motion.BaseMotion
    public void onInitialXChanged() {
        super.onInitialXChanged();
        this.finishTime = Double.NaN;
    }

    @Override // miuix.animation.motion.AndroidMotion
    public void setThreshold(double d) {
        this.threshold = d;
        this.finishTime = Double.NaN;
    }

    @Override // miuix.animation.motion.FreeDampedMotion, miuix.animation.motion.Motion
    public double stopPosition() {
        if (this.f24411g != 0.0d) {
            return solve().apply(finishTime());
        }
        return (getInitialV() / this.f24412p) + getInitialX();
    }
}
