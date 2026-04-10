package rg;

import A3.H2;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import rg.Z;
import sg.InterfaceC3354b;
import ug.C3426a;
import ug.EnumC3427b;
import ug.InterfaceC3428c;

/* JADX INFO: renamed from: rg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3260g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3260g f28011a = new C3260g();

    public static final boolean a(InterfaceC3354b interfaceC3354b, ug.h hVar) {
        if (!interfaceC3354b.V(hVar)) {
            if (hVar instanceof InterfaceC3428c) {
                f0 f0VarY = interfaceC3354b.Y(interfaceC3354b.a((InterfaceC3428c) hVar));
                if (interfaceC3354b.G(f0VarY) || !interfaceC3354b.V(interfaceC3354b.U(interfaceC3354b.d0(f0VarY)))) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean b(InterfaceC3354b interfaceC3354b, Z z4, ug.h hVar, ug.h hVar2, boolean z7) {
        Set<ug.g> setB0 = interfaceC3354b.b0(hVar);
        if (setB0 != null && setB0.isEmpty()) {
            return false;
        }
        for (ug.g gVar : setB0) {
            if (kotlin.jvm.internal.l.a(interfaceC3354b.z(gVar), interfaceC3354b.X(hVar2)) || (z7 && i(f28011a, z4, hVar2, gVar))) {
                return true;
            }
        }
        return false;
    }

    public static List c(Z z4, ug.h hVar, ug.k kVar) {
        Z.b bVarD;
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        interfaceC3354b.J(hVar, kVar);
        boolean zF0 = interfaceC3354b.f0(kVar);
        Xe.w wVar = Xe.w.f10168a;
        if (!zF0 && interfaceC3354b.H(hVar)) {
            return wVar;
        }
        if (interfaceC3354b.u(kVar)) {
            if (!interfaceC3354b.j(interfaceC3354b.X(hVar), kVar)) {
                return wVar;
            }
            J jR = interfaceC3354b.R(hVar);
            if (jR != null) {
                hVar = jR;
            }
            return Bg.l.q(hVar);
        }
        Ag.f fVar = new Ag.f();
        z4.b();
        ArrayDeque<ug.h> arrayDeque = z4.f27995g;
        kotlin.jvm.internal.l.c(arrayDeque);
        Ag.g gVar = z4.f27996h;
        kotlin.jvm.internal.l.c(gVar);
        arrayDeque.push(hVar);
        while (!arrayDeque.isEmpty()) {
            if (gVar.b > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + hVar + ". Supertypes = " + Xe.u.a0(gVar, null, null, null, null, 63)).toString());
            }
            ug.h current = arrayDeque.pop();
            kotlin.jvm.internal.l.e(current, "current");
            if (gVar.add(current)) {
                ug.h hVarR = interfaceC3354b.R(current);
                if (hVarR == null) {
                    hVarR = current;
                }
                if (interfaceC3354b.j(interfaceC3354b.X(hVarR), kVar)) {
                    fVar.add(hVarR);
                    bVarD = Z.b.c.f27999a;
                } else {
                    bVarD = interfaceC3354b.M(hVarR) == 0 ? Z.b.C0397b.f27998a : interfaceC3354b.d(hVarR);
                }
                if (kotlin.jvm.internal.l.a(bVarD, Z.b.c.f27999a)) {
                    bVarD = null;
                }
                if (bVarD != null) {
                    Iterator<ug.g> it = interfaceC3354b.w(interfaceC3354b.X(current)).iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(bVarD.a(z4, it.next()));
                    }
                }
            }
        }
        z4.a();
        return fVar;
    }

    public static List d(Z z4, ug.h hVar, ug.k kVar) {
        int i10;
        List listC = c(z4, hVar, kVar);
        if (listC.size() < 2) {
            return listC;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            InterfaceC3354b interfaceC3354b = z4.f27993c;
            ug.i iVarI = interfaceC3354b.i((ug.h) obj);
            int iE = interfaceC3354b.E(iVarI);
            while (true) {
                if (i10 >= iE) {
                    arrayList.add(obj);
                    break;
                }
                i10 = interfaceC3354b.y(interfaceC3354b.d0(interfaceC3354b.Q(iVarI, i10))) == null ? i10 + 1 : 0;
            }
        }
        return !arrayList.isEmpty() ? arrayList : listC;
    }

    public static boolean e(Z z4, ug.g a10, ug.g b) {
        kotlin.jvm.internal.l.f(a10, "a");
        kotlin.jvm.internal.l.f(b, "b");
        if (a10 == b) {
            return true;
        }
        C3260g c3260g = f28011a;
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        if (g(interfaceC3354b, a10) && g(interfaceC3354b, b)) {
            sg.g gVar = z4.e;
            ug.g gVarC = z4.c(gVar.c(a10));
            ug.g gVarC2 = z4.c(gVar.c(b));
            J jP = interfaceC3354b.p(gVarC);
            if (!interfaceC3354b.j(interfaceC3354b.z(gVarC), interfaceC3354b.z(gVarC2))) {
                return false;
            }
            if (interfaceC3354b.M(jP) == 0) {
                return interfaceC3354b.O(gVarC) || interfaceC3354b.O(gVarC2) || interfaceC3354b.k(jP) == interfaceC3354b.k(interfaceC3354b.p(gVarC2));
            }
        }
        return i(c3260g, z4, a10, b) && i(c3260g, z4, b, a10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        return r6.N(r6.z(r7), r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ug.l f(InterfaceC3354b interfaceC3354b, ug.g gVar, ug.h hVar) {
        q0 q0VarD0;
        int iM = interfaceC3354b.M(gVar);
        int i10 = 0;
        while (true) {
            if (i10 >= iM) {
                return null;
            }
            ug.j jVarV = interfaceC3354b.v(gVar, i10);
            ug.j jVar = interfaceC3354b.G(jVarV) ? null : jVarV;
            if (jVar != null && (q0VarD0 = interfaceC3354b.d0(jVar)) != null) {
                boolean z4 = interfaceC3354b.D(interfaceC3354b.P(interfaceC3354b.p(q0VarD0))) && interfaceC3354b.D(interfaceC3354b.P(interfaceC3354b.p(hVar)));
                if (q0VarD0.equals(hVar) || (z4 && kotlin.jvm.internal.l.a(interfaceC3354b.z(q0VarD0), interfaceC3354b.z(hVar)))) {
                    break;
                }
                ug.l lVarF = f(interfaceC3354b, q0VarD0, hVar);
                if (lVarF != null) {
                    return lVarF;
                }
            }
            i10++;
        }
    }

    public static boolean g(InterfaceC3354b interfaceC3354b, ug.g gVar) {
        return (!interfaceC3354b.h0(interfaceC3354b.z(gVar)) || interfaceC3354b.s(gVar) || interfaceC3354b.m(gVar) || interfaceC3354b.g(gVar) || !kotlin.jvm.internal.l.a(interfaceC3354b.X(interfaceC3354b.p(gVar)), interfaceC3354b.X(interfaceC3354b.U(gVar)))) ? false : true;
    }

    public static boolean h(Z z4, ug.i capturedSubArguments, ug.h hVar) {
        boolean zI;
        kotlin.jvm.internal.l.f(capturedSubArguments, "capturedSubArguments");
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        a0 a0VarX = interfaceC3354b.X(hVar);
        int iE = interfaceC3354b.E(capturedSubArguments);
        int iA = interfaceC3354b.A(a0VarX);
        if (iE != iA || iE != interfaceC3354b.M(hVar)) {
            return false;
        }
        for (int i10 = 0; i10 < iA; i10++) {
            ug.j jVarV = interfaceC3354b.v(hVar, i10);
            if (!interfaceC3354b.G(jVarV)) {
                q0 q0VarD0 = interfaceC3354b.d0(jVarV);
                ug.j jVarQ = interfaceC3354b.Q(capturedSubArguments, i10);
                interfaceC3354b.C(jVarQ);
                q0 q0VarD02 = interfaceC3354b.d0(jVarQ);
                int iQ = interfaceC3354b.q(interfaceC3354b.N(a0VarX, i10));
                int iC = interfaceC3354b.C(jVarV);
                H2.j(iQ, "declared");
                H2.j(iC, "useSite");
                if (iQ == 3) {
                    iQ = iC;
                } else if (iC != 3 && iQ != iC) {
                    iQ = 0;
                }
                if (iQ == 0) {
                    return z4.f27992a;
                }
                C3260g c3260g = f28011a;
                if (iQ != 3 || (!j(interfaceC3354b, q0VarD02, q0VarD0, a0VarX) && !j(interfaceC3354b, q0VarD0, q0VarD02, a0VarX))) {
                    int i11 = z4.f27994f;
                    if (i11 > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + q0VarD02).toString());
                    }
                    z4.f27994f = i11 + 1;
                    int iA2 = t.i.a(iQ);
                    if (iA2 == 0) {
                        zI = i(c3260g, z4, q0VarD0, q0VarD02);
                    } else if (iA2 == 1) {
                        zI = i(c3260g, z4, q0VarD02, q0VarD0);
                    } else {
                        if (iA2 != 2) {
                            throw new We.h();
                        }
                        zI = e(z4, q0VarD02, q0VarD0);
                    }
                    z4.f27994f--;
                    if (!zI) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0338 A[EDGE_INSN: B:366:0x0338->B:203:0x0338 BREAK  A[LOOP:10: B:194:0x0319->B:367:0x0319]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean i(C3260g c3260g, Z z4, ug.g subType, ug.g superType) {
        Boolean boolValueOf;
        Boolean bool;
        List listC;
        Z.b bVar;
        boolean zJ0;
        q0 q0VarD0;
        J jC;
        boolean z7;
        J jC2;
        J jC3;
        c3260g.getClass();
        kotlin.jvm.internal.l.f(subType, "subType");
        kotlin.jvm.internal.l.f(superType, "superType");
        boolean z10 = true;
        if (subType == superType) {
            return true;
        }
        z4.getClass();
        kotlin.jvm.internal.l.f(subType, "subType");
        kotlin.jvm.internal.l.f(superType, "superType");
        sg.g gVar = z4.e;
        ug.g gVarC = z4.c(gVar.c(subType));
        ug.g gVarC2 = z4.c(gVar.c(superType));
        InterfaceC3354b interfaceC3354b = z4.f27993c;
        J jP = interfaceC3354b.p(gVarC);
        J jU = interfaceC3354b.U(gVarC2);
        boolean zX = interfaceC3354b.x(jP);
        C3260g c3260g2 = f28011a;
        if (!zX && !interfaceC3354b.x(jU)) {
            boolean zL = interfaceC3354b.L(jP);
            boolean z11 = z4.b;
            if (zL && interfaceC3354b.L(jU)) {
                C3270q c3270qG0 = interfaceC3354b.g0(jP);
                if (c3270qG0 == null || (jC2 = interfaceC3354b.c(c3270qG0)) == null) {
                    jC2 = jP;
                }
                C3270q c3270qG02 = interfaceC3354b.g0(jU);
                if (c3270qG02 == null || (jC3 = interfaceC3354b.c(c3270qG02)) == null) {
                    jC3 = jU;
                }
                boolValueOf = Boolean.valueOf((interfaceC3354b.X(jC2) == interfaceC3354b.X(jC3) && ((interfaceC3354b.m(jP) || !interfaceC3354b.m(jU)) && (!interfaceC3354b.k(jP) || interfaceC3354b.k(jU)))) || z11);
            } else if (interfaceC3354b.n(jP) || interfaceC3354b.n(jU)) {
                boolValueOf = Boolean.valueOf(z11);
            } else {
                C3270q c3270qG03 = interfaceC3354b.g0(jU);
                if (c3270qG03 == null || (jC = interfaceC3354b.c(c3270qG03)) == null) {
                    jC = jU;
                }
                InterfaceC3428c interfaceC3428cR = interfaceC3354b.r(jC);
                ug.g gVarL0 = interfaceC3428cR != null ? interfaceC3354b.l0(interfaceC3428cR) : null;
                if (interfaceC3428cR == null || gVarL0 == null) {
                    a0 a0VarX = interfaceC3354b.X(jU);
                    if (interfaceC3354b.i0(a0VarX)) {
                        interfaceC3354b.k(jU);
                        Collection<ug.g> collectionW = interfaceC3354b.w(a0VarX);
                        if ((collectionW instanceof Collection) && collectionW.isEmpty()) {
                            z7 = true;
                            boolValueOf = Boolean.valueOf(z7);
                        } else {
                            Iterator<T> it = collectionW.iterator();
                            while (it.hasNext()) {
                                if (!i(c3260g2, z4, jP, (ug.g) it.next())) {
                                    z7 = false;
                                    break;
                                }
                            }
                            z7 = true;
                            boolValueOf = Boolean.valueOf(z7);
                        }
                    } else {
                        a0 a0VarX2 = interfaceC3354b.X(jP);
                        if (jP instanceof InterfaceC3428c) {
                            ug.l lVarF = f(interfaceC3354b, jU, jP);
                            boolValueOf = (lVarF == null && interfaceC3354b.b(lVarF, interfaceC3354b.X(jU))) ? Boolean.TRUE : null;
                        } else if (interfaceC3354b.i0(a0VarX2)) {
                            Collection<ug.g> collectionW2 = interfaceC3354b.w(a0VarX2);
                            if (!(collectionW2 instanceof Collection) || !collectionW2.isEmpty()) {
                                Iterator<T> it2 = collectionW2.iterator();
                                while (it2.hasNext()) {
                                    if (!(((ug.g) it2.next()) instanceof InterfaceC3428c)) {
                                        break;
                                    }
                                }
                                ug.l lVarF2 = f(interfaceC3354b, jU, jP);
                                if (lVarF2 == null) {
                                }
                            }
                        }
                    }
                } else {
                    if (interfaceC3354b.k(jU)) {
                        gVarL0 = interfaceC3354b.K(gVarL0);
                    } else if (interfaceC3354b.m(jU)) {
                        gVarL0 = interfaceC3354b.S(gVarL0);
                    }
                    if (i(c3260g2, z4, jP, gVarL0)) {
                        boolValueOf = Boolean.TRUE;
                    }
                }
            }
        } else if (z4.f27992a) {
            boolValueOf = Boolean.TRUE;
        } else if (!interfaceC3354b.k(jP) || interfaceC3354b.k(jU)) {
            J a10 = interfaceC3354b.t(jP, false);
            J b = interfaceC3354b.t(jU, false);
            kotlin.jvm.internal.l.f(a10, "a");
            kotlin.jvm.internal.l.f(b, "b");
            boolValueOf = Boolean.valueOf(P9.B.o(interfaceC3354b, a10, b));
        } else {
            boolValueOf = Boolean.FALSE;
        }
        if (boolValueOf != null) {
            zJ0 = boolValueOf.booleanValue();
        } else {
            ug.h hVarP = interfaceC3354b.p(gVarC);
            J jU2 = interfaceC3354b.U(gVarC2);
            if (!interfaceC3354b.k(jU2) && !interfaceC3354b.m(hVarP) && !interfaceC3354b.g(hVarP) && ((!(hVarP instanceof InterfaceC3428c) || !interfaceC3354b.k0((InterfaceC3428c) hVarP)) && !C3256c.a(z4, hVarP, Z.b.C0397b.f27998a))) {
                if (!interfaceC3354b.m(jU2) && !C3256c.a(z4, jU2, Z.b.d.f28000a) && !interfaceC3354b.H(hVarP)) {
                    a0 end = interfaceC3354b.X(jU2);
                    kotlin.jvm.internal.l.f(end, "end");
                    if (!C3256c.b(z4, hVarP, end)) {
                        z4.b();
                        ArrayDeque<ug.h> arrayDeque = z4.f27995g;
                        kotlin.jvm.internal.l.c(arrayDeque);
                        Ag.g gVar2 = z4.f27996h;
                        kotlin.jvm.internal.l.c(gVar2);
                        arrayDeque.push(hVarP);
                        while (!arrayDeque.isEmpty()) {
                            if (gVar2.b > 1000) {
                                throw new IllegalStateException(("Too many supertypes for type: " + hVarP + ". Supertypes = " + Xe.u.a0(gVar2, null, null, null, null, 63)).toString());
                            }
                            ug.h current = arrayDeque.pop();
                            kotlin.jvm.internal.l.e(current, "current");
                            if (gVar2.add(current)) {
                                Z.b bVar2 = interfaceC3354b.k(current) ? Z.b.c.f27999a : Z.b.C0397b.f27998a;
                                if (kotlin.jvm.internal.l.a(bVar2, Z.b.c.f27999a)) {
                                    bVar2 = null;
                                }
                                if (bVar2 == null) {
                                    continue;
                                } else {
                                    Iterator<ug.g> it3 = interfaceC3354b.w(interfaceC3354b.X(current)).iterator();
                                    while (it3.hasNext()) {
                                        ug.h hVarA = bVar2.a(z4, it3.next());
                                        if (C3256c.b(z4, hVarA, end)) {
                                            z4.a();
                                        } else {
                                            arrayDeque.add(hVarA);
                                        }
                                    }
                                }
                            }
                        }
                        z4.a();
                    }
                }
                return false;
            }
            J jP2 = interfaceC3354b.p(hVarP);
            J jU3 = interfaceC3354b.U(jU2);
            if (interfaceC3354b.V(jP2) || interfaceC3354b.V(jU3)) {
                if (a(interfaceC3354b, jP2) && a(interfaceC3354b, jU3)) {
                    bool = Boolean.TRUE;
                } else if (interfaceC3354b.V(jP2)) {
                    bool = b(interfaceC3354b, z4, jP2, jU3, false) ? Boolean.TRUE : null;
                } else if (interfaceC3354b.V(jU3)) {
                    a0 a0VarX3 = interfaceC3354b.X(jP2);
                    if (a0VarX3 instanceof ug.f) {
                        Collection<ug.g> collectionW3 = interfaceC3354b.w(a0VarX3);
                        if (!(collectionW3 instanceof Collection) || !collectionW3.isEmpty()) {
                            Iterator<T> it4 = collectionW3.iterator();
                            while (it4.hasNext()) {
                                J jH = interfaceC3354b.h((ug.g) it4.next());
                                if (jH != null && interfaceC3354b.V(jH)) {
                                    break;
                                }
                            }
                            if (!b(interfaceC3354b, z4, jU3, jP2, true)) {
                                bool = Boolean.TRUE;
                            }
                        } else if (!b(interfaceC3354b, z4, jU3, jP2, true)) {
                        }
                    }
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
                a0 superConstructor = interfaceC3354b.X(jU2);
                if ((interfaceC3354b.j(interfaceC3354b.X(hVarP), superConstructor) && interfaceC3354b.A(superConstructor) == 0) || interfaceC3354b.I(interfaceC3354b.X(jU2))) {
                    return true;
                }
                kotlin.jvm.internal.l.f(superConstructor, "superConstructor");
                if (interfaceC3354b.H(hVarP)) {
                    listC = d(z4, hVarP, superConstructor);
                } else if (interfaceC3354b.f0(superConstructor) || interfaceC3354b.l(superConstructor)) {
                    Ag.f<ug.h> fVar = new Ag.f();
                    z4.b();
                    ArrayDeque<ug.h> arrayDeque2 = z4.f27995g;
                    kotlin.jvm.internal.l.c(arrayDeque2);
                    Ag.g gVar3 = z4.f27996h;
                    kotlin.jvm.internal.l.c(gVar3);
                    arrayDeque2.push(hVarP);
                    while (!arrayDeque2.isEmpty()) {
                        if (gVar3.b > 1000) {
                            throw new IllegalStateException(("Too many supertypes for type: " + hVarP + ". Supertypes = " + Xe.u.a0(gVar3, null, null, null, null, 63)).toString());
                        }
                        ug.h current2 = arrayDeque2.pop();
                        kotlin.jvm.internal.l.e(current2, "current");
                        if (gVar3.add(current2)) {
                            if (interfaceC3354b.H(current2)) {
                                fVar.add(current2);
                                bVar = Z.b.c.f27999a;
                            } else {
                                bVar = Z.b.C0397b.f27998a;
                            }
                            if (kotlin.jvm.internal.l.a(bVar, Z.b.c.f27999a)) {
                                bVar = null;
                            }
                            if (bVar != null) {
                                Iterator<ug.g> it5 = interfaceC3354b.w(interfaceC3354b.X(current2)).iterator();
                                while (it5.hasNext()) {
                                    arrayDeque2.add(bVar.a(z4, it5.next()));
                                }
                            }
                        }
                    }
                    z4.a();
                    ArrayList arrayList = new ArrayList();
                    for (ug.h it6 : fVar) {
                        kotlin.jvm.internal.l.e(it6, "it");
                        Xe.q.H(arrayList, d(z4, it6, superConstructor));
                    }
                    listC = arrayList;
                } else {
                    listC = c(z4, hVarP, superConstructor);
                }
                List<ug.h> list = listC;
                int i10 = 10;
                ArrayList<ug.h> arrayList2 = new ArrayList(Xe.m.y(list, 10));
                for (ug.h hVar : list) {
                    J jH2 = interfaceC3354b.h(z4.c(hVar));
                    if (jH2 != null) {
                        hVar = jH2;
                    }
                    arrayList2.add(hVar);
                }
                int size = arrayList2.size();
                if (size == 0) {
                    a0 a0VarX4 = interfaceC3354b.X(hVarP);
                    if (interfaceC3354b.f0(a0VarX4)) {
                        zJ0 = interfaceC3354b.j0(a0VarX4);
                    } else if (!interfaceC3354b.j0(interfaceC3354b.X(hVarP))) {
                        z4.b();
                        ArrayDeque<ug.h> arrayDeque3 = z4.f27995g;
                        kotlin.jvm.internal.l.c(arrayDeque3);
                        Ag.g gVar4 = z4.f27996h;
                        kotlin.jvm.internal.l.c(gVar4);
                        arrayDeque3.push(hVarP);
                        while (!arrayDeque3.isEmpty()) {
                            if (gVar4.b > 1000) {
                                throw new IllegalStateException(("Too many supertypes for type: " + hVarP + ". Supertypes = " + Xe.u.a0(gVar4, null, null, null, null, 63)).toString());
                            }
                            ug.h current3 = arrayDeque3.pop();
                            kotlin.jvm.internal.l.e(current3, "current");
                            if (gVar4.add(current3)) {
                                Z.b bVar3 = interfaceC3354b.H(current3) ? Z.b.c.f27999a : Z.b.C0397b.f27998a;
                                if (kotlin.jvm.internal.l.a(bVar3, Z.b.c.f27999a)) {
                                    bVar3 = null;
                                }
                                if (bVar3 == null) {
                                    continue;
                                } else {
                                    Iterator<ug.g> it7 = interfaceC3354b.w(interfaceC3354b.X(current3)).iterator();
                                    while (it7.hasNext()) {
                                        ug.h hVarA2 = bVar3.a(z4, it7.next());
                                        if (interfaceC3354b.j0(interfaceC3354b.X(hVarA2))) {
                                            z4.a();
                                        } else {
                                            arrayDeque3.add(hVarA2);
                                        }
                                    }
                                }
                            }
                        }
                        z4.a();
                        return false;
                    }
                } else {
                    if (size == 1) {
                        return h(z4, interfaceC3354b.i((ug.h) Xe.u.U(arrayList2)), jU2);
                    }
                    C3426a c3426a = new C3426a(interfaceC3354b.A(superConstructor));
                    int iA = interfaceC3354b.A(superConstructor);
                    int i11 = 0;
                    boolean z12 = false;
                    while (i11 < iA) {
                        z12 = (z12 || interfaceC3354b.q(interfaceC3354b.N(superConstructor, i11)) != 2) ? z10 : false;
                        if (!z12) {
                            ArrayList arrayList3 = new ArrayList(Xe.m.y(arrayList2, i10));
                            for (ug.h hVar2 : arrayList2) {
                                ug.j jVarE0 = interfaceC3354b.e0(hVar2, i11);
                                if (jVarE0 != null) {
                                    if (interfaceC3354b.C(jVarE0) != 3) {
                                        jVarE0 = null;
                                    }
                                    if (jVarE0 != null && (q0VarD0 = interfaceC3354b.d0(jVarE0)) != null) {
                                        arrayList3.add(q0VarD0);
                                    }
                                }
                                throw new IllegalStateException(("Incorrect type: " + hVar2 + ", subType: " + hVarP + ", superType: " + jU2).toString());
                            }
                            c3426a.add(interfaceC3354b.e(interfaceC3354b.f(arrayList3)));
                        }
                        i11++;
                        z10 = true;
                        i10 = 10;
                    }
                    if (z12 || !h(z4, c3426a, jU2)) {
                        C3259f c3259f = new C3259f(arrayList2, z4, interfaceC3354b, jU2);
                        Z.a.C0396a c0396a = new Z.a.C0396a();
                        c3259f.invoke(c0396a);
                        return c0396a.f27997a;
                    }
                }
                return true;
            }
        }
        return zJ0;
    }

    public static boolean j(InterfaceC3354b interfaceC3354b, ug.g gVar, ug.g gVar2, ug.k kVar) {
        Bf.Z zT;
        Cf.a aVarH = interfaceC3354b.h(gVar);
        if (!(aVarH instanceof InterfaceC3428c)) {
            return false;
        }
        InterfaceC3428c interfaceC3428c = (InterfaceC3428c) aVarH;
        if (interfaceC3354b.c0(interfaceC3428c) || !interfaceC3354b.G(interfaceC3354b.Y(interfaceC3354b.a(interfaceC3428c))) || interfaceC3354b.W(interfaceC3428c) != EnumC3427b.f28838a) {
            return false;
        }
        a0 a0VarZ = interfaceC3354b.z(gVar2);
        ug.o oVar = a0VarZ instanceof ug.o ? (ug.o) a0VarZ : null;
        return (oVar == null || (zT = interfaceC3354b.T(oVar)) == null || !interfaceC3354b.b(zT, kVar)) ? false : true;
    }
}
