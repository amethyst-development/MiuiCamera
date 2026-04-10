package miuix.animation.function;

/* JADX INFO: loaded from: classes6.dex */
public class FreeDamping implements Differentiable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f24387c;
    private final double d;
    private Function derivative;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f24388g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f24389p;

    public FreeDamping(double d, double d10, double d11, double d12) {
        this.f24387c = d;
        this.d = d10;
        this.f24389p = d11;
        this.f24388g = d12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ double lambda$derivative$0(double d) {
        return (this.f24388g / this.f24389p) + (Math.exp((-this.f24389p) * d) * this.f24387c);
    }

    @Override // miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        double d10 = this.f24387c;
        double d11 = this.f24389p;
        return ((this.f24388g / this.f24389p) * d) + (Math.exp((-d11) * d) * (-(d10 / d11))) + this.d;
    }

    @Override // miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = new Function() { // from class: mh.b
                @Override // miuix.animation.function.Function
                public final double apply(double d) {
                    return this.f24166a.lambda$derivative$0(d);
                }
            };
        }
        return this.derivative;
    }
}
