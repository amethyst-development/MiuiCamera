package miuix.animation.motion;

import miuix.animation.function.Differentiable;
import miuix.animation.function.Trigonometric;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleHarmonicMotion extends BaseMotion implements Motion {
    private Differentiable function;
    private double omega;
    private double xStar;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SimpleHarmonicMotion(double d, double d10, double d11) {
        this.omega = Math.sqrt(d / d11);
        this.xStar = (d11 * d10) / d;
        this.function = null;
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
            double initialX = getInitialX() - this.xStar;
            double initialV = getInitialV() * getInitialV();
            double d = this.omega;
            this.function = new Trigonometric(Math.sqrt(((initialV / d) / d) + (initialX * initialX)), this.omega, Math.atan2(-getInitialV(), this.omega * initialX), this.xStar);
        }
        return this.function;
    }

    public SimpleHarmonicMotion(double d) {
        this.omega = d;
        this.xStar = 0.0d;
        this.function = null;
    }
}
