package Fa;

import A.M;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ea.a f2833a;
    public Ea.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ea.a f2834c;
    public Ea.a d;

    public static float a(float f10, float f11) {
        return (f10 + f11) / 2.0f;
    }

    public final Ea.a b(double d) {
        Ea.a aVar = this.f2833a;
        double d10 = aVar.f2216a;
        Ea.a aVar2 = this.b;
        double d11 = aVar2.f2216a;
        Ea.a aVar3 = this.f2834c;
        double d12 = aVar3.f2216a;
        double d13 = 1.0d - d;
        double dPow = Math.pow(d13, 2.0d) * d10;
        double d14 = d * 2.0d * d13;
        float fPow = (float) ((d11 * d14) + dPow + (Math.pow(d, 2.0d) * d12));
        double d15 = aVar.b;
        double d16 = aVar2.b;
        float fPow2 = (float) ((Math.pow(d, 2.0d) * aVar3.b) + (d14 * d16) + (Math.pow(d13, 2.0d) * d15));
        double d17 = aVar.f2217c;
        return new Ea.a(fPow, fPow2, (float) M.b(aVar3.f2217c, d17, d, d17));
    }
}
