package b7;

import A.W;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends t {
    public final /* synthetic */ String b;

    public r(String str) {
        this.b = str;
    }

    @Override // b7.t
    public final String a(String str) {
        return W.h(new StringBuilder(), this.b, str);
    }

    public final String toString() {
        return W.h(new StringBuilder("[PrefixTransformer('"), this.b, "')]");
    }
}
