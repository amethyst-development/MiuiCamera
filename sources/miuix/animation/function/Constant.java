package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class Constant implements Differentiable {
    public static final Constant ZERO = new Constant(0.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f24381c;

    public Constant(double d) {
        this.f24381c = d;
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return this.f24381c;
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        return ZERO;
    }
}
