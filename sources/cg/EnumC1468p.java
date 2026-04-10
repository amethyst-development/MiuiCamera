package cg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cg.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class EnumC1468p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11933a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1468p[] f11934c;

    /* JADX INFO: renamed from: cg.p$a */
    public static final class a extends EnumC1468p {
        public a() {
            super("HTML", 1);
        }

        @Override // cg.EnumC1468p
        public final String a(String string) {
            kotlin.jvm.internal.l.f(string, "string");
            return Cg.m.N(Cg.m.N(string, "<", "&lt;"), ">", "&gt;");
        }
    }

    /* JADX INFO: renamed from: cg.p$b */
    public static final class b extends EnumC1468p {
        public b() {
            super("PLAIN", 0);
        }

        @Override // cg.EnumC1468p
        public final String a(String string) {
            kotlin.jvm.internal.l.f(string, "string");
            return string;
        }
    }

    static {
        b bVar = new b();
        f11933a = bVar;
        a aVar = new a();
        b = aVar;
        f11934c = new EnumC1468p[]{bVar, aVar};
    }

    public EnumC1468p() {
        throw null;
    }

    public static EnumC1468p valueOf(String str) {
        return (EnumC1468p) Enum.valueOf(EnumC1468p.class, str);
    }

    public static EnumC1468p[] values() {
        return (EnumC1468p[]) f11934c.clone();
    }

    public abstract String a(String str);
}
