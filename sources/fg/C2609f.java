package fg;

import ag.C1195b;

/* JADX INFO: renamed from: fg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2609f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1195b f22161a;
    public final int b;

    public C2609f(C1195b c1195b, int i10) {
        this.f22161a = c1195b;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2609f)) {
            return false;
        }
        C2609f c2609f = (C2609f) obj;
        return kotlin.jvm.internal.l.a(this.f22161a, c2609f.f22161a) && this.b == c2609f.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f22161a.hashCode() * 31);
    }

    public final String toString() {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (true) {
            i10 = this.b;
            if (i11 >= i10) {
                break;
            }
            sb2.append("kotlin/Array<");
            i11++;
        }
        sb2.append(this.f22161a);
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(">");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
