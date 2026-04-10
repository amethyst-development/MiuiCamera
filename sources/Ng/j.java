package Ng;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    public static final Ja.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ja.a f5887c;
    public static final Ja.a d;
    public static final Ja.a e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f5886a = bc.f.r("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5888f = bc.f.r("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12);

    static {
        int i10 = 1;
        b = new Ja.a("PERMIT", i10);
        f5887c = new Ja.a("TAKEN", i10);
        d = new Ja.a("BROKEN", i10);
        e = new Ja.a("CANCELLED", i10);
    }
}
