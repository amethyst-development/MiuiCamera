package T;

import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8495a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f8496c;
    public a d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this(0, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f8495a == cVar.f8495a && this.b == cVar.b && l.a(this.f8496c, cVar.f8496c) && l.a(this.d, cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.f8496c.hashCode() + j.e(Integer.hashCode(this.f8495a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "FragmentInfo(fragmentId=" + this.f8495a + ", visible=" + this.b + ", exclusionUiDetail=" + this.f8496c + ", configItem=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public c(int i10) {
        this(i10, true, 12);
    }

    public c(int i10, boolean z4, int i11) {
        i10 = (i11 & 1) != 0 ? 0 : i10;
        z4 = (i11 & 2) != 0 ? true : z4;
        b bVar = new b();
        a aVar = new a(0, 0, 0, true, true, true);
        this.f8495a = i10;
        this.b = z4;
        this.f8496c = bVar;
        this.d = aVar;
    }
}
