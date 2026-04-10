package l5;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends Ui.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f23638a;

    public E(G g2) {
        this.f23638a = g2;
    }

    @Override // Ui.j, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        G g2 = this.f23638a;
        g2.d.n(interpolation);
        g2.f23657c.n(interpolation);
        g2.f23658f.n(interpolation);
        g2.f23640Z.n(interpolation);
        g2.f23641a0.n(interpolation);
        g2.f23642b0.n(interpolation);
        g2.invalidateSelf();
        return interpolation;
    }
}
