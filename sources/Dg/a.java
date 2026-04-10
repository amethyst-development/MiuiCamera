package Dg;

import Ag.d;
import Cg.p;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Comparable<a> {
    public static final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f1984c;
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1985a;

    static {
        int i10 = b.f1986a;
        b = d.h(4611686018427387903L);
        f1984c = d.h(-4611686018427387903L);
    }

    public static final void a(StringBuilder sb2, int i10, int i11, int i12, String str, boolean z4) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append(NameUtil.PERIOD);
            String strB0 = p.b0(i12, String.valueOf(i11));
            int i13 = -1;
            int length = strB0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strB0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z4 || i15 >= 3) {
                sb2.append((CharSequence) strB0, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb2.append((CharSequence) strB0, 0, i15);
            }
        }
        sb2.append(str);
    }

    public static int b(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 >= 0 && (((int) j12) & 1) != 0) {
            int i10 = (((int) j10) & 1) - (((int) j11) & 1);
            return j10 < 0 ? -i10 : i10;
        }
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    public static final boolean c(long j10) {
        return j10 == b || j10 == f1984c;
    }

    public static final long e(long j10, c unit) {
        l.f(unit, "unit");
        if (j10 == b) {
            return Long.MAX_VALUE;
        }
        if (j10 == f1984c) {
            return Long.MIN_VALUE;
        }
        long j11 = j10 >> 1;
        c sourceUnit = (((int) j10) & 1) == 0 ? c.b : c.f1987c;
        l.f(sourceUnit, "sourceUnit");
        return unit.f1991a.convert(j11, sourceUnit.f1991a);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // java.lang.Comparable
    public final int compareTo(a aVar) {
        return b(this.f1985a, aVar.f1985a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f1985a == ((a) obj).f1985a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1985a);
    }

    public final String toString() {
        int i10;
        long j10;
        int i11;
        StringBuilder sb2;
        long j11 = this.f1985a;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == b) {
            return "Infinity";
        }
        if (j11 == f1984c) {
            return "-Infinity";
        }
        boolean z4 = j11 < 0;
        StringBuilder sb3 = new StringBuilder();
        if (z4) {
            sb3.append(NameUtil.HYPHEN);
        }
        if (j11 < 0) {
            j11 = ((long) (((int) j11) & 1)) + ((-(j11 >> 1)) << 1);
            int i12 = b.f1986a;
        }
        long jE = e(j11, c.f1989g);
        int iE = c(j11) ? 0 : (int) (e(j11, c.f1988f) % ((long) 24));
        int iE2 = c(j11) ? 0 : (int) (e(j11, c.e) % ((long) 60));
        int iE3 = c(j11) ? 0 : (int) (e(j11, c.d) % ((long) 60));
        if (c(j11)) {
            j10 = 0;
            i10 = 0;
        } else {
            i10 = (int) ((((int) j11) & 1) == 1 ? ((j11 >> 1) % ((long) 1000)) * ((long) 1000000) : (j11 >> 1) % ((long) 1000000000));
            j10 = 0;
        }
        boolean z7 = jE != j10;
        boolean z10 = iE != 0;
        boolean z11 = iE2 != 0;
        boolean z12 = (iE3 == 0 && i10 == 0) ? false : true;
        if (z7) {
            sb3.append(jE);
            sb3.append('d');
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (z10 || (z7 && (z11 || z12))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb3.append(' ');
            }
            sb3.append(iE);
            sb3.append('h');
            i11 = i13;
        }
        if (z11 || (z12 && (z10 || z7))) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb3.append(' ');
            }
            sb3.append(iE2);
            sb3.append('m');
            i11 = i14;
        }
        if (z12) {
            int i15 = i11 + 1;
            if (i11 > 0) {
                sb3.append(' ');
            }
            if (iE3 != 0 || z7 || z10 || z11) {
                sb2 = sb3;
                a(sb2, iE3, i10, 9, "s", false);
            } else if (i10 >= 1000000) {
                sb2 = sb3;
                a(sb3, i10 / 1000000, i10 % 1000000, 6, "ms", false);
            } else {
                sb2 = sb3;
                if (i10 >= 1000) {
                    a(sb2, i10 / 1000, i10 % 1000, 3, "us", false);
                } else {
                    sb2.append(i10);
                    sb2.append("ns");
                }
            }
            i11 = i15;
        } else {
            sb2 = sb3;
        }
        if (z4 && i11 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }
}
