package l5;

/* JADX INFO: renamed from: l5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2884d extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2882b f23689a;

    public C2884d(C2882b c2882b) {
        this.f23689a = c2882b;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        C2882b c2882b = this.f23689a;
        c2882b.f23659g.n(interpolation);
        c2882b.invalidateSelf();
        return interpolation;
    }
}
