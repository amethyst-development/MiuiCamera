package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Logarithmic implements Differentiable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f24391a;
    private Function derivative;
    private final boolean isLn;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f24392k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Logarithmic(double d) {
        this(1.0d, d);
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        if (this.isLn) {
            return Math.log(d) * this.f24392k;
        }
        return (Math.log(d) * this.f24392k) / Math.log(this.f24391a);
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = new InverseProportional(this.isLn ? this.f24392k : this.f24392k / Math.log(this.f24391a));
        }
        return this.derivative;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Logarithmic(double d, double d10) {
        this.f24392k = d;
        this.f24391a = d10;
        this.isLn = d10 == 2.718281828459045d;
    }
}
