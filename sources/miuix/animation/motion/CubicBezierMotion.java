package miuix.animation.motion;

import miuix.animation.function.Bezier;
import miuix.animation.function.Differentiable;

/* JADX INFO: loaded from: classes6.dex */
public class CubicBezierMotion extends BaseMotion {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final double f24413x1;
    private final double x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final double f24414y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final double f24415y2;

    public CubicBezierMotion(double d, double d10, double d11, double d12) {
        this.f24413x1 = d;
        this.f24414y1 = d10;
        this.x2 = d11;
        this.f24415y2 = d12;
    }

    @Override // miuix.animation.motion.Motion
    public double finishTime() {
        return 1.0d;
    }

    @Override // miuix.animation.motion.Motion
    public Differentiable solve() {
        return new Bezier(0.0d, 0.0d, this.f24413x1, this.f24414y1, this.x2, this.f24415y2, 1.0d, 1.0d);
    }

    @Override // miuix.animation.motion.Motion
    public double stopPosition() {
        return 1.0d;
    }

    @Override // miuix.animation.motion.Motion
    public double stopSpeed() {
        return 0.0d;
    }
}
