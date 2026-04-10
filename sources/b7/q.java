package b7;

import A.W;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends t {
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f11447c;

    public q(String str, String str2) {
        this.b = str;
        this.f11447c = str2;
    }

    @Override // b7.t
    public final String a(String str) {
        return this.b + str + this.f11447c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[PreAndSuffixTransformer('");
        sb2.append(this.b);
        sb2.append("','");
        return W.h(sb2, this.f11447c, "')]");
    }
}
