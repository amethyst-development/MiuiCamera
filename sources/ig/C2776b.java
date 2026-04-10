package ig;

import ag.C1195b;
import ag.C1196c;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: ig.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2776b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22780a;

    public C2776b(String str) {
        if (str != null) {
            this.f22780a = str;
        } else {
            a(5);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i10 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i10 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static C2776b b(C1195b c1195b) {
        if (c1195b == null) {
            a(1);
            throw null;
        }
        C1196c c1196cG = c1195b.g();
        String strReplace = c1195b.h().b().replace(NameUtil.PERIOD, '$');
        if (c1196cG.d()) {
            return new C2776b(strReplace);
        }
        return new C2776b(c1196cG.b().replace(NameUtil.PERIOD, '/') + "/" + strReplace);
    }

    public static C2776b c(C1196c c1196c) {
        if (c1196c != null) {
            return new C2776b(c1196c.b().replace(NameUtil.PERIOD, '/'));
        }
        a(2);
        throw null;
    }

    public static C2776b d(String str) {
        if (str != null) {
            return new C2776b(str);
        }
        a(0);
        throw null;
    }

    public final String e() {
        String str = this.f22780a;
        if (str != null) {
            return str;
        }
        a(8);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2776b.class != obj.getClass()) {
            return false;
        }
        return this.f22780a.equals(((C2776b) obj).f22780a);
    }

    public final int hashCode() {
        return this.f22780a.hashCode();
    }

    public final String toString() {
        return this.f22780a;
    }
}
