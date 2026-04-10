package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1134e extends P<Object> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10458c;

    /* JADX INFO: renamed from: Z6.e$a */
    public static final class a extends P<Object> implements X6.i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10459c;

        public a(boolean z4) {
            super(z4 ? Boolean.TYPE : Boolean.class);
            this.f10459c = z4;
        }

        @Override // X6.i
        public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
            InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, Boolean.class);
            return (dVarK == null || dVarK.b.a()) ? this : new C1134e(this.f10459c);
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            abstractC3745f.w(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // Z6.P, J6.n
        public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
            abstractC3745f.n(Boolean.TRUE.equals(obj));
        }
    }

    public C1134e(boolean z4) {
        super(z4 ? Boolean.TYPE : Boolean.class);
        this.f10458c = z4;
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        Class<T> cls = this.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        if (dVarK == null) {
            return this;
        }
        InterfaceC3687k.c cVar = dVarK.b;
        return cVar.a() ? new a(this.f10458c) : cVar == InterfaceC3687k.c.f30279i ? new V(cls, 0) : this;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.n(Boolean.TRUE.equals(obj));
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        abstractC3745f.n(Boolean.TRUE.equals(obj));
    }
}
