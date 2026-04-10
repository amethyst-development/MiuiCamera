package ag;

import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import lf.l;

/* JADX INFO: renamed from: ag.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1197d {
    public static final C1199f e = C1199f.i("<root>");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f10865f = Pattern.compile(ab.f20373a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f10866g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10867a;
    public transient C1196c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C1197d f10868c;
    public transient C1199f d;

    /* JADX INFO: renamed from: ag.d$a */
    public static class a implements l<String, C1199f> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final C1199f invoke(String str) {
            return C1199f.e(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1197d(String str, C1196c c1196c) {
        if (str == null) {
            a(0);
            throw null;
        }
        if (c1196c == null) {
            a(1);
            throw null;
        }
        this.f10867a = str;
        this.b = c1196c;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i11 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public final C1197d b(C1199f c1199f) {
        String strB;
        if (c1199f == null) {
            a(9);
            throw null;
        }
        String str = this.f10867a;
        if (str.isEmpty()) {
            strB = c1199f.b();
        } else {
            strB = str + "." + c1199f.b();
        }
        return new C1197d(strB, this, c1199f);
    }

    public final void c() {
        String str = this.f10867a;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.d = C1199f.e(str.substring(iLastIndexOf + 1));
            this.f10868c = new C1197d(str.substring(0, iLastIndexOf));
        } else {
            this.d = C1199f.e(str);
            this.f10868c = C1196c.f10863c.i();
        }
    }

    public final boolean d() {
        if (this.b == null) {
            String str = this.f10867a;
            if (str == null) {
                a(4);
                throw null;
            }
            if (str.indexOf(60) >= 0) {
                return false;
            }
        }
        return true;
    }

    public final List<C1199f> e() {
        List<C1199f> listEmptyList;
        String str = this.f10867a;
        if (str.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            String[] strArrSplit = f10865f.split(str);
            kotlin.jvm.internal.l.f(strArrSplit, "<this>");
            a transform = f10866g;
            kotlin.jvm.internal.l.f(transform, "transform");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str2 : strArrSplit) {
                arrayList.add(C1199f.e(str2));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList != null) {
            return listEmptyList;
        }
        a(14);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1197d) && this.f10867a.equals(((C1197d) obj).f10867a);
    }

    public final C1199f f() {
        C1199f c1199f = this.d;
        if (c1199f != null) {
            if (c1199f != null) {
                return c1199f;
            }
            a(10);
            throw null;
        }
        if (this.f10867a.isEmpty()) {
            throw new IllegalStateException("root");
        }
        c();
        C1199f c1199f2 = this.d;
        if (c1199f2 != null) {
            return c1199f2;
        }
        a(11);
        throw null;
    }

    public final C1196c g() {
        C1196c c1196c = this.b;
        if (c1196c == null) {
            C1196c c1196c2 = new C1196c(this);
            this.b = c1196c2;
            return c1196c2;
        }
        if (c1196c != null) {
            return c1196c;
        }
        a(5);
        throw null;
    }

    public final int hashCode() {
        return this.f10867a.hashCode();
    }

    public final String toString() {
        String strB = this.f10867a;
        if (strB.isEmpty()) {
            strB = e.b();
        }
        if (strB != null) {
            return strB;
        }
        a(17);
        throw null;
    }

    public C1197d(String str) {
        if (str != null) {
            this.f10867a = str;
        } else {
            a(2);
            throw null;
        }
    }

    public C1197d(String str, C1197d c1197d, C1199f c1199f) {
        if (str != null) {
            this.f10867a = str;
            this.f10868c = c1197d;
            this.d = c1199f;
            return;
        }
        a(3);
        throw null;
    }
}
