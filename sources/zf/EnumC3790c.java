package zf;

import A.N;
import Cg.m;
import ag.C1196c;
import ag.C1199f;
import kotlin.jvm.internal.l;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: zf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class EnumC3790c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f30799c;
    public static final EnumC3790c d;
    public static final EnumC3790c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC3790c f30800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC3790c f30801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC3790c[] f30802h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1196c f30803a;
    public final String b;

    /* JADX INFO: renamed from: zf.c$a */
    public static final class a {

        /* JADX INFO: renamed from: zf.c$a$a, reason: collision with other inner class name */
        public static final class C0462a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final EnumC3790c f30804a;
            public final int b;

            public C0462a(EnumC3790c enumC3790c, int i10) {
                this.f30804a = enumC3790c;
                this.b = i10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0462a)) {
                    return false;
                }
                C0462a c0462a = (C0462a) obj;
                return this.f30804a == c0462a.f30804a && this.b == c0462a.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (this.f30804a.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("KindWithArity(kind=");
                sb2.append(this.f30804a);
                sb2.append(", arity=");
                return N.h(sb2, this.b, ')');
            }
        }

        public static C0462a a(String str, C1196c packageFqName) {
            EnumC3790c enumC3790c;
            Integer numValueOf;
            l.f(packageFqName, "packageFqName");
            EnumC3790c[] enumC3790cArrValues = EnumC3790c.values();
            int length = enumC3790cArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    enumC3790c = null;
                    break;
                }
                enumC3790c = enumC3790cArrValues[i10];
                if (l.a(enumC3790c.f30803a, packageFqName) && m.P(str, enumC3790c.b, false)) {
                    break;
                }
                i10++;
            }
            if (enumC3790c == null) {
                return null;
            }
            String strSubstring = str.substring(enumC3790c.b.length());
            l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (strSubstring.length() == 0) {
                numValueOf = null;
                break;
            }
            int length2 = strSubstring.length();
            int i11 = 0;
            for (int i12 = 0; i12 < length2; i12++) {
                int iCharAt = strSubstring.charAt(i12) - '0';
                if (iCharAt < 0 || iCharAt >= 10) {
                    numValueOf = null;
                    break;
                }
                i11 = (i11 * 10) + iCharAt;
            }
            numValueOf = Integer.valueOf(i11);
            if (numValueOf != null) {
                return new C0462a(enumC3790c, numValueOf.intValue());
            }
            return null;
        }
    }

    static {
        EnumC3790c enumC3790c = new EnumC3790c("Function", 0, yf.m.f30450k, "Function");
        d = enumC3790c;
        EnumC3790c enumC3790c2 = new EnumC3790c("SuspendFunction", 1, yf.m.e, "SuspendFunction");
        e = enumC3790c2;
        C1196c c1196c = yf.m.f30447h;
        EnumC3790c enumC3790c3 = new EnumC3790c("KFunction", 2, c1196c, "KFunction");
        f30800f = enumC3790c3;
        EnumC3790c enumC3790c4 = new EnumC3790c("KSuspendFunction", 3, c1196c, "KSuspendFunction");
        f30801g = enumC3790c4;
        f30802h = new EnumC3790c[]{enumC3790c, enumC3790c2, enumC3790c3, enumC3790c4};
        f30799c = new a();
    }

    public EnumC3790c(String str, int i10, C1196c c1196c, String str2) {
        this.f30803a = c1196c;
        this.b = str2;
    }

    public static EnumC3790c valueOf(String str) {
        return (EnumC3790c) Enum.valueOf(EnumC3790c.class, str);
    }

    public static EnumC3790c[] values() {
        return (EnumC3790c[]) f30802h.clone();
    }

    public final C1199f a(int i10) {
        return C1199f.f(this.b + i10);
    }
}
