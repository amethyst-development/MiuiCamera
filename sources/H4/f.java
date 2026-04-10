package H4;

import A.C0542c0;
import A3.H2;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3304a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3305c;

    public f(String str, String newValue, int i10) {
        kotlin.jvm.internal.l.f(newValue, "newValue");
        this.f3304a = str;
        this.b = newValue;
        this.f3305c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.l.a(this.f3304a, fVar.f3304a) && kotlin.jvm.internal.l.a(this.b, fVar.b) && this.f3305c == fVar.f3305c;
    }

    public final int hashCode() {
        String str = this.f3304a;
        return Integer.hashCode(this.f3305c) + H2.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ManualParamClickBean(featureName=");
        sb2.append(this.f3304a);
        sb2.append(", newValue=");
        sb2.append(this.b);
        sb2.append(", motionEvent=");
        return C0542c0.k(sb2, ")", this.f3305c);
    }
}
