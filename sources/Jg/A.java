package Jg;

import Eg.F0;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ja.a f4087a = new Ja.a("NO_THREAD_ELEMENTS", 1);
    public static final x b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f4088c = new y();
    public static final z d = new z();

    public static final void a(InterfaceC1191h interfaceC1191h, Object obj) {
        if (obj == f4087a) {
            return;
        }
        if (!(obj instanceof F)) {
            Object objFold = interfaceC1191h.fold(null, f4088c);
            kotlin.jvm.internal.l.d(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((F0) objFold).i(obj);
            return;
        }
        F f10 = (F) obj;
        F0<Object>[] f0Arr = f10.f4094c;
        int length = f0Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            F0<Object> f02 = f0Arr[length];
            kotlin.jvm.internal.l.c(f02);
            f02.i(f10.b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    public static final Object b(InterfaceC1191h interfaceC1191h) {
        Object objFold = interfaceC1191h.fold(0, b);
        kotlin.jvm.internal.l.c(objFold);
        return objFold;
    }

    public static final Object c(InterfaceC1191h interfaceC1191h, Object obj) {
        if (obj == null) {
            obj = b(interfaceC1191h);
        }
        return obj == 0 ? f4087a : obj instanceof Integer ? interfaceC1191h.fold(new F(((Number) obj).intValue(), interfaceC1191h), d) : ((F0) obj).m(interfaceC1191h);
    }
}
