package U4;

import A.W;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8771a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8772c;

    public a(String value, long j10, String str) {
        l.f(value, "value");
        this.f8771a = value;
        this.b = j10;
        this.f8772c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f8771a, aVar.f8771a) && this.b == aVar.b && l.a(this.f8772c, aVar.f8772c);
    }

    public final int hashCode() {
        return this.f8772c.hashCode() + j.d(this.f8771a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMiLiveMusicBean(value=");
        sb2.append(this.f8771a);
        sb2.append(", duration=");
        sb2.append(this.b);
        sb2.append(", musicType=");
        return W.h(sb2, this.f8772c, ")");
    }
}
