package kotlin.jvm.internal;

import sf.InterfaceC3332d;
import vf.C3526S;

/* JADX INFO: loaded from: classes6.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f23411a;
    public static final InterfaceC3332d[] b;

    static {
        E e = null;
        try {
            e = (E) C3526S.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (e == null) {
            e = new E();
        }
        f23411a = e;
        b = new InterfaceC3332d[0];
    }
}
