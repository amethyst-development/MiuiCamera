package l5;

import A.C0542c0;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23698a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f23699c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f23700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2882b f23701g;

    public m(C2882b c2882b, float f10, boolean z4, float f11, float f12, float f13, boolean z7, boolean z10) {
        this.f23701g = c2882b;
        this.f23698a = f10;
        this.b = z4;
        this.f23699c = f11;
        this.d = f12;
        this.e = f13;
        this.f23700f = z7;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        C2882b c2882b = this.f23701g;
        c2882b.f23657c.n(interpolation);
        float f11 = this.f23698a;
        float fD = C0542c0.d(0.0f, f11, interpolation, f11);
        float f12 = this.e;
        boolean z4 = this.f23700f;
        c2882b.a(this.f23699c, fD, fD, this.b, z4, this.d, 0.0f, f12);
        c2882b.f23658f.n(interpolation);
        c2882b.invalidateSelf();
        return interpolation;
    }
}
