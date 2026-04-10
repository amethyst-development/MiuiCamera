package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1142m extends P<Enum<?>> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b7.m f10463c;
    public final Boolean d;

    public C1142m(b7.m mVar, Boolean bool) {
        super(mVar.f11444a);
        this.f10463c = mVar;
        this.d = bool;
    }

    public static Boolean o(Class<?> cls, InterfaceC3687k.d dVar, boolean z4, Boolean bool) {
        InterfaceC3687k.c cVar = dVar.b;
        if (cVar == null || cVar == InterfaceC3687k.c.f30274a || cVar == InterfaceC3687k.c.f30275c) {
            return bool;
        }
        if (cVar == InterfaceC3687k.c.f30279i || cVar == InterfaceC3687k.c.b) {
            return Boolean.FALSE;
        }
        if (cVar.a() || cVar == InterfaceC3687k.c.d) {
            return Boolean.TRUE;
        }
        String name = cls.getName();
        String str = z4 ? "class" : "property";
        StringBuilder sb2 = new StringBuilder("Unsupported serialization shape (");
        sb2.append(cVar);
        sb2.append(") for Enum ");
        sb2.append(name);
        sb2.append(", not supported as ");
        throw new IllegalArgumentException(A.W.h(sb2, str, " annotation"));
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        Class<T> cls = this.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        if (dVarK != null) {
            Boolean bool = this.d;
            Boolean boolO = o(cls, dVarK, false, bool);
            if (!Objects.equals(boolO, bool)) {
                return new C1142m(this.f10463c, boolO);
            }
        }
        return this;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        boolean zR;
        Enum r32 = (Enum) obj;
        Boolean bool = this.d;
        if (bool != null) {
            zR = bool.booleanValue();
        } else {
            zR = c6.f3931a.r(J6.B.WRITE_ENUMS_USING_INDEX);
        }
        if (zR) {
            abstractC3745f.w(r32.ordinal());
            return;
        }
        if (c6.f3931a.r(J6.B.WRITE_ENUMS_USING_TO_STRING)) {
            abstractC3745f.O(r32.toString());
        } else {
            abstractC3745f.P(this.f10463c.b[r32.ordinal()]);
        }
    }
}
