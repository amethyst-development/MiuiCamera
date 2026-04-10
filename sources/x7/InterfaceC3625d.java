package x7;

/* JADX INFO: renamed from: x7.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC3625d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30005a = a.f30006a;

    /* JADX INFO: renamed from: x7.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f30006a = new a();
        public static final String b;

        static {
            String strB = Wb.f.b("ro.boot.product.theme_customize", "");
            kotlin.jvm.internal.l.e(strB, "get(...)");
            b = strB;
        }
    }

    StringBuilder a(StringBuilder sb2);
}
