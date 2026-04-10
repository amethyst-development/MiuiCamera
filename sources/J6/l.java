package J6;

import J6.m;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;
import z6.InterfaceC3759t;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends m.a implements InterfaceC3759t, Iterable<l> {
    public abstract l A(String str);

    public String B() {
        return null;
    }

    public int g() {
        return h();
    }

    public int h() {
        return 0;
    }

    public long i() {
        return j();
    }

    @Override // java.lang.Iterable
    public final Iterator<l> iterator() {
        return r();
    }

    public long j() {
        return 0L;
    }

    public abstract String l();

    public BigInteger m() {
        return BigInteger.ZERO;
    }

    public byte[] n() throws IOException {
        return null;
    }

    public BigDecimal o() {
        return BigDecimal.ZERO;
    }

    public abstract <T extends l> T p();

    public double q() {
        return 0.0d;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Iterator<?>, java.util.Iterator<J6.l> */
    public Iterator<l> r() {
        return b7.i.f11434c;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Iterator<?>, java.util.Iterator<java.util.Map$Entry<java.lang.String, J6.l>> */
    public Iterator<Map.Entry<String, l>> s() {
        return b7.i.f11434c;
    }

    public int size() {
        return 0;
    }

    public l t(String str) {
        return null;
    }

    public abstract String toString();

    public abstract W6.m u();

    public boolean v(String str) {
        return t(str) != null;
    }

    public boolean w(String str) {
        l lVarT = t(str);
        return (lVarT == null || lVarT.u() == W6.m.e) ? false : true;
    }

    public final boolean x() {
        return u() == W6.m.f9823f;
    }

    public final boolean y() {
        return u() == W6.m.f9826i;
    }

    public Number z() {
        return null;
    }
}
