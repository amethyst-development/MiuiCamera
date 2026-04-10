package B4;

import A.C0594m2;
import A.W;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1073a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1074c;
    public final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(int i10, String str, String str2, String str3) {
        this.f1073a = str;
        this.b = i10;
        this.f1074c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f1073a, aVar.f1073a) && this.b == aVar.b && l.a(this.f1074c, aVar.f1074c) && l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        int iA = C0594m2.a(this.b, this.f1073a.hashCode() * 31, 31);
        String str = this.f1074c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyActionBean(operateState=");
        sb2.append(this.f1073a);
        sb2.append(", mode=");
        sb2.append(this.b);
        sb2.append(", featureName=");
        sb2.append(this.f1074c);
        sb2.append(", functionValueOrControl=");
        return W.h(sb2, this.d, ")");
    }

    public a(int i10) {
        this(i10, "agent_capture", null, null);
    }
}
