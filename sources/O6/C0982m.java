package O6;

import J6.InterfaceC0893c;
import b7.EnumC1355a;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: renamed from: O6.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0982m extends B<EnumSet<?>> implements M6.i {
    public final J6.i d;
    public final J6.j<Enum<?>> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M6.r f6099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Boolean f6101h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0982m(J6.i iVar) {
        super((Class<?>) EnumSet.class);
        this.d = iVar;
        if (!iVar.z()) {
            throw new IllegalArgumentException("Type " + iVar + " not Java Enum type");
        }
        this.e = null;
        this.f6101h = null;
        this.f6099f = null;
        this.f6100g = false;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        Boolean boolE0 = B.e0(gVar, interfaceC0893c, EnumSet.class, InterfaceC3687k.a.f30270a);
        J6.j<Enum<?>> jVar = this.e;
        J6.i iVar = this.d;
        J6.j<?> jVarO = jVar == null ? gVar.o(iVar, interfaceC0893c) : gVar.z(jVar, interfaceC0893c, iVar);
        return (Objects.equals(this.f6101h, boolE0) && jVar == jVarO && this.f6099f == jVarO) ? this : new C0982m(this, jVarO, B.c0(gVar, interfaceC0893c, jVarO), boolE0);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        EnumSet enumSetNoneOf = EnumSet.noneOf(this.d.f3983a);
        if (abstractC3748i.T()) {
            l0(abstractC3748i, gVar, enumSetNoneOf);
        } else {
            m0(abstractC3748i, gVar, enumSetNoneOf);
        }
        return enumSetNoneOf;
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        EnumSet enumSet = (EnumSet) obj;
        if (abstractC3748i.T()) {
            l0(abstractC3748i, gVar, enumSet);
        } else {
            m0(abstractC3748i, gVar, enumSet);
        }
        return enumSet;
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.c(abstractC3748i, gVar);
    }

    @Override // J6.j
    public final EnumC1355a i() {
        return EnumC1355a.f11423c;
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return EnumSet.noneOf(this.d.f3983a);
    }

    public final void l0(AbstractC3748i abstractC3748i, J6.g gVar, EnumSet enumSet) throws IOException {
        Enum<?> enumE;
        while (true) {
            try {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                if (enumC3751lY == EnumC3751l.END_ARRAY) {
                    return;
                }
                if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                    enumE = this.e.e(abstractC3748i, gVar);
                } else if (!this.f6100g) {
                    enumE = (Enum) this.f6099f.d(gVar);
                }
                if (enumE != null) {
                    enumSet.add(enumE);
                }
            } catch (Exception e) {
                throw J6.k.h(enumSet.size(), enumSet, e);
            }
        }
    }

    @Override // J6.j
    public final boolean m() {
        return this.d.f3984c == null;
    }

    public final void m0(AbstractC3748i abstractC3748i, J6.g gVar, EnumSet enumSet) throws IOException {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = this.f6101h;
        if (bool2 != bool && (bool2 != null || !gVar.K(J6.h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            gVar.C(EnumSet.class, abstractC3748i);
            throw null;
        }
        if (abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
            gVar.A(this.d, abstractC3748i);
            throw null;
        }
        try {
            Enum<?> enumE = this.e.e(abstractC3748i, gVar);
            if (enumE != null) {
                enumSet.add(enumE);
            }
        } catch (Exception e) {
            throw J6.k.h(enumSet.size(), enumSet, e);
        }
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.b;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: J6.j<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0982m(C0982m c0982m, J6.j<?> jVar, M6.r rVar, Boolean bool) {
        super(c0982m);
        this.d = c0982m.d;
        this.e = jVar;
        this.f6099f = rVar;
        this.f6100g = N6.q.a(rVar);
        this.f6101h = bool;
    }
}
