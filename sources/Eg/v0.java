package Eg;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ja.a f2488a;
    public static final Ja.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ja.a f2489c;
    public static final Ja.a d;
    public static final Ja.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0828c0 f2490f = new C0828c0(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0828c0 f2491g = new C0828c0(true);

    static {
        int i10 = 1;
        f2488a = new Ja.a("COMPLETING_ALREADY", i10);
        b = new Ja.a("COMPLETING_WAITING_CHILDREN", i10);
        f2489c = new Ja.a("COMPLETING_RETRY", i10);
        d = new Ja.a("TOO_LATE_TO_CANCEL", i10);
        e = new Ja.a("SEALED", i10);
    }

    public static r a() {
        r rVar = new r(true);
        rVar.R(null);
        return rVar;
    }

    public static final Object b(Object obj) {
        InterfaceC0846l0 interfaceC0846l0;
        C0848m0 c0848m0 = obj instanceof C0848m0 ? (C0848m0) obj : null;
        return (c0848m0 == null || (interfaceC0846l0 = c0848m0.f2473a) == null) ? obj : interfaceC0846l0;
    }
}
