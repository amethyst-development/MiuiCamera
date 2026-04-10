package z6;

/* JADX INFO: renamed from: z6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3751l {
    NOT_AVAILABLE(null, -1),
    START_OBJECT("{", 1),
    END_OBJECT("}", 2),
    START_ARRAY("[", 3),
    END_ARRAY("]", 4),
    FIELD_NAME(null, 5),
    VALUE_EMBEDDED_OBJECT(null, 12),
    VALUE_STRING(null, 6),
    VALUE_NUMBER_INT(null, 7),
    VALUE_NUMBER_FLOAT(null, 8),
    VALUE_TRUE(com.xiaomi.onetrack.util.a.f20365i, 9),
    VALUE_FALSE("false", 10),
    VALUE_NULL("null", 11);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30632a;
    public final char[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f30633c;
    public final int d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30636h;

    EnumC3751l(String str, int i10) {
        boolean z4 = false;
        if (str == null) {
            this.f30632a = null;
            this.b = null;
            this.f30633c = null;
        } else {
            this.f30632a = str;
            char[] charArray = str.toCharArray();
            this.b = charArray;
            int length = charArray.length;
            this.f30633c = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.f30633c[i11] = (byte) this.b[i11];
            }
        }
        this.d = i10;
        if (i10 != 10) {
        }
        this.f30635g = i10 == 7 || i10 == 8;
        boolean z7 = i10 == 1 || i10 == 3;
        this.e = z7;
        boolean z10 = i10 == 2 || i10 == 4;
        this.f30634f = z10;
        if (!z7 && !z10 && i10 != 5 && i10 != -1) {
            z4 = true;
        }
        this.f30636h = z4;
    }
}
