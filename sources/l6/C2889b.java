package l6;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: l6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2889b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2891d f23832a;
    public final InterfaceC2890c b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2889b() {
        this(null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2889b)) {
            return false;
        }
        C2889b c2889b = (C2889b) obj;
        return l.a(this.f23832a, c2889b.f23832a) && l.a(this.b, c2889b.b);
    }

    public final int hashCode() {
        InterfaceC2891d interfaceC2891d = this.f23832a;
        int iHashCode = (interfaceC2891d == null ? 0 : interfaceC2891d.hashCode()) * 31;
        InterfaceC2890c interfaceC2890c = this.b;
        return iHashCode + (interfaceC2890c != null ? interfaceC2890c.hashCode() : 0);
    }

    public final String toString() {
        return "DecodeInfo(coderData=" + this.f23832a + ", decodePlugin=" + this.b + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C2889b(InterfaceC2891d interfaceC2891d, InterfaceC2890c interfaceC2890c) {
        this.f23832a = interfaceC2891d;
        this.b = interfaceC2890c;
    }
}
