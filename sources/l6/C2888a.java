package l6;

import kotlin.jvm.internal.l;
import o6.C3096b;
import o6.C3097c;

/* JADX INFO: renamed from: l6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2888a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3096b f23831a;
    public final C3097c b;

    public C2888a(C3096b c3096b, C3097c c3097c) {
        this.f23831a = c3096b;
        this.b = c3097c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2888a)) {
            return false;
        }
        C2888a c2888a = (C2888a) obj;
        return l.a(this.f23831a, c2888a.f23831a) && l.a(this.b, c2888a.b);
    }

    public final int hashCode() {
        C3096b c3096b = this.f23831a;
        int iHashCode = (c3096b == null ? 0 : c3096b.hashCode()) * 31;
        C3097c c3097c = this.b;
        return iHashCode + (c3097c != null ? c3097c.hashCode() : 0);
    }

    public final String toString() {
        return "CoderData(liveShotProp=" + this.f23831a + ", cameraProp=" + this.b + ')';
    }
}
