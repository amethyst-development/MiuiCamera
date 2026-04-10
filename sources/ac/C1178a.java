package ac;

/* JADX INFO: renamed from: ac.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1178a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10839a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10840c;
    public float d;
    public b e;

    public final boolean a(float f10, float f11) {
        float f12 = this.f10839a - f10;
        float f13 = this.b - f11;
        float f14 = this.f10840c - f10;
        float f15 = this.d - f11;
        float fSqrt = ((float) Math.sqrt((f13 * f13) + (f12 * f12))) + ((float) Math.sqrt((f15 * f15) + (f14 * f14)));
        b bVar = this.e;
        float f16 = bVar.f10841a;
        float f17 = bVar.b;
        return Math.abs(fSqrt - ((float) Math.sqrt((double) ((f17 * f17) + (f16 * f16))))) <= 0.1f;
    }

    public final void b(float f10, float f11, float f12, float f13) {
        this.f10839a = f10;
        this.b = f11;
        this.f10840c = f12;
        this.d = f13;
        this.e = new b(f10, f11, f12, f13);
    }
}
