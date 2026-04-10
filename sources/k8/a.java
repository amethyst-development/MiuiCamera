package k8;

import A.N;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23285a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23286c;
    public int d = 0;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MpEntry{attribute=");
        sb2.append(this.f23285a);
        sb2.append(", size=");
        sb2.append(this.b);
        sb2.append(", offset=");
        sb2.append(this.f23286c);
        sb2.append(", dependentImages=");
        return N.h(sb2, this.d, '}');
    }
}
