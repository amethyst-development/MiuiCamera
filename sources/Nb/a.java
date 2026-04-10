package Nb;

import A.W;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5744a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5745c;

    public a(String featureName, String deviceRole, String str) {
        l.f(featureName, "featureName");
        l.f(deviceRole, "deviceRole");
        this.f5744a = featureName;
        this.b = deviceRole;
        this.f5745c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f5744a, aVar.f5744a) && l.a(this.b, aVar.b) && l.a(this.f5745c, aVar.f5745c);
    }

    public final int hashCode() {
        int iB = H2.b(this.f5744a.hashCode() * 31, 31, this.b);
        String str = this.f5745c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMultiLinkBeanForMiShotStart(featureName=");
        sb2.append(this.f5744a);
        sb2.append(", deviceRole=");
        sb2.append(this.b);
        sb2.append(", remote=");
        return W.h(sb2, this.f5745c, ")");
    }
}
