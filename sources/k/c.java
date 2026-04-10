package k;

import A.C0594m2;
import V1.A;
import h.C2661c;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23122a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this.f23122a = 0;
    }

    public void a(int i10) throws C2661c {
    }

    public final void b(int i10) throws C2661c {
        int i11 = (~d()) & i10;
        if (i11 != 0) {
            throw new C2661c(C0594m2.h(new StringBuilder("The option bit(s) 0x"), " are invalid!", i11), 103);
        }
        a(i10);
    }

    public final boolean c(int i10) {
        return (this.f23122a & i10) != 0;
    }

    public abstract int d();

    public final void e(int i10, boolean z4) {
        int i11;
        if (z4) {
            i11 = i10 | this.f23122a;
        } else {
            i11 = (~i10) & this.f23122a;
        }
        this.f23122a = i11;
    }

    public final boolean equals(Object obj) {
        return this.f23122a == ((c) obj).f23122a;
    }

    public final int hashCode() {
        return this.f23122a;
    }

    public final String toString() {
        return A.b(this.f23122a, new StringBuilder("0x"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public c(int i10) throws C2661c {
        this.f23122a = 0;
        b(i10);
        b(i10);
        this.f23122a = i10;
    }
}
