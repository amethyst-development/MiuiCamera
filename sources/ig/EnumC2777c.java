package ig;

import ag.C1196c;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.onetrack.api.am;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.xmlbeans.XmlErrorCodes;
import yf.k;

/* JADX INFO: renamed from: ig.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public enum EnumC2777c {
    BOOLEAN(k.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(k.CHAR, "char", "C", "java.lang.Character"),
    BYTE(k.BYTE, "byte", am.f19820a, "java.lang.Byte"),
    SHORT(k.SHORT, "short", ExifInterface.LATITUDE_SOUTH, "java.lang.Short"),
    INT(k.INT, XmlErrorCodes.INT, "I", "java.lang.Integer"),
    FLOAT(k.FLOAT, "float", "F", "java.lang.Float"),
    LONG(k.LONG, XmlErrorCodes.LONG, "J", "java.lang.Long"),
    DOUBLE(k.DOUBLE, XmlErrorCodes.DOUBLE, "D", "java.lang.Double");


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashSet f22788m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HashMap f22789n = new HashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumMap f22790o = new EnumMap(k.class);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final HashMap f22791p = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f22793a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22794c;
    public final C1196c d;

    static {
        for (EnumC2777c enumC2777c : values()) {
            f22788m.add(enumC2777c.f());
            f22789n.put(enumC2777c.b, enumC2777c);
            f22790o.put(enumC2777c.e(), enumC2777c);
            f22791p.put(enumC2777c.c(), enumC2777c);
        }
    }

    EnumC2777c(k kVar, String str, String str2, String str3) {
        if (kVar == null) {
            a(6);
            throw null;
        }
        this.f22793a = kVar;
        this.b = str;
        this.f22794c = str2;
        this.d = new C1196c(str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 2 && i10 != 4) {
            switch (i10) {
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 2 && i10 != 4) {
            switch (i10) {
                case 10:
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "name";
                break;
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 3:
                objArr[0] = "type";
                break;
            case 5:
            case 8:
                objArr[0] = "desc";
                break;
            case 6:
                objArr[0] = "primitiveType";
                break;
            case 9:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "className";
                break;
        }
        if (i10 != 2 && i10 != 4) {
            switch (i10) {
                case 10:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 11:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 12:
                    objArr[1] = "getDesc";
                    break;
                case 13:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i10) {
            case 1:
            case 3:
                objArr[2] = "get";
                break;
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            case 5:
                objArr[2] = "getByDesc";
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 4) {
            switch (i10) {
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static EnumC2777c b(String str) {
        EnumC2777c enumC2777c = (EnumC2777c) f22789n.get(str);
        if (enumC2777c != null) {
            return enumC2777c;
        }
        throw new AssertionError("Non-primitive type name passed: ".concat(str));
    }

    public final String c() {
        String str = this.f22794c;
        if (str != null) {
            return str;
        }
        a(12);
        throw null;
    }

    public final k e() {
        k kVar = this.f22793a;
        if (kVar != null) {
            return kVar;
        }
        a(10);
        throw null;
    }

    public final C1196c f() {
        C1196c c1196c = this.d;
        if (c1196c != null) {
            return c1196c;
        }
        a(13);
        throw null;
    }
}
