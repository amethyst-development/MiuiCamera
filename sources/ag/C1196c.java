package ag;

/* JADX INFO: renamed from: ag.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1196c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1196c f10863c = new C1196c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1197d f10864a;
    public transient C1196c b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1196c(String str) {
        if (str != null) {
            this.f10864a = new C1197d(str, this);
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            case 8:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static C1196c j(C1199f c1199f) {
        if (c1199f == null) {
            a(13);
            throw null;
        }
        if (c1199f != null) {
            return new C1196c(new C1197d(c1199f.b(), f10863c.i(), c1199f));
        }
        C1197d.a(16);
        throw null;
    }

    public final String b() {
        String str = this.f10864a.f10867a;
        if (str != null) {
            return str;
        }
        C1197d.a(4);
        throw null;
    }

    public final C1196c c(C1199f c1199f) {
        if (c1199f != null) {
            return new C1196c(this.f10864a.b(c1199f), this);
        }
        a(8);
        throw null;
    }

    public final boolean d() {
        return this.f10864a.f10867a.isEmpty();
    }

    public final C1196c e() {
        C1196c c1196c = this.b;
        if (c1196c != null) {
            if (c1196c != null) {
                return c1196c;
            }
            a(6);
            throw null;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        C1197d c1197d = this.f10864a;
        C1197d c1197d2 = c1197d.f10868c;
        if (c1197d2 == null) {
            if (c1197d.f10867a.isEmpty()) {
                throw new IllegalStateException("root");
            }
            c1197d.c();
            c1197d2 = c1197d.f10868c;
            if (c1197d2 == null) {
                C1197d.a(8);
                throw null;
            }
        }
        C1196c c1196c2 = new C1196c(c1197d2);
        this.b = c1196c2;
        return c1196c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1196c) && this.f10864a.equals(((C1196c) obj).f10864a);
    }

    public final C1199f f() {
        C1199f c1199fF = this.f10864a.f();
        if (c1199fF != null) {
            return c1199fF;
        }
        a(9);
        throw null;
    }

    public final C1199f g() {
        C1199f c1199fF;
        C1197d c1197d = this.f10864a;
        if (c1197d.f10867a.isEmpty()) {
            c1199fF = C1197d.e;
            if (c1199fF == null) {
                C1197d.a(12);
                throw null;
            }
        } else {
            c1199fF = c1197d.f();
            if (c1199fF == null) {
                C1197d.a(13);
                throw null;
            }
        }
        return c1199fF;
    }

    public final boolean h(C1199f c1199f) {
        if (c1199f == null) {
            a(12);
            throw null;
        }
        String str = this.f10864a.f10867a;
        if (str.isEmpty()) {
            return false;
        }
        int iIndexOf = str.indexOf(46);
        String strB = c1199f.b();
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strB.length());
        }
        return str.regionMatches(0, strB, 0, iIndexOf);
    }

    public final int hashCode() {
        return this.f10864a.f10867a.hashCode();
    }

    public final C1197d i() {
        C1197d c1197d = this.f10864a;
        if (c1197d != null) {
            return c1197d;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.f10864a.toString();
    }

    public C1196c(C1197d c1197d) {
        if (c1197d != null) {
            this.f10864a = c1197d;
        } else {
            a(2);
            throw null;
        }
    }

    public C1196c(C1197d c1197d, C1196c c1196c) {
        this.f10864a = c1197d;
        this.b = c1196c;
    }
}
