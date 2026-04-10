package rg;

import java.util.ArrayDeque;
import java.util.Iterator;
import rg.Z;
import sg.InterfaceC3354b;

/* JADX INFO: renamed from: rg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3256c {
    public static boolean a(Z z4, ug.h type, Z.b supertypesPolicy) {
        kotlin.jvm.internal.l.f(type, "type");
        kotlin.jvm.internal.l.f(supertypesPolicy, "supertypesPolicy");
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        if ((interfaceC3354b.H(type) && !interfaceC3354b.k(type)) || interfaceC3354b.m(type)) {
            return true;
        }
        z4.b();
        ArrayDeque<ug.h> arrayDeque = z4.f27995g;
        kotlin.jvm.internal.l.c(arrayDeque);
        Ag.g gVar = z4.f27996h;
        kotlin.jvm.internal.l.c(gVar);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            if (gVar.b > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + type + ". Supertypes = " + Xe.u.a0(gVar, null, null, null, null, 63)).toString());
            }
            ug.h current = arrayDeque.pop();
            kotlin.jvm.internal.l.e(current, "current");
            if (gVar.add(current)) {
                Z.b bVar = interfaceC3354b.k(current) ? Z.b.c.f27999a : supertypesPolicy;
                if (kotlin.jvm.internal.l.a(bVar, Z.b.c.f27999a)) {
                    bVar = null;
                }
                if (bVar == null) {
                    continue;
                } else {
                    Iterator<ug.g> it = interfaceC3354b.w(interfaceC3354b.X(current)).iterator();
                    while (it.hasNext()) {
                        ug.h hVarA = bVar.a(z4, it.next());
                        if ((interfaceC3354b.H(hVarA) && !interfaceC3354b.k(hVarA)) || interfaceC3354b.m(hVarA)) {
                            z4.a();
                            return true;
                        }
                        arrayDeque.add(hVarA);
                    }
                }
            }
        }
        z4.a();
        return false;
    }

    public static boolean b(Z z4, ug.h hVar, ug.k kVar) {
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        if (interfaceC3354b.B(hVar)) {
            return true;
        }
        if (interfaceC3354b.k(hVar)) {
            return false;
        }
        if (z4.b && interfaceC3354b.n(hVar)) {
            return true;
        }
        return interfaceC3354b.j(interfaceC3354b.X(hVar), kVar);
    }
}
