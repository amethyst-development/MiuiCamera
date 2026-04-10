package miuix.animation.motion;

import miuix.animation.function.Differentiable;
import miuix.animation.function.FreeDamping;

/* JADX INFO: loaded from: classes6.dex */
public class FreeDampedMotion extends BaseMotion implements Motion {
    private Differentiable function = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f24419g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f24420p;

    public FreeDampedMotion(double d, double d10) {
        this.f24419g = d10;
        this.f24420p = d;
    }

    @Override // miuix.animation.motion.Motion
    public double finishTime() {
        if (this.f24419g == 0.0d && getInitialV() == 0.0d) {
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
            double initialV = getInitialV() - (this.f24419g / this.f24420p);
            double initialX = getInitialX();
            double d = this.f24420p;
            this.function = new FreeDamping(initialV, (initialV / d) + initialX, d, this.f24419g);
        }
        return this.function;
    }

    @Override // miuix.animation.motion.Motion
    public double stopPosition() {
        if (this.f24419g != 0.0d) {
            return Double.POSITIVE_INFINITY;
        }
        return (getInitialV() / this.f24420p) + getInitialX();
    }

    @Override // miuix.animation.motion.Motion
    public double stopSpeed() {
        return this.f24419g / this.f24420p;
    }
}
