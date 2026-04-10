package z6;

import java.io.Serializable;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: z6.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3760u implements Comparable<C3760u>, Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3760u f30645g = new C3760u(0, 0, null, null, null, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30646a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30647c;
    public final String d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f30648f;

    public C3760u(int i10, int i11, String str, String str2, String str3, int i12) {
        this.f30646a = i10;
        this.b = i11;
        this.f30647c = i12;
        this.f30648f = str;
        this.d = str2 == null ? "" : str2;
        this.e = str3 == null ? "" : str3;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(C3760u c3760u) {
        C3760u c3760u2 = c3760u;
        if (c3760u2 == this) {
            return 0;
        }
        int iCompareTo = this.d.compareTo(c3760u2.d);
        return (iCompareTo == 0 && (iCompareTo = this.e.compareTo(c3760u2.e)) == 0 && (iCompareTo = this.f30646a - c3760u2.f30646a) == 0 && (iCompareTo = this.b - c3760u2.b) == 0) ? this.f30647c - c3760u2.f30647c : iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C3760u.class) {
            return false;
        }
        C3760u c3760u = (C3760u) obj;
        return c3760u.f30646a == this.f30646a && c3760u.b == this.b && c3760u.f30647c == this.f30647c && c3760u.e.equals(this.e) && c3760u.d.equals(this.d);
    }

    public final int hashCode() {
        return this.e.hashCode() ^ (((this.d.hashCode() + this.f30646a) - this.b) + this.f30647c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f30646a);
        sb2.append(NameUtil.PERIOD);
        sb2.append(this.b);
        sb2.append(NameUtil.PERIOD);
        sb2.append(this.f30647c);
        String str = this.f30648f;
        if (str != null && str.length() > 0) {
            sb2.append(NameUtil.HYPHEN);
            sb2.append(str);
        }
        return sb2.toString();
    }
}
