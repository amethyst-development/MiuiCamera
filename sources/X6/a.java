package X6;

import J6.C;
import J6.InterfaceC0893c;
import Z6.C1148t;
import java.util.Map;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0893c.a f10044a;
    public final R6.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public J6.n<Object> f10045c;
    public C1148t d;

    public a(InterfaceC0893c.a aVar, R6.j jVar, J6.n nVar) {
        this.b = jVar;
        this.f10044a = aVar;
        this.f10045c = nVar;
        if (nVar instanceof C1148t) {
            this.d = (C1148t) nVar;
        }
    }

    public final void a(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        R6.j jVar = this.b;
        Object objK = jVar.k(obj);
        if (objK == null) {
            return;
        }
        if (objK instanceof Map) {
            C1148t c1148t = this.d;
            if (c1148t != null) {
                c1148t.s((Map) objK, abstractC3745f, c6);
                return;
            } else {
                this.f10045c.f(objK, abstractC3745f, c6);
                return;
            }
        }
        c6.i("Value returned by 'any-getter' " + jVar.d() + "() not java.util.Map but " + objK.getClass().getName());
        throw null;
    }
}
