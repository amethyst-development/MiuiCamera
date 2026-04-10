package Vg;

import Rg.e;
import Rg.f;

/* JADX INFO: loaded from: classes6.dex */
public final class v {
    public static final Rg.d a(Rg.d dVar, Wg.a module) {
        kotlin.jvm.internal.l.f(dVar, "<this>");
        kotlin.jvm.internal.l.f(module, "module");
        if (!kotlin.jvm.internal.l.a(dVar.getKind(), e.a.f8285a)) {
            return dVar.isInline() ? a(dVar.d(0), module) : dVar;
        }
        if (Ag.c.t(dVar) == null) {
            return dVar;
        }
        module.f9932a.getClass();
        return dVar;
    }

    public static final u b(Rg.d desc, Ug.b bVar) {
        kotlin.jvm.internal.l.f(bVar, "<this>");
        kotlin.jvm.internal.l.f(desc, "desc");
        Rg.e kind = desc.getKind();
        if (kind instanceof Rg.b) {
            return u.f9453f;
        }
        if (kotlin.jvm.internal.l.a(kind, f.b.f8288a)) {
            return u.d;
        }
        if (!kotlin.jvm.internal.l.a(kind, f.c.f8289a)) {
            return u.f9452c;
        }
        Rg.d dVarA = a(desc.d(0), bVar.b);
        Rg.e kind2 = dVarA.getKind();
        if ((kind2 instanceof Rg.c) || kotlin.jvm.internal.l.a(kind2, e.b.f8286a)) {
            return u.e;
        }
        if (bVar.f8817a.d) {
            return u.d;
        }
        throw new j("Value of type '" + dVarA.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + dVarA.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
