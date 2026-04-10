package V;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f8848a;

    public d(b bVar) {
        this.f8848a = bVar;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        b bVar = this.f8848a;
        bVar.f8842j = 1.0f - interpolation;
        bVar.invalidateSelf();
        return interpolation;
    }
}
