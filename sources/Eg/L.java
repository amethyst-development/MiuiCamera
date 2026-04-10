package Eg;

/* JADX INFO: loaded from: classes6.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O f2435a;

    static {
        String property;
        Fg.g gVar;
        int i10 = Jg.w.f4125a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            Lg.c cVar = X.f2441a;
            Fg.g gVar2 = Jg.p.f4119a;
            gVar2.getClass();
            gVar = !(gVar2 instanceof O) ? K.f2433h : gVar2;
        } else {
            gVar = K.f2433h;
        }
        f2435a = gVar;
    }
}
