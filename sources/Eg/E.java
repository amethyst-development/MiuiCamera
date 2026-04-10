package Eg;

import A.M2;
import Eg.D;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class E {
    public static final void a(InterfaceC1191h interfaceC1191h, Throwable th2) {
        try {
            D d = (D) interfaceC1191h.get(D.a.f2427a);
            if (d != null) {
                d.p(interfaceC1191h, th2);
            } else {
                V.g(interfaceC1191h, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                M2.c(runtimeException, th2);
                th2 = runtimeException;
            }
            V.g(interfaceC1191h, th2);
        }
    }
}
