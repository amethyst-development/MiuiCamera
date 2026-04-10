package Gb;

import A.W;
import A3.H2;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3085a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3086c;
    public final String d;

    public a(int i10, String key, String hasMove, String orientation) {
        l.f(key, "key");
        l.f(hasMove, "hasMove");
        l.f(orientation, "orientation");
        this.f3085a = i10;
        this.b = key;
        this.f3086c = hasMove;
        this.d = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3085a == aVar.f3085a && l.a(this.b, aVar.b) && l.a(this.f3086c, aVar.f3086c) && l.a(this.d, aVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + H2.b(H2.b(Integer.hashCode(this.f3085a) * 31, 31, this.b), 31, this.f3086c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyAiWatermarkBean(type=");
        sb2.append(this.f3085a);
        sb2.append(", key=");
        sb2.append(this.b);
        sb2.append(", hasMove=");
        sb2.append(this.f3086c);
        sb2.append(", orientation=");
        return W.h(sb2, this.d, ")");
    }
}
