package ag;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: ag.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1195b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f10861a;
    public final C1196c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10862c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1195b(C1196c c1196c, C1196c c1196c2, boolean z4) {
        if (c1196c == null) {
            a(1);
            throw null;
        }
        this.f10861a = c1196c;
        this.b = c1196c2;
        this.f10862c = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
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
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 10:
                objArr[0] = "segment";
                break;
            case 11:
            case 12:
                objArr[0] = TypedValues.Custom.S_STRING;
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i10 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i10 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                    objArr[1] = "asString";
                    break;
                case 15:
                case 16:
                    objArr[1] = "asFqNameString";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    break;
            }
        } else {
            objArr[1] = "asSingleFqName";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static C1195b e(String str, boolean z4) {
        String str2;
        if (str == null) {
            a(12);
            throw null;
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            str2 = "";
        } else {
            String strReplace = str.substring(0, iLastIndexOf).replace('/', NameUtil.PERIOD);
            str = str.substring(iLastIndexOf + 1);
            str2 = strReplace;
        }
        return new C1195b(new C1196c(str2), new C1196c(str), z4);
    }

    public static C1195b j(C1196c c1196c) {
        if (c1196c != null) {
            return new C1195b(c1196c.e(), c1196c.f());
        }
        a(0);
        throw null;
    }

    public final C1196c b() {
        C1196c c1196c = this.f10861a;
        boolean zD = c1196c.d();
        C1196c c1196c2 = this.b;
        if (zD) {
            if (c1196c2 != null) {
                return c1196c2;
            }
            a(9);
            throw null;
        }
        return new C1196c(c1196c.b() + "." + c1196c2.b());
    }

    public final String c() {
        C1196c c1196c = this.f10861a;
        boolean zD = c1196c.d();
        C1196c c1196c2 = this.b;
        if (zD) {
            return c1196c2.b();
        }
        String str = c1196c.b().replace(NameUtil.PERIOD, '/') + "/" + c1196c2.b();
        if (str != null) {
            return str;
        }
        a(14);
        throw null;
    }

    public final C1195b d(C1199f c1199f) {
        if (c1199f != null) {
            return new C1195b(g(), this.b.c(c1199f), this.f10862c);
        }
        a(8);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1195b.class != obj.getClass()) {
            return false;
        }
        C1195b c1195b = (C1195b) obj;
        return this.f10861a.equals(c1195b.f10861a) && this.b.equals(c1195b.b) && this.f10862c == c1195b.f10862c;
    }

    public final C1195b f() {
        C1196c c1196cE = this.b.e();
        if (c1196cE.d()) {
            return null;
        }
        return new C1195b(g(), c1196cE, this.f10862c);
    }

    public final C1196c g() {
        C1196c c1196c = this.f10861a;
        if (c1196c != null) {
            return c1196c;
        }
        a(5);
        throw null;
    }

    public final C1196c h() {
        C1196c c1196c = this.b;
        if (c1196c != null) {
            return c1196c;
        }
        a(6);
        throw null;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f10862c).hashCode() + ((this.b.hashCode() + (this.f10861a.hashCode() * 31)) * 31);
    }

    public final C1199f i() {
        C1199f c1199fF = this.b.f();
        if (c1199fF != null) {
            return c1199fF;
        }
        a(7);
        throw null;
    }

    public final String toString() {
        boolean zD = this.f10861a.d();
        String strC = c();
        return zD ? "/".concat(strC) : strC;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1195b(C1196c c1196c, C1199f c1199f) {
        this(c1196c, C1196c.j(c1199f), false);
        if (c1196c == null) {
            a(3);
            throw null;
        }
        if (c1199f != null) {
        } else {
            a(4);
            throw null;
        }
    }
}
