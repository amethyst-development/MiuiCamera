package Nb;

import A.W;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5747a;
    public final String b;

    public c(String str, String str2) {
        this.f5747a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.f5747a, cVar.f5747a) && l.a(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f5747a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMultiLinkClickBean(featureName=");
        sb2.append(this.f5747a);
        sb2.append(", value=");
        return W.h(sb2, this.b, ")");
    }
}
