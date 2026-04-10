package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Decelerate implements Differentiable {
    private double mFactor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Decelerate() {
        this.mFactor = 1.0d;
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        double dPow;
        double d10 = this.mFactor;
        if (d10 == 1.0d) {
            double d11 = 1.0d - d;
            dPow = d11 * d11;
        } else {
            dPow = Math.pow(1.0d - d, d10 * 2.0d);
        }
        return (float) (1.0d - dPow);
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        return Constant.ZERO;
    }

    public Decelerate(double d) {
        this.mFactor = d;
    }
}
