package zd;

import A.C0594m2;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30758a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30759c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f30760f = 1.0f;

    public a(String str, String str2, int i10, int i11, int i12) {
        this.f30758a = str;
        this.b = str2;
        this.f30759c = i10;
        this.d = i11;
        this.e = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f30758a, aVar.f30758a) && l.a(this.b, aVar.b) && this.f30759c == aVar.f30759c && this.d == aVar.d && this.e == aVar.e && Float.compare(this.f30760f, aVar.f30760f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f30760f) + C0594m2.a(this.e, C0594m2.a(this.d, C0594m2.a(this.f30759c, H2.b(this.f30758a.hashCode() * 31, 31, this.b), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ColorBean(key=");
        sb2.append(this.f30758a);
        sb2.append(", name=");
        sb2.append(this.b);
        sb2.append(", r=");
        sb2.append(this.f30759c);
        sb2.append(", g=");
        sb2.append(this.d);
        sb2.append(", b=");
        sb2.append(this.e);
        sb2.append(", intensity=");
        return C0594m2.g(sb2, ")", this.f30760f);
    }
}
