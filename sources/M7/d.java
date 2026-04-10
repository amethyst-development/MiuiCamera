package M7;

import A.C0644w3;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5183a;
    public final Throwable b;

    public d(int i10, Throwable th2) {
        super(C0644w3.i("HttpError: ", i10), th2);
        this.f5183a = i10;
        this.b = th2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f5183a == dVar.f5183a && l.a(this.b, dVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f5183a) * 31;
        Throwable th2 = this.b;
        return iHashCode + (th2 == null ? 0 : th2.hashCode());
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "HttpException(resultCode=" + this.f5183a + ", throwable=" + this.b + ')';
    }
}
