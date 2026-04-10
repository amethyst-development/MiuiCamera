package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Bounce implements Differentiable {
    private static double bounce(double d) {
        return d * d * 8.0d;
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        double dBounce;
        double d10;
        double d11 = d * 1.1226d;
        if (d11 < 0.3535d) {
            return bounce(d11);
        }
        if (d11 < 0.7408d) {
            dBounce = bounce(d11 - 0.54719d);
            d10 = 0.7d;
        } else if (d11 < 0.9644d) {
            dBounce = bounce(d11 - 0.8526d);
            d10 = 0.9d;
        } else {
            dBounce = bounce(d11 - 1.0435d);
            d10 = 0.95d;
        }
        return dBounce + d10;
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        return Constant.ZERO;
    }
}
