package bg;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: bg.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class EnumC1399x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC1399x f11554c;
    public static final EnumC1399x d;
    public static final b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f11555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC1399x f11556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC1399x[] f11557h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC1400y f11558a;
    public final int b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1399x EF10;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1399x EF11;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1399x EF12;

    /* JADX INFO: renamed from: bg.x$a */
    public enum a extends EnumC1399x {
    }

    /* JADX INFO: renamed from: bg.x$b */
    public enum b extends EnumC1399x {
        @Override // bg.EnumC1399x
        public final boolean a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: bg.x$c */
    public enum c extends EnumC1399x {
        @Override // bg.EnumC1399x
        public final boolean a() {
            return false;
        }
    }

    /* JADX INFO: renamed from: bg.x$d */
    public enum d extends EnumC1399x {
        @Override // bg.EnumC1399x
        public final boolean a() {
            return false;
        }
    }

    static {
        EnumC1399x enumC1399x = new EnumC1399x("DOUBLE", 0, EnumC1400y.DOUBLE, 1);
        EnumC1399x enumC1399x2 = new EnumC1399x("FLOAT", 1, EnumC1400y.FLOAT, 5);
        EnumC1400y enumC1400y = EnumC1400y.LONG;
        EnumC1399x enumC1399x3 = new EnumC1399x("INT64", 2, enumC1400y, 0);
        EnumC1399x enumC1399x4 = new EnumC1399x("UINT64", 3, enumC1400y, 0);
        EnumC1400y enumC1400y2 = EnumC1400y.INT;
        EnumC1399x enumC1399x5 = new EnumC1399x("INT32", 4, enumC1400y2, 0);
        f11554c = enumC1399x5;
        EnumC1399x enumC1399x6 = new EnumC1399x("FIXED64", 5, enumC1400y, 1);
        EnumC1399x enumC1399x7 = new EnumC1399x("FIXED32", 6, enumC1400y2, 5);
        EnumC1399x enumC1399x8 = new EnumC1399x("BOOL", 7, EnumC1400y.BOOLEAN, 0);
        d = enumC1399x8;
        a aVar = new a("STRING", 8, EnumC1400y.STRING, 2);
        EnumC1400y enumC1400y3 = EnumC1400y.MESSAGE;
        b bVar = new b("GROUP", 9, enumC1400y3, 3);
        e = bVar;
        c cVar = new c("MESSAGE", 10, enumC1400y3, 2);
        f11555f = cVar;
        d dVar = new d("BYTES", 11, EnumC1400y.BYTE_STRING, 2);
        EnumC1399x enumC1399x9 = new EnumC1399x("UINT32", 12, enumC1400y2, 0);
        EnumC1399x enumC1399x10 = new EnumC1399x("ENUM", 13, EnumC1400y.ENUM, 0);
        f11556g = enumC1399x10;
        f11557h = new EnumC1399x[]{enumC1399x, enumC1399x2, enumC1399x3, enumC1399x4, enumC1399x5, enumC1399x6, enumC1399x7, enumC1399x8, aVar, bVar, cVar, dVar, enumC1399x9, enumC1399x10, new EnumC1399x("SFIXED32", 14, enumC1400y2, 5), new EnumC1399x("SFIXED64", 15, enumC1400y, 1), new EnumC1399x("SINT32", 16, enumC1400y2, 0), new EnumC1399x("SINT64", 17, enumC1400y, 0)};
    }

    public EnumC1399x(String str, int i10, EnumC1400y enumC1400y, int i11) {
        this.f11558a = enumC1400y;
        this.b = i11;
    }

    public static EnumC1399x valueOf(String str) {
        return (EnumC1399x) Enum.valueOf(EnumC1399x.class, str);
    }

    public static EnumC1399x[] values() {
        return (EnumC1399x[]) f11557h.clone();
    }

    public boolean a() {
        return !(this instanceof a);
    }
}
