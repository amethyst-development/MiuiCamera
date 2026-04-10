package l5;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends Ui.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f23639a;

    public F(G g2) {
        this.f23639a = g2;
    }

    @Override // Ui.j, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        G g2 = this.f23639a;
        g2.d.n(interpolation);
        g2.f23657c.n(interpolation);
        p pVar = g2.f23658f;
        if (pVar.f22356o != 0) {
            pVar.n(interpolation);
        }
        g2.f23640Z.n(interpolation);
        g2.f23641a0.n(interpolation);
        g2.f23642b0.n(interpolation);
        g2.invalidateSelf();
        return interpolation;
    }
}
