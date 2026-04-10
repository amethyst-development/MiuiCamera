package g8;

import A.N;
import f8.C2347b;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Comparable<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22221a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22222c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(C2347b.e eVar, int i10) {
        this.f22221a = i10;
        this.b = eVar != null ? eVar.f22121a : -1;
        String str = eVar != null ? eVar.b : null;
        this.f22222c = str == null ? "IFD " : str;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d other = dVar;
        l.f(other, "other");
        int iH = l.h(this.b, other.b);
        if (iH != 0) {
            return iH;
        }
        int iH2 = l.h(this.f22221a, other.f22221a);
        return iH2 != 0 ? iH2 : this.f22222c.compareTo(other.f22222c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("0X");
        int i10 = this.b;
        sb2.append(Integer.toHexString(i10));
        sb2.append('(');
        sb2.append(i10);
        sb2.append(")_");
        sb2.append(this.f22222c);
        sb2.append(NameUtil.USCORE);
        return N.h(sb2, this.f22221a, ' ');
    }

    public d(int i10, int i11, String str) {
        this.f22221a = i10;
        this.b = i11;
        this.f22222c = str;
    }
}
