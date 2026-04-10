package L8;

import A.C0542c0;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4814a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4815c;
    public final double d;

    public b(int i10, int i11, int i12, double d) {
        this.f4814a = i10;
        this.b = i11;
        this.f4815c = i12;
        this.d = d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4814a);
        sb2.append("年");
        int i10 = this.b;
        sb2.append(i10 < 0 ? "闰" : "");
        sb2.append(M8.a.d[Math.abs(i10)]);
        sb2.append("月(");
        return C0542c0.k(sb2, "天)", this.f4815c);
    }
}
