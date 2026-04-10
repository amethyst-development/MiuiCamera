package dd;

import A.S;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: dd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2237a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21518a;
    public final boolean b;

    public C2237a(String flashMode, boolean z4) {
        l.f(flashMode, "flashMode");
        this.f21518a = flashMode;
        this.b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237a)) {
            return false;
        }
        C2237a c2237a = (C2237a) obj;
        return l.a(this.f21518a, c2237a.f21518a) && this.b == c2237a.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + j.e(this.f21518a.hashCode() * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MFunArMimoji2Bean(flashMode=");
        sb2.append(this.f21518a);
        sb2.append(", isCapture=false, isBluetoothScoOn=");
        return S.j(sb2, this.b, ")");
    }
}
