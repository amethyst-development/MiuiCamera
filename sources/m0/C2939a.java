package m0;

import A.W;

/* JADX INFO: renamed from: m0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2939a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f23997a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23998c;
    public String d;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InnerTask{id=");
        sb2.append(this.f23997a);
        sb2.append(", path='");
        sb2.append(this.b);
        sb2.append("', startTime=");
        sb2.append(this.f23998c);
        sb2.append(", applicationId='");
        return W.h(sb2, this.d, "'}");
    }
}
