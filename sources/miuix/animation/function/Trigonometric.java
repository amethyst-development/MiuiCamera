package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Trigonometric implements Differentiable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f24398a;
    private Function derivative;
    private final double omega;
    private final double phi;
    private final double xStar;

    public Trigonometric(double d, double d10, double d11, double d12) {
        this.f24398a = d;
        this.omega = d10;
        this.phi = d11;
        this.xStar = d12;
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return (Math.cos((this.omega * d) + this.phi) * this.f24398a) + this.xStar;
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            double d = this.omega;
            this.derivative = new Trigonometric(d * this.f24398a, d, this.phi + 1.5707963267948966d, 0.0d);
        }
        return this.derivative;
    }
}
