package miuix.animation.motion;

import miuix.animation.function.Differentiable;
import miuix.animation.function.Parabolic;

/* JADX INFO: loaded from: classes6.dex */
public class UniformlyAcceleratedMotion extends BaseMotion implements Motion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f24424a;
    private Differentiable function;

    public UniformlyAcceleratedMotion(double d) {
        this.f24424a = d;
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
            this.function = new Parabolic(this.f24424a / 2.0d, getInitialV(), getInitialX());
        }
        return this.function;
    }
}
