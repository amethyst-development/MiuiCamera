package kotlin.jvm.internal;

import A.B2;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lf.InterfaceC2906a;
import lf.InterfaceC2907b;
import lf.InterfaceC2908c;
import lf.InterfaceC2909d;
import lf.InterfaceC2910e;
import lf.InterfaceC2911f;
import lf.InterfaceC2912g;
import lf.InterfaceC2913h;
import lf.InterfaceC2914i;
import lf.InterfaceC2915j;
import lf.InterfaceC2916k;
import mf.InterfaceC2980a;
import mf.InterfaceC2982c;
import mf.InterfaceC2983d;
import mf.InterfaceC2984e;

/* JADX INFO: loaded from: classes6.dex */
public final class H {
    public static List a(List list) {
        if ((list instanceof InterfaceC2980a) && !(list instanceof InterfaceC2982c)) {
            f(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e) {
            l.j(e, H.class.getName());
            throw e;
        }
    }

    public static Map b(Object obj) {
        if ((obj instanceof InterfaceC2980a) && !(obj instanceof InterfaceC2983d)) {
            f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            l.j(e, H.class.getName());
            throw e;
        }
    }

    public static Set c(Object obj) {
        if ((obj instanceof InterfaceC2980a) && !(obj instanceof InterfaceC2984e)) {
            f(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            l.j(e, H.class.getName());
            throw e;
        }
    }

    public static void d(int i10, Object obj) {
        if (obj == null || e(i10, obj)) {
            return;
        }
        f(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static boolean e(int i10, Object obj) {
        if (obj instanceof We.a) {
            return (obj instanceof i ? ((i) obj).getArity() : obj instanceof InterfaceC2906a ? 0 : obj instanceof lf.l ? 1 : obj instanceof lf.p ? 2 : obj instanceof lf.q ? 3 : obj instanceof lf.r ? 4 : obj instanceof lf.s ? 5 : obj instanceof lf.t ? 6 : obj instanceof lf.u ? 7 : obj instanceof lf.v ? 8 : obj instanceof lf.w ? 9 : obj instanceof InterfaceC2907b ? 10 : obj instanceof InterfaceC2908c ? 11 : obj instanceof InterfaceC2909d ? 12 : obj instanceof InterfaceC2910e ? 13 : obj instanceof InterfaceC2911f ? 14 : obj instanceof InterfaceC2912g ? 15 : obj instanceof InterfaceC2913h ? 16 : obj instanceof InterfaceC2914i ? 17 : obj instanceof InterfaceC2915j ? 18 : obj instanceof InterfaceC2916k ? 19 : obj instanceof lf.m ? 20 : obj instanceof lf.n ? 21 : obj instanceof lf.o ? 22 : -1) == i10;
        }
        return false;
    }

    public static void f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(B2.g(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        l.j(classCastException, H.class.getName());
        throw classCastException;
    }
}
