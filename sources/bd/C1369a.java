package bd;

import A.W;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1369a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11492a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11493c;
    public final String d;

    public C1369a(String str, String str2, String str3, String str4) {
        this.f11492a = str;
        this.b = str2;
        this.f11493c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369a)) {
            return false;
        }
        C1369a c1369a = (C1369a) obj;
        return l.a(this.f11492a, c1369a.f11492a) && l.a(this.b, c1369a.b) && l.a(this.f11493c, c1369a.f11493c) && l.a(this.d, c1369a.d);
    }

    public final int hashCode() {
        int iHashCode = this.f11492a.hashCode() * 31;
        String str = this.b;
        int iB = H2.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f11493c);
        String str2 = this.d;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMimojiClickBean(operateState=");
        sb2.append(this.f11492a);
        sb2.append(", featureName=");
        sb2.append(this.b);
        sb2.append(", defaultCategory=");
        sb2.append(this.f11493c);
        sb2.append(", getConfigPath=");
        return W.h(sb2, this.d, ")");
    }
}
