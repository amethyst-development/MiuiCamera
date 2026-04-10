package x4;

import A.W;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30001a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30002c;

    public b(String str, String str2, String str3) {
        this.f30001a = str;
        this.b = str2;
        this.f30002c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.f30001a, bVar.f30001a) && l.a(this.b, bVar.b) && l.a(this.f30002c, bVar.f30002c);
    }

    public final int hashCode() {
        int iHashCode = this.f30001a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f30002c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyBeautyClickCustomBean(featureName=");
        sb2.append(this.f30001a);
        sb2.append(", featureValue=");
        sb2.append((Object) this.b);
        sb2.append(", triggerMode=");
        return W.h(sb2, this.f30002c, ")");
    }
}
