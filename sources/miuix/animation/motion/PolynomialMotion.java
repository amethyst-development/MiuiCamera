package miuix.animation.motion;

import miuix.animation.function.Differentiable;
import miuix.animation.function.Polynomial;

/* JADX INFO: loaded from: classes6.dex */
public final class PolynomialMotion extends BaseMotion implements Motion {
    private final Differentiable function;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PolynomialMotion(int i10, double... dArr) {
        this.function = new Polynomial(i10, dArr);
    }

    @Override // miuix.animation.motion.Motion
    public Differentiable solve() {
        return this.function;
    }

    public PolynomialMotion(Polynomial polynomial) {
        this.function = polynomial;
    }
}
