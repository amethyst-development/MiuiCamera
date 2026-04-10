package Zb;

import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;

/* JADX INFO: loaded from: classes5.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile InterfaceC2906a<? extends T> f10553a;
    public volatile T b;

    public final Object a(InterfaceC3339k property) {
        l.f(property, "property");
        T tInvoke = this.b;
        if (tInvoke == null) {
            synchronized (this) {
                tInvoke = this.b;
                if (tInvoke == null) {
                    InterfaceC2906a<? extends T> interfaceC2906a = this.f10553a;
                    l.c(interfaceC2906a);
                    tInvoke = interfaceC2906a.invoke();
                    if (tInvoke != null) {
                        this.b = tInvoke;
                        this.f10553a = null;
                    } else {
                        tInvoke = null;
                    }
                }
            }
        }
        return tInvoke;
    }
}
