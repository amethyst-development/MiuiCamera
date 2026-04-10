package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Exponential implements Differentiable {
    public static final Exponential EXP = new Exponential();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f24385a;
    private Function derivative;
    private final boolean isExp;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final double f24386k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Exponential() {
        this(1.0d, 2.718281828459045d);
        this.derivative = this;
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return this.f24386k * (this.isExp ? Math.pow(this.f24385a, d) : Math.exp(d));
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        Exponential exponential;
        if (this.derivative == null) {
            if (this.isExp) {
                exponential = new Exponential(this.f24386k, 2.718281828459045d);
            } else {
                exponential = new Exponential(Math.log(this.f24385a) * this.f24386k, this.f24385a);
            }
            this.derivative = exponential;
        }
        return this.derivative;
    }

    public Exponential(double d) {
        this(1.0d, d);
    }

    public Exponential(double d, double d10) {
        this.f24386k = d;
        this.f24385a = d10;
        this.isExp = d10 == 2.718281828459045d;
    }
}
