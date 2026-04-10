package l5;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2882b f23694a;

    public i(C2882b c2882b) {
        this.f23694a = c2882b;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        C2882b c2882b = this.f23694a;
        c2882b.d.n(interpolation);
        c2882b.invalidateSelf();
        return interpolation;
    }
}
