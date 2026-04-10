package miuix.animation.function;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class UnderDamping implements Damping {
    private final double alpha;
    private final double beta;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final double f24399c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final double f24400c2;
    private Function derivative;
    private final double xStar;

    public UnderDamping(double d, double d10, double d11, double d12, double d13) {
        this.f24399c1 = d;
        this.f24400c2 = d10;
        this.alpha = d11;
        this.beta = d12;
        this.xStar = d13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ double lambda$derivative$0(double d) {
        double dExp = Math.exp(this.alpha * d);
        double d10 = this.f24399c1 * this.alpha;
        double d11 = this.f24400c2;
        double d12 = this.beta;
        double dCos = Math.cos(d12 * d) * ((d11 * d12) + d10);
        double d13 = this.f24400c2 * this.alpha;
        double d14 = this.f24399c1;
        double d15 = this.beta;
        return ((Math.sin(d15 * d) * (d13 - (d14 * d15))) + dCos) * dExp;
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return (((Math.sin(this.beta * d) * this.f24400c2) + (Math.cos(this.beta * d) * this.f24399c1)) * Math.exp(this.alpha * d)) + this.xStar;
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = new Function() { // from class: mh.e
                @Override // miuix.animation.function.Function
                public final double apply(double d) {
                    return this.f24169a.lambda$derivative$0(d);
                }
            };
        }
        return this.derivative;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "UnderDamping{c1=%.3f c2=%.3f a=%.3f b=%.3f x*=%.3f}", Double.valueOf(this.f24399c1), Double.valueOf(this.f24400c2), Double.valueOf(this.alpha), Double.valueOf(this.beta), Double.valueOf(this.xStar));
    }
}
