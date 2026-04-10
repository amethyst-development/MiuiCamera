package zd;

import A.W;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30763a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30764c;
    public final String d;

    public c(String str, String str2, String str3, String str4) {
        this.f30763a = str;
        this.b = str2;
        this.f30764c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.f30763a, cVar.f30763a) && l.a(this.b, cVar.b) && l.a(this.f30764c, cVar.f30764c) && l.a(this.d, cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + H2.b(H2.b(this.f30763a.hashCode() * 31, 31, this.b), 31, this.f30764c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MasterCategoryBean(key=");
        sb2.append(this.f30763a);
        sb2.append(", name=");
        sb2.append(this.b);
        sb2.append(", iconPath=");
        sb2.append(this.f30764c);
        sb2.append(", selectedIconPath=");
        return W.h(sb2, this.d, ")");
    }
}
