package R6;

import J6.AbstractC0891a;
import java.util.Iterator;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s implements b7.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterfaceC3694r.b f8251a = InterfaceC3694r.b.e;

    public boolean A() {
        return false;
    }

    public boolean e() {
        j jVarM = m();
        if (jVarM == null && (jVarM = s()) == null) {
            jVarM = o();
        }
        return jVarM != null;
    }

    public boolean f() {
        return l() != null;
    }

    public abstract J6.x getFullName();

    public abstract J6.w getMetadata();

    public abstract InterfaceC3694r.b h();

    public B i() {
        return null;
    }

    public AbstractC0891a.C0054a j() {
        return null;
    }

    public Class<?>[] k() {
        return null;
    }

    public final j l() {
        k kVarP = p();
        return kVarP == null ? o() : kVarP;
    }

    public abstract n m();

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: java.util.Iterator<?>, java.util.Iterator<R6.n> */
    public Iterator<n> n() {
        return b7.i.f11434c;
    }

    public abstract C1046h o();

    public abstract k p();

    public abstract J6.i q();

    public abstract Class<?> r();

    public abstract k s();

    public abstract J6.x t();

    public abstract boolean u();

    public abstract boolean v();

    public boolean w(J6.x xVar) {
        return getFullName().equals(xVar);
    }

    public abstract boolean x();

    public abstract boolean y();

    public boolean z() {
        return y();
    }
}
