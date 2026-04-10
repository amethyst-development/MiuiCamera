package lh;

import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23888a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f23889c;
    public double d;
    public d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f23890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f23891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f23892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f23893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public double f23894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23897m;

    public final boolean a() {
        if (this.e == null || this.f23896l) {
            return false;
        }
        if (this.f23897m) {
            this.f23896l = true;
            this.d = this.f23892h;
            this.f23889c = this.f23890f;
            return true;
        }
        this.b = AnimationUtils.currentAnimationTimeMillis();
        float fMin = Math.min((r3 - this.f23888a) / 1000.0f, 0.016f);
        float f10 = fMin != 0.0f ? fMin : 0.016f;
        this.f23888a = this.b;
        if (this.f23895k == 2) {
            d dVar = this.e;
            double d = this.f23894j;
            double d10 = this.f23892h;
            double d11 = this.f23893i;
            double d12 = f10;
            double d13 = ((1.0d - (dVar.f23887a * d12)) * d) + ((double) ((float) ((d10 - d11) * dVar.b * d12)));
            double d14 = (d12 * d13) + d11;
            this.d = d14;
            this.f23894j = d13;
            if (Math.abs(d14 - d10) < 1.0d) {
                this.f23897m = true;
            } else {
                this.f23893i = this.d;
            }
        } else {
            d dVar2 = this.e;
            double d15 = this.f23894j;
            double d16 = this.f23890f;
            double d17 = this.f23891g;
            double d18 = f10;
            double d19 = ((1.0d - (dVar2.f23887a * d18)) * d15) + ((double) ((float) ((d16 - d17) * dVar2.b * d18)));
            double d20 = (d18 * d19) + d17;
            this.f23889c = d20;
            this.f23894j = d19;
            if (Math.abs(d20 - d16) < 1.0d) {
                this.f23897m = true;
            } else {
                this.f23891g = this.f23889c;
            }
        }
        return true;
    }
}
