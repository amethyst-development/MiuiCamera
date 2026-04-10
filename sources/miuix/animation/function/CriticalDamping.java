package miuix.animation.function;

import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class CriticalDamping implements Damping {

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private final double f24382c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private final double f24383c2;
    private Function derivative;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final double f24384r;
    private final double xStar;

    public CriticalDamping(double d, double d10, double d11, double d12) {
        this.f24382c1 = d;
        this.f24383c2 = d10;
        this.f24384r = d11;
        this.xStar = d12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ double lambda$derivative$0(double d) {
        double d10 = this.f24382c1;
        double d11 = this.f24384r;
        return Math.exp(d11 * d) * ((((d11 * d) + 1.0d) * this.f24383c2) + (d10 * d11));
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable, miuix.animation.function.Function
    public double apply(double d) {
        return (Math.exp(this.f24384r * d) * ((this.f24383c2 * d) + this.f24382c1)) + this.xStar;
    }

    @Override // miuix.animation.function.Damping, miuix.animation.function.Differentiable
    public Function derivative() {
        if (this.derivative == null) {
            this.derivative = new Function() { // from class: mh.a
                @Override // miuix.animation.function.Function
                public final double apply(double d) {
                    return this.f24165a.lambda$derivative$0(d);
                }
            };
        }
        return this.derivative;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "CriticalDamping{c1=%.3f c2=%.3f r=%.3f x*=%.3f}", Double.valueOf(this.f24382c1), Double.valueOf(this.f24383c2), Double.valueOf(this.f24384r), Double.valueOf(this.xStar));
    }
}
