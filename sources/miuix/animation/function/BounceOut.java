package miuix.animation.function;

import A.N;

/* JADX INFO: loaded from: classes6.dex */
public class BounceOut implements Differentiable {
    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        if (d < 0.36363636363636365d) {
            return 7.5625d * d * d;
        }
        if (d < 0.7272727272727273d) {
            double d10 = d - 0.5454545454545454d;
            return N.c(d10, 7.5625d, d10, 0.75d);
        }
        if (d < 0.9090909090909091d) {
            double d11 = d - 0.8181818181818182d;
            return N.c(d11, 7.5625d, d11, 0.9375d);
        }
        double d12 = d - 0.9545454545454546d;
        return N.c(d12, 7.5625d, d12, 0.984375d);
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        return Constant.ZERO;
    }
}
