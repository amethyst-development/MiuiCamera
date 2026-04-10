package l5;

import A.C0542c0;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends PathInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23702a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f23703c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f23704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2882b f23705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(C2882b c2882b, float f10, boolean z4, float f11, float f12, float f13, boolean z7, boolean z10) {
        super(0.2f, 1.8f, 0.5f, 0.8f);
        this.f23705g = c2882b;
        this.f23702a = f10;
        this.b = z4;
        this.f23703c = f11;
        this.d = f12;
        this.e = f13;
        this.f23704f = z7;
    }

    @Override // android.view.animation.PathInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        C2882b c2882b = this.f23705g;
        c2882b.f23657c.n(interpolation);
        float f11 = this.f23702a;
        float fD = C0542c0.d(0.0f, f11, interpolation, f11);
        float f12 = this.e;
        boolean z4 = this.f23704f;
        c2882b.a(this.f23703c, fD, fD, this.b, z4, this.d, 0.0f, f12);
        c2882b.f23658f.n(interpolation);
        c2882b.invalidateSelf();
        return interpolation;
    }
}
