package R6;

import R6.AbstractC1039a;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class w extends AbstractC1039a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8255a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8256c = "get";
    public final String d = "is";
    public final String e;

    public static class a extends AbstractC1039a.AbstractC0094a {
    }

    public static class b extends w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Set<String> f8257f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(L6.o oVar, C1042d c1042d) {
            super(oVar, null);
            String[] strArr = null;
            RuntimeException runtimeException = S6.c.e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            S6.c cVar = S6.c.d;
            Class<?> cls = c1042d.b;
            Object[] objArrA = cVar.a(cls);
            if (objArrA != null) {
                String[] strArr2 = new String[objArrA.length];
                for (int i10 = 0; i10 < objArrA.length; i10++) {
                    try {
                        strArr2[i10] = (String) cVar.b.invoke(objArrA[i10], null);
                    } catch (Exception e) {
                        throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", Integer.valueOf(i10), Integer.valueOf(objArrA.length), b7.i.z(cls)), e);
                    }
                }
                strArr = strArr2;
            }
            this.f8257f = strArr == null ? Collections.emptySet() : new HashSet<>(Arrays.asList(strArr));
        }

        @Override // R6.w
        public final String c(k kVar, String str) {
            return this.f8257f.contains(str) ? str : super.c(kVar, str);
        }
    }

    public w(L6.n nVar, String str) {
        this.f8255a = nVar.k(J6.p.USE_STD_BEAN_NAMING);
        this.b = nVar.k(J6.p.ALLOW_IS_GETTERS_FOR_NON_BOOLEAN);
        this.e = str;
    }

    public static String d(int i10, String str) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char cCharAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        while (true) {
            i10++;
            if (i10 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i10);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase2) {
                sb2.append((CharSequence) str, i10, length);
                break;
            }
            sb2.append(lowerCase2);
        }
        return sb2.toString();
    }

    public static String e(int i10, String str) {
        int length = str.length();
        if (length == i10) {
            return null;
        }
        char cCharAt = str.charAt(i10);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i10);
        }
        int i11 = i10 + 1;
        if (i11 < length && Character.isUpperCase(str.charAt(i11))) {
            return str.substring(i10);
        }
        StringBuilder sb2 = new StringBuilder(length - i10);
        sb2.append(lowerCase);
        sb2.append((CharSequence) str, i11, length);
        return sb2.toString();
    }

    public final String a(k kVar, String str) {
        String str2 = this.d;
        if (str2 == null) {
            return null;
        }
        Class<?> returnType = kVar.d.getReturnType();
        if ((this.b || returnType == Boolean.class || returnType == Boolean.TYPE) && str.startsWith(str2)) {
            return this.f8255a ? e(2, str) : d(2, str);
        }
        return null;
    }

    public final String b(String str) {
        String str2 = this.e;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        return this.f8255a ? e(str2.length(), str) : d(str2.length(), str);
    }

    public String c(k kVar, String str) {
        String str2 = this.f8256c;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        boolean zEquals = "getCallbacks".equals(str);
        Method method = kVar.d;
        if (zEquals) {
            Class<?> returnType = method.getReturnType();
            if (returnType.isArray()) {
                String name = returnType.getComponentType().getName();
                if (name.contains(".cglib") && (name.startsWith("net.sf.cglib") || name.startsWith("org.hibernate.repackage.cglib") || name.startsWith("org.springframework.cglib"))) {
                    return null;
                }
            }
        } else if ("getMetaClass".equals(str) && method.getReturnType().getName().startsWith("groovy.lang")) {
            return null;
        }
        return this.f8255a ? e(str2.length(), str) : d(str2.length(), str);
    }
}
