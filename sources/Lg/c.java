package Lg;

import Eg.C;
import Jg.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends f {
    public static final c b;

    static {
        int i10 = i.f5012c;
        int i11 = i.d;
        long j10 = i.e;
        String str = i.f5011a;
        c cVar = new c();
        cVar.f5008a = new a(i10, i11, str, j10);
        b = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // Eg.C
    public final C limitedParallelism(int i10, String str) {
        Jg.i.d(i10);
        return i10 >= i.f5012c ? str != null ? new q(this, str) : this : super.limitedParallelism(i10, str);
    }

    @Override // Eg.C
    public final String toString() {
        return "Dispatchers.Default";
    }
}
