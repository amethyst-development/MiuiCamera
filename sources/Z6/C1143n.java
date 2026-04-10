package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.EnumSet;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1143n extends AbstractC1131b<EnumSet<? extends Enum<?>>> {
    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return ((EnumSet) obj).isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        EnumSet<? extends Enum<?>> enumSet = (EnumSet) obj;
        if (enumSet.size() == 1) {
            Boolean bool = this.f10447f;
            if (bool == null) {
                if (!c6.f3931a.r(J6.B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                q(enumSet, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(enumSet);
        q(enumSet, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h o(U6.h hVar) {
        return this;
    }

    /* JADX DEBUG: Return type fixed from 'Z6.b' to match base method */
    @Override // Z6.AbstractC1131b
    public final AbstractC1131b<EnumSet<? extends Enum<?>>> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n nVar, Boolean bool) {
        return new C1143n(this, interfaceC0893c, hVar, nVar, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: q(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1131b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(EnumSet<? extends Enum<?>> enumSet, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        J6.n<Object> nVarQ = this.f10449h;
        for (Enum<?> r12 : enumSet) {
            if (nVarQ == null) {
                nVarQ = c6.q(r12.getDeclaringClass(), this.d);
            }
            nVarQ.f(r12, abstractC3745f, c6);
        }
    }
}
