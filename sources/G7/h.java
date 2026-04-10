package G7;

import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3078a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3079c;

    public h(String item, String ruleId, String version) {
        l.f(item, "item");
        l.f(ruleId, "ruleId");
        l.f(version, "version");
        this.f3078a = item;
        this.b = ruleId;
        this.f3079c = version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return l.a(this.f3078a, hVar.f3078a) && l.a(this.b, hVar.b) && l.a(this.f3079c, hVar.f3079c);
    }

    public final int hashCode() {
        return this.f3079c.hashCode() + H2.b(this.f3078a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ItemInfo(item=");
        sb2.append(this.f3078a);
        sb2.append(", ruleId=");
        sb2.append(this.b);
        sb2.append(", version=");
        return androidx.appcompat.widget.a.h(sb2, this.f3079c, ')');
    }
}
