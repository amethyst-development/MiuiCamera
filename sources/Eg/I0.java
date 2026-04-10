package Eg;

import cf.AbstractC1446c;

/* JADX INFO: loaded from: classes6.dex */
public final class I0<U, T extends U> extends Jg.t<T> implements Runnable {
    public final long e;

    public I0(long j10, AbstractC1446c abstractC1446c) {
        super(abstractC1446c, abstractC1446c.getContext());
        this.e = j10;
    }

    @Override // Eg.u0
    public final String W() {
        return super.W() + "(timeMillis=" + this.e + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String strD;
        O oC = Q.c(this.f2443c);
        S s9 = oC instanceof S ? (S) oC : null;
        long j10 = this.e;
        if (s9 != null) {
            int i10 = Dg.a.d;
            Ag.d.q(j10, Dg.c.f1987c);
            strD = s9.d();
            if (strD == null) {
                strD = V1.A.d(j10, "Timed out waiting for ", " ms");
            }
        }
        D(new H0(strD, this));
    }
}
