package H4;

import A.S;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3302a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3303c;
    public final String d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(String featureName, Object obj, String str, String str2, boolean z4) {
        kotlin.jvm.internal.l.f(featureName, "featureName");
        this.f3302a = featureName;
        this.b = obj;
        this.f3303c = str;
        this.d = str2;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.l.a(this.f3302a, dVar.f3302a) && kotlin.jvm.internal.l.a(this.b, dVar.b) && kotlin.jvm.internal.l.a(this.f3303c, dVar.f3303c) && kotlin.jvm.internal.l.a(this.d, dVar.d) && this.e == dVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.f3302a.hashCode() * 31;
        Object obj = this.b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.f3303c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyCommonBean(featureName=");
        sb2.append(this.f3302a);
        sb2.append(", featureValue=");
        sb2.append(this.b);
        sb2.append(", triggerMode=");
        sb2.append(this.f3303c);
        sb2.append(", menuPlace=");
        sb2.append(this.d);
        sb2.append(", completedForCloneMode=");
        return S.j(sb2, this.e, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(String featureName, Object obj, String str, String str2) {
        this(featureName, obj, str, str2, false);
        kotlin.jvm.internal.l.f(featureName, "featureName");
    }
}
