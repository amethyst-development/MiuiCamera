package X6;

import b7.E;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f10074a;
    public Serializable b;

    public J6.n a(J6.i iVar) {
        J6.n nVar;
        synchronized (this) {
            b7.o oVar = (b7.o) this.f10074a;
            nVar = (J6.n) oVar.f11446a.get(new E(iVar, false));
        }
        return nVar;
    }

    public J6.n b(Class cls) {
        J6.n nVar;
        synchronized (this) {
            b7.o oVar = (b7.o) this.f10074a;
            nVar = (J6.n) oVar.f11446a.get(new E((Class<?>) cls, false));
        }
        return nVar;
    }
}
