package miuix.animation.function;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class OverDamping implements Damping {

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final double f24393c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final double f24394c2;
    private Function derivative;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private final double f24395r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private final double f24396r2;
    private final double xStar;

    public OverDamping(double d, double d10, double d11, double d12, double d13) {
        this.f24393c1 = d;
        this.f24394c2 = d10;
        this.f24395r1 = d11;
        this.f24396r2 = d12;
        this.xStar = d13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ double lambda$derivative$0(double d) {
        double d10 = this.f24393c1;
        double d11 = this.f24395r1;
        double dExp = Math.exp(d11 * d) * d10 * d11;
        double d12 = this.f24394c2;
        double d13 = this.f24396r2;
        return (Math.exp(d13 * d) * d12 * d13) + dExp;
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return (Math.exp(this.f24396r2 * d) * this.f24394c2) + (Math.exp(this.f24395r1 * d) * this.f24393c1) + this.xStar;
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = new Function() { // from class: mh.d
                @Override // miuix.animation.function.Function
                public final double apply(double d) {
                    return this.f24168a.lambda$derivative$0(d);
                }
            };
        }
        return this.derivative;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "OverDamping{c1=%.3f c2=%.3f r1=%.3f r2=%.3f, x*=%.3f}", Double.valueOf(this.f24393c1), Double.valueOf(this.f24394c2), Double.valueOf(this.f24395r1), Double.valueOf(this.f24396r2), Double.valueOf(this.xStar));
    }
}
