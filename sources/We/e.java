package We;

import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Comparable<e> {
    public static final e e = new e(2, 2, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9906a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9907c;
    public final int d;

    public e(int i10, int i11, int i12) {
        this.f9906a = i10;
        this.b = i11;
        this.f9907c = i12;
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            this.d = (i10 << 16) + (i11 << 8) + i12;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + NameUtil.PERIOD + i11 + NameUtil.PERIOD + i12).toString());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(e eVar) {
        e other = eVar;
        kotlin.jvm.internal.l.f(other, "other");
        return this.d - other.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        return eVar != null && this.d == eVar.d;
    }

    public final int hashCode() {
        return this.d;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:int:IGET), (wrap:char:SGET), (wrap:int:IGET), (wrap:char:SGET), (wrap:int:IGET) */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9906a);
        sb2.append(NameUtil.PERIOD);
        sb2.append(this.b);
        sb2.append(NameUtil.PERIOD);
        sb2.append(this.f9907c);
        return sb2.toString();
    }
}
