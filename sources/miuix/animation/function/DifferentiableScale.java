package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class DifferentiableScale extends Scale implements Differentiable {
    private final Differentiable base;
    private Function derivative;

    public DifferentiableScale(Differentiable differentiable, double d, double d10, double d11, double d12) {
        super(differentiable, d, d10, d11, d12);
        this.base = differentiable;
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            Function functionDerivative = this.base.derivative();
            if (functionDerivative instanceof Differentiable) {
                this.derivative = new DifferentiableScale((Differentiable) functionDerivative, getScaleX(), getScaleY(), 0.0d, 0.0d);
            } else {
                this.derivative = new Scale(functionDerivative, getScaleX(), getScaleY(), 0.0d, 0.0d);
            }
        }
        return this.derivative;
    }
}
