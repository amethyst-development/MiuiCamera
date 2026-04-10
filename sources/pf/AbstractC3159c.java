package pf;

import ef.C2271b;
import gf.C2650a;
import java.io.Serializable;
import qf.C3194a;

/* JADX INFO: renamed from: pf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3159c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27482a = new a();
    public static final AbstractC3157a b;

    /* JADX INFO: renamed from: pf.c$a */
    public static final class a extends AbstractC3159c implements Serializable {
        @Override // pf.AbstractC3159c
        public final int a(int i10) {
            return AbstractC3159c.b.a(i10);
        }

        @Override // pf.AbstractC3159c
        public final int b() {
            return AbstractC3159c.b.b();
        }

        @Override // pf.AbstractC3159c
        public final int c(int i10) {
            return AbstractC3159c.b.c(i10);
        }

        @Override // pf.AbstractC3159c
        public final int d(int i10) {
            return AbstractC3159c.b.d(i10);
        }
    }

    static {
        C2271b.f21688a.getClass();
        Integer num = C2650a.C0306a.f22289a;
        b = (num == null || num.intValue() >= 34) ? new C3194a() : new C3158b();
    }

    public abstract int a(int i10);

    public abstract int b();

    public int c(int i10) {
        return d(i10);
    }

    public int d(int i10) {
        int iB;
        int i11;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Random range is empty: [" + ((Object) 0) + ", " + Integer.valueOf(i10) + ").").toString());
        }
        if (i10 > 0 || i10 == Integer.MIN_VALUE) {
            if (((-i10) & i10) == i10) {
                return a(31 - Integer.numberOfLeadingZeros(i10));
            }
            do {
                iB = b() >>> 1;
                i11 = iB % i10;
            } while ((i10 - 1) + (iB - i11) < 0);
            return i11;
        }
        while (true) {
            int iB2 = b();
            if (iB2 >= 0 && iB2 < i10) {
                return iB2;
            }
        }
    }
}
