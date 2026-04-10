package Hf;

import Rf.InterfaceC1047a;
import ag.C1196c;
import java.lang.reflect.Type;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class E implements Rf.w {
    public abstract Type C();

    @Override // Rf.d
    public InterfaceC1047a a(C1196c fqName) {
        Object next;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Iterator<T> it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.l.a(((InterfaceC1047a) next).d().b(), fqName)) {
                break;
            }
        }
        return (InterfaceC1047a) next;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof E) && kotlin.jvm.internal.l.a(C(), ((E) obj).C());
    }

    public final int hashCode() {
        return C().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + C();
    }
}
