package miuix.animation.motion;

import miuix.animation.function.Constant;
import miuix.animation.function.Differentiable;

/* JADX INFO: loaded from: classes6.dex */
public final class Teleport extends InstantMotion implements Motion {
    public static final int MODE_ABSOLUTE = 0;
    public static final int MODE_RELATIVE = 1;
    private Differentiable function;
    private final int mode;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f24423x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Teleport(double d) {
        this(0, d);
    }

    @Override // miuix.animation.motion.BaseMotion
    public void onInitialXChanged() {
        super.onInitialXChanged();
        if (this.mode == 1) {
            this.function = null;
        }
    }

    @Override // miuix.animation.motion.Motion
    public Differentiable solve() {
        if (this.function == null) {
            this.function = new Constant(getInitialX() + this.f24423x);
        }
        return this.function;
    }

    @Override // miuix.animation.motion.Motion
    public double stopPosition() {
        int i10 = this.mode;
        return i10 != 0 ? i10 != 1 ? super.stopPosition() : getInitialX() + this.f24423x : this.f24423x;
    }

    @Override // miuix.animation.motion.Motion
    public double stopSpeed() {
        return getInitialV();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Teleport(int i10, double d) {
        this.mode = i10;
        this.f24423x = d;
        if (i10 == 0) {
            this.function = new Constant(d);
        }
    }
}
