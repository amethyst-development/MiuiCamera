package Tg;

import Vg.i;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public static final long[] e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rg.d f8689a;
    public final i.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8690c;
    public final long[] d;

    public f(Rg.d descriptor, i.a aVar) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f8689a = descriptor;
        this.b = aVar;
        int iE = descriptor.e();
        if (iE <= 64) {
            this.f8690c = iE != 64 ? (-1) << iE : 0L;
            this.d = e;
            return;
        }
        this.f8690c = 0L;
        int i10 = (iE - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((iE & 63) != 0) {
            jArr[i10 - 1] = (-1) << iE;
        }
        this.d = jArr;
    }
}
