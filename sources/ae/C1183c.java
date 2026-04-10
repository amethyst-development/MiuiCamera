package ae;

/* JADX INFO: renamed from: ae.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1183c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile C1183c f10852c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f10853a;
    public byte[] b;

    public static C1183c a() {
        if (f10852c == null) {
            synchronized (C1183c.class) {
                try {
                    if (f10852c == null) {
                        f10852c = new C1183c();
                    }
                } finally {
                }
            }
        }
        return f10852c;
    }
}
