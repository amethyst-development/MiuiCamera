package b7;

import A.W;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends t {
    public final /* synthetic */ String b;

    public s(String str) {
        this.b = str;
    }

    @Override // b7.t
    public final String a(String str) {
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(this.b);
        return sbG.toString();
    }

    public final String toString() {
        return W.h(new StringBuilder("[SuffixTransformer('"), this.b, "')]");
    }
}
