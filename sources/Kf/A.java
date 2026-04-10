package Kf;

import ag.C1195b;
import ag.C1196c;

/* JADX INFO: loaded from: classes6.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1196c f4389a;
    public static final C1195b b;

    static {
        C1196c c1196c = new C1196c("kotlin.jvm.JvmField");
        f4389a = c1196c;
        C1195b.j(c1196c);
        C1195b.j(new C1196c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        b = C1195b.e("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String propertyName) {
        kotlin.jvm.internal.l.f(propertyName, "propertyName");
        if (c(propertyName)) {
            return propertyName;
        }
        return "get" + Hg.g.d(propertyName);
    }

    public static final String b(String str) {
        String strD;
        StringBuilder sb2 = new StringBuilder("set");
        if (c(str)) {
            strD = str.substring(2);
            kotlin.jvm.internal.l.e(strD, "this as java.lang.String).substring(startIndex)");
        } else {
            strD = Hg.g.d(str);
        }
        sb2.append(strD);
        return sb2.toString();
    }

    public static final boolean c(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        if (!Cg.m.P(name, "is", false) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return kotlin.jvm.internal.l.h(97, cCharAt) > 0 || kotlin.jvm.internal.l.h(cCharAt, 122) > 0;
    }
}
