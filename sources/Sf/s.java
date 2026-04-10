package Sf;

import A.B2;
import A.C0535a3;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0759l;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.P;
import Bf.Z;
import Bf.d0;
import Cf.h;
import Ef.C0802e;
import Ef.O;
import Eg.J;
import Kf.C;
import Kf.C0904e;
import Kf.EnumC0902c;
import Kf.F;
import Rf.InterfaceC1047a;
import Sf.a;
import ag.C1196c;
import gg.C2653c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.D;
import rg.AbstractC3250C;
import rg.a0;
import rg.o0;
import sg.InterfaceC3354b;

/* JADX INFO: loaded from: classes6.dex */
public final class s {
    public final AbstractC3250C a(Mf.a aVar, InterfaceC0748a interfaceC0748a, boolean z4, Nf.g gVar, EnumC0902c enumC0902c, w wVar, boolean z7, lf.l lVar) {
        u uVar = new u(interfaceC0748a, z4, gVar, enumC0902c, false);
        AbstractC3250C abstractC3250C = (AbstractC3250C) lVar.invoke(aVar);
        Collection<? extends InterfaceC0749b> overriddenDescriptors = aVar.k();
        kotlin.jvm.internal.l.e(overriddenDescriptors, "overriddenDescriptors");
        Collection<? extends InterfaceC0749b> collection = overriddenDescriptors;
        ArrayList arrayList = new ArrayList(Xe.m.y(collection, 10));
        for (InterfaceC0749b it : collection) {
            kotlin.jvm.internal.l.e(it, "it");
            arrayList.add((AbstractC3250C) lVar.invoke(it));
        }
        return b(uVar, abstractC3250C, arrayList, wVar, z7);
    }

    /* JADX DEBUG: Type inference failed for r3v50. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r6v2. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0410  */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r7v10, types: [Kf.e] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC3250C b(u uVar, AbstractC3250C abstractC3250C, List<? extends AbstractC3250C> list, w wVar, boolean z4) {
        int size;
        h[] hVarArr;
        i iVar;
        Iterable iterableE0;
        i iVar2;
        Z zQ;
        boolean z7;
        EnumC0902c enumC0902c;
        Iterable annotations;
        Nf.g gVar;
        InterfaceC0759l interfaceC0759l;
        sg.o oVar;
        int i10;
        l lVarB;
        h hVar;
        Iterator it;
        C0904e c0904e;
        i iVar3;
        a0 a0VarZ;
        Iterator it2;
        int i11;
        boolean z10;
        k kVar;
        Iterator it3;
        k kVar2;
        boolean z11;
        sg.o oVar2;
        h hVar2;
        ug.g gVar2;
        k kVarC;
        int iD;
        List<? extends AbstractC3250C> list2 = list;
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        ArrayList arrayListD = uVar.d(abstractC3250C);
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList.add(uVar.d((ug.g) it4.next()));
        }
        Nf.g gVar3 = uVar.f8478c;
        boolean z12 = uVar.b;
        if (!z12 || ((list2 instanceof Collection) && list2.isEmpty())) {
            size = arrayListD.size();
        } else {
            for (ug.g other : list2) {
                kotlin.jvm.internal.l.f(other, "other");
                if (!gVar3.f5867a.f5857u.c(abstractC3250C, (AbstractC3250C) other)) {
                    size = 1;
                    break;
                }
            }
            size = arrayListD.size();
        }
        h[] hVarArr2 = new h[size];
        int i12 = 0;
        while (i12 < size) {
            a.C0099a c0099a = (a.C0099a) arrayListD.get(i12);
            ug.g gVar4 = c0099a.f8422a;
            k kVar3 = k.b;
            k kVar4 = k.f8437c;
            sg.o oVar3 = sg.o.f28369a;
            i iVar4 = i.b;
            i iVar5 = i.f8434a;
            k kVar5 = k.f8436a;
            int i13 = size;
            InterfaceC0759l interfaceC0759l2 = uVar.f8477a;
            ArrayList arrayList2 = arrayListD;
            ug.l lVar = c0099a.f8423c;
            if (gVar4 == null) {
                if (lVar == null) {
                    hVarArr = hVarArr2;
                    iD = 0;
                } else {
                    if (!(lVar instanceof Z)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(lVar);
                        sb2.append(", ");
                        throw new IllegalArgumentException(B2.h(D.f23411a, lVar.getClass(), sb2).toString());
                    }
                    int iR = ((Z) lVar).r();
                    hVarArr = hVarArr2;
                    androidx.appcompat.widget.a.i(iR, "this.variance");
                    iD = C0535a3.d(iR);
                }
                if (iD == 1) {
                    hVar = h.e;
                    iVar = iVar5;
                    interfaceC0759l = interfaceC0759l2;
                    gVar = gVar3;
                    z7 = z12;
                    iVar2 = iVar4;
                    i10 = i12;
                    oVar = oVar3;
                }
                ArrayList<h> arrayList3 = new ArrayList();
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    int i14 = i10;
                    a.C0099a c0099a2 = (a.C0099a) Xe.u.X(i14, (List) it2.next());
                    if (c0099a2 == null || (gVar2 = c0099a2.f8422a) == null) {
                        oVar2 = oVar;
                        hVar2 = null;
                    } else {
                        k kVarC2 = a.c(gVar2);
                        if (kVarC2 == null) {
                            AbstractC3250C abstractC3250CH = E2.x.h((AbstractC3250C) gVar2);
                            kVarC = abstractC3250CH != null ? a.c(abstractC3250CH) : null;
                        } else {
                            kVarC = kVarC2;
                        }
                        String str = Af.c.f923a;
                        oVar2 = oVar;
                        hVar2 = new h(kVarC, Af.c.f930k.containsKey(uVar.f(oVar2.p(gVar2))) ? iVar : Af.c.f929j.containsKey(uVar.f(oVar2.U(gVar2))) ? iVar2 : null, oVar2.m(gVar2) || (((AbstractC3250C) gVar2).G0() instanceof j), kVarC != kVarC2);
                    }
                    if (hVar2 != null) {
                        arrayList3.add(hVar2);
                    }
                    i10 = i14;
                    oVar = oVar2;
                }
                i11 = i10;
                boolean z13 = i11 != 0 && z7;
                if (i11 != 0) {
                    InterfaceC0759l interfaceC0759l3 = interfaceC0759l;
                    z10 = (interfaceC0759l3 instanceof d0) && ((d0) interfaceC0759l3).v0() != null;
                }
                ArrayList arrayList4 = new ArrayList();
                for (h hVar3 : arrayList3) {
                    k kVar6 = hVar3.d ? null : hVar3.f8432a;
                    if (kVar6 != null) {
                        arrayList4.add(kVar6);
                    }
                }
                Set setW0 = Xe.u.w0(arrayList4);
                boolean z14 = hVar.d;
                k kVar7 = hVar.f8432a;
                k kVar8 = !z14 ? null : kVar7;
                kVar = kVar8 != kVar5 ? kVar5 : (k) Ch.j.f(setW0, kVar4, kVar3, kVar8, z13);
                if (kVar != null) {
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        k kVar9 = ((h) it5.next()).f8432a;
                        if (kVar9 != null) {
                            arrayList5.add(kVar9);
                        }
                    }
                    Set setW02 = Xe.u.w0(arrayList5);
                    if (kVar7 != kVar5) {
                        kVar5 = (k) Ch.j.f(setW02, kVar4, kVar3, kVar7, z13);
                    }
                } else {
                    kVar5 = kVar;
                }
                ArrayList arrayList6 = new ArrayList();
                it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    i iVar6 = ((h) it3.next()).b;
                    if (iVar6 != null) {
                        arrayList6.add(iVar6);
                    }
                }
                i iVar7 = (i) Ch.j.f(Xe.u.w0(arrayList6), iVar2, iVar, hVar.b, z13);
                kVar2 = (kVar5 != null || z4 || (z10 && kVar5 == kVar3)) ? null : kVar5;
                if (kVar2 == kVar4) {
                    if (!hVar.f8433c) {
                        if (!arrayList3.isEmpty()) {
                            Iterator it6 = arrayList3.iterator();
                            while (it6.hasNext()) {
                                if (((h) it6.next()).f8433c) {
                                }
                            }
                        }
                        z11 = false;
                    }
                    z11 = true;
                    break;
                }
                z11 = false;
                hVarArr[i11] = new h(kVar2, iVar7, z11, kVar2 == null && kVar != kVar5);
                i12 = i11 + 1;
                size = i13;
                arrayListD = arrayList2;
                hVarArr2 = hVarArr;
                z12 = z7;
                gVar3 = gVar;
            } else {
                hVarArr = hVarArr2;
            }
            boolean z15 = lVar == null;
            Xe.w wVar2 = Xe.w.f10168a;
            ug.g gVar5 = c0099a.f8422a;
            if (gVar5 != null) {
                iVar = iVar5;
                iterableE0 = ((AbstractC3250C) gVar5).getAnnotations();
            } else {
                iVar = iVar5;
                iterableE0 = wVar2;
            }
            if (gVar5 == null || (a0VarZ = oVar3.z(gVar5)) == null) {
                iVar2 = iVar4;
                zQ = null;
            } else {
                zQ = InterfaceC3354b.a.q(a0VarZ);
                iVar2 = iVar4;
            }
            EnumC0902c enumC0902c2 = EnumC0902c.TYPE_PARAMETER_BOUNDS;
            z7 = z12;
            EnumC0902c enumC0902c3 = uVar.d;
            boolean z16 = enumC0902c3 == enumC0902c2;
            if (z15) {
                enumC0902c = enumC0902c3;
                if (!z16) {
                    gVar3.f5867a.f5856t.getClass();
                }
                if (interfaceC0759l2 == null || (annotations = interfaceC0759l2.getAnnotations()) == null) {
                    annotations = wVar2;
                }
                iterableE0 = Xe.u.e0(annotations, iterableE0);
            } else {
                enumC0902c = enumC0902c3;
            }
            C0904e c0904eE = uVar.e();
            c0904eE.getClass();
            Iterator it7 = iterableE0.iterator();
            gVar = gVar3;
            i iVar8 = null;
            ?? r72 = c0904eE;
            while (true) {
                if (!it7.hasNext()) {
                    interfaceC0759l = interfaceC0759l2;
                    break;
                }
                interfaceC0759l = interfaceC0759l2;
                C1196c c1196cE = r72.e(it7.next());
                ?? r26 = r72;
                if (C.f4415o.contains(c1196cE)) {
                    iVar3 = iVar;
                } else if (C.f4416p.contains(c1196cE)) {
                    iVar3 = iVar2;
                } else {
                    continue;
                    interfaceC0759l2 = interfaceC0759l;
                    r72 = r26;
                }
                if (iVar8 != null && iVar8 != iVar3) {
                    iVar8 = null;
                    break;
                }
                iVar8 = iVar3;
                interfaceC0759l2 = interfaceC0759l;
                r72 = r26;
            }
            C0904e c0904eE2 = uVar.e();
            c cVar = new c(uVar, c0099a);
            c0904eE2.getClass();
            Iterator it8 = iterableE0.iterator();
            oVar = oVar3;
            l lVar2 = null;
            while (it8.hasNext()) {
                i10 = i12;
                l lVarC = c0904eE2.c(cVar, it8.next());
                if (lVar2 == null) {
                    it = it8;
                    c0904e = c0904eE2;
                } else {
                    if (lVarC == null || lVarC.equals(lVar2)) {
                        it = it8;
                        c0904e = c0904eE2;
                    } else {
                        it = it8;
                        boolean z17 = lVar2.b;
                        c0904e = c0904eE2;
                        boolean z18 = lVarC.b;
                        if (!z18 || z17) {
                            if (z18 || !z17) {
                                lVar2 = null;
                                break;
                            }
                        }
                    }
                    i12 = i10;
                    it8 = it;
                    c0904eE2 = c0904e;
                }
                lVar2 = lVarC;
                i12 = i10;
                it8 = it;
                c0904eE2 = c0904e;
            }
            i10 = i12;
            if (lVar2 != null) {
                k kVar10 = lVar2.f8438a;
                hVar = new h(kVar10, iVar8, kVar10 == kVar4 && zQ != null, lVar2.b);
            } else {
                EnumC0902c enumC0902c4 = (z15 || z16) ? enumC0902c : EnumC0902c.TYPE_USE;
                Kf.x xVar = c0099a.b;
                Kf.r rVar = xVar != null ? xVar.f4477a.get(enumC0902c4) : null;
                l lVarB2 = zQ != null ? uVar.b(zQ) : null;
                l lVarA = lVarB2 != null ? l.a(lVarB2, kVar4, false, 2) : rVar != null ? rVar.f4466a : null;
                boolean z19 = (lVarB2 != null ? lVarB2.f8438a : null) == kVar4 || !(zQ == null || rVar == null || !rVar.f4467c);
                if (lVar == null || (lVarB = uVar.b(lVar)) == null) {
                    lVarB = null;
                } else if (lVarB.f8438a == kVar3) {
                    lVarB = l.a(lVarB, kVar5, false, 2);
                }
                if (lVarB != null) {
                    if (lVarA == null) {
                        lVarA = lVarB;
                    } else {
                        boolean z20 = lVarA.b;
                        boolean z21 = lVarB.b;
                        if (!z21 || z20) {
                            if (z21 || !z20) {
                                k kVar11 = lVarB.f8438a;
                                k kVar12 = lVarA.f8438a;
                                if (kVar11.compareTo(kVar12) >= 0 && kVar11.compareTo(kVar12) > 0) {
                                }
                            }
                        }
                    }
                }
                hVar = new h(lVarA != null ? lVarA.f8438a : null, iVar8, z19, lVarA != null && lVarA.b);
            }
            ArrayList<h> arrayList32 = new ArrayList();
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
            }
            i11 = i10;
            if (i11 != 0) {
            }
            if (i11 != 0) {
            }
            ArrayList arrayList42 = new ArrayList();
            while (r7.hasNext()) {
            }
            Set setW03 = Xe.u.w0(arrayList42);
            boolean z142 = hVar.d;
            k kVar72 = hVar.f8432a;
            if (!z142) {
            }
            if (kVar8 != kVar5) {
            }
            if (kVar != null) {
            }
            ArrayList arrayList62 = new ArrayList();
            it3 = arrayList32.iterator();
            while (it3.hasNext()) {
            }
            i iVar72 = (i) Ch.j.f(Xe.u.w0(arrayList62), iVar2, iVar, hVar.b, z13);
            if (kVar5 != null) {
            }
            if (kVar2 == kVar4) {
            }
            hVarArr[i11] = new h(kVar2, iVar72, z11, kVar2 == null && kVar != kVar5);
            i12 = i11 + 1;
            size = i13;
            arrayListD = arrayList2;
            hVarArr2 = hVarArr;
            z12 = z7;
            gVar3 = gVar;
        }
        return g.b(abstractC3250C.G0(), new b(wVar, hVarArr2), 0, uVar.e).f8429a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0314 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList c(Nf.g gVar, Collection collection) {
        Cf.h annotations;
        AbstractC3250C type;
        boolean z4;
        Iterator it;
        M m4;
        boolean z7;
        EnumC0902c enumC0902c;
        AbstractC3250C returnType;
        o oVar;
        boolean z10;
        ArrayList arrayList;
        Iterator it2;
        boolean z11;
        boolean z12;
        AbstractC3250C type2;
        List<w> list;
        O o10;
        Nf.g c6 = gVar;
        kotlin.jvm.internal.l.f(c6, "c");
        Collection collection2 = collection;
        int i10 = 10;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(collection2, 10));
        Iterator it3 = collection2.iterator();
        while (it3.hasNext()) {
            InterfaceC0748a interfaceC0748aJ = (InterfaceC0749b) it3.next();
            if (interfaceC0748aJ instanceof Mf.a) {
                Mf.a aVar = (Mf.a) interfaceC0748aJ;
                if (aVar.getKind() != InterfaceC0749b.a.b || aVar.a().k().size() != 1) {
                    InterfaceC0755h interfaceC0755hD = J.d(interfaceC0748aJ);
                    if (interfaceC0755hD == null) {
                        annotations = interfaceC0748aJ.getAnnotations();
                    } else {
                        Of.e eVar = interfaceC0755hD instanceof Of.e ? (Of.e) interfaceC0755hD : null;
                        List list2 = eVar != null ? (List) eVar.f6292k.getValue() : null;
                        List list3 = list2;
                        if (list3 == null || list3.isEmpty()) {
                            annotations = interfaceC0748aJ.getAnnotations();
                        } else {
                            List list4 = list2;
                            ArrayList arrayList3 = new ArrayList(Xe.m.y(list4, i10));
                            Iterator it4 = list4.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(new Of.d(c6, (InterfaceC1047a) it4.next(), true));
                            }
                            ArrayList arrayListE0 = Xe.u.e0(interfaceC0748aJ.getAnnotations(), arrayList3);
                            annotations = arrayListE0.isEmpty() ? h.a.f1738a : new Cf.i(arrayListE0);
                        }
                    }
                    Nf.g gVarB = Nf.b.b(c6, annotations);
                    InterfaceC0748a interfaceC0748a = (!(interfaceC0748aJ instanceof Mf.g) || (o10 = ((Mf.g) interfaceC0748aJ).f2298x) == null || o10.e) ? interfaceC0748aJ : o10;
                    P pB0 = aVar.b0();
                    EnumC0902c enumC0902c2 = EnumC0902c.VALUE_PARAMETER;
                    if (pB0 != null) {
                        InterfaceC0767u interfaceC0767u = interfaceC0748a instanceof InterfaceC0767u ? (InterfaceC0767u) interfaceC0748a : null;
                        InterfaceC0748a interfaceC0748a2 = interfaceC0767u != null ? (d0) interfaceC0767u.R(Mf.e.f5565e0) : null;
                        type = a((Mf.a) interfaceC0748aJ, interfaceC0748a2, false, interfaceC0748a2 != null ? Nf.b.b(gVarB, interfaceC0748a2.getAnnotations()) : gVarB, enumC0902c2, null, false, p.f8470a);
                    } else {
                        type = null;
                    }
                    Mf.e eVar2 = interfaceC0748aJ instanceof Mf.e ? (Mf.e) interfaceC0748aJ : null;
                    if (eVar2 != null) {
                        InterfaceC0758k interfaceC0758kD = eVar2.d();
                        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String strD = C0535a3.D((InterfaceC0752e) interfaceC0758kD, Tf.u.a(eVar2, 3));
                        n nVar = strD != null ? (n) m.d.get(strD) : null;
                        if (nVar != null) {
                            nVar.b.size();
                            aVar.e().size();
                        }
                        Kf.w javaTypeEnhancementState = c6.f5867a.f5858v;
                        kotlin.jvm.internal.l.f(javaTypeEnhancementState, "javaTypeEnhancementState");
                        int i11 = 0;
                        if (javaTypeEnhancementState.b.invoke(Kf.u.f4470a) == F.STRICT) {
                            if ((interfaceC0748aJ instanceof InterfaceC0767u) && kotlin.jvm.internal.l.a(interfaceC0748aJ.R(Mf.e.f5566f0), Boolean.TRUE)) {
                                z4 = true;
                            }
                            List<d0> listE = interfaceC0748a.e();
                            kotlin.jvm.internal.l.e(listE, "annotationOwnerForMember.valueParameters");
                            List<d0> list5 = listE;
                            ArrayList arrayList4 = new ArrayList(Xe.m.y(list5, i10));
                            for (d0 d0Var : list5) {
                                Iterator it5 = it3;
                                ArrayList arrayList5 = arrayList4;
                                arrayList5.add(a((Mf.a) interfaceC0748aJ, d0Var, false, d0Var != null ? Nf.b.b(gVarB, d0Var.getAnnotations()) : gVarB, enumC0902c2, (nVar == null || (list = nVar.b) == null) ? null : (w) Xe.u.X(d0Var.getIndex(), list), z4, new C0802e(d0Var, 2)));
                                arrayList4 = arrayList5;
                                it3 = it5;
                            }
                            it = it3;
                            ArrayList arrayList6 = arrayList4;
                            m4 = !(interfaceC0748aJ instanceof M) ? (M) interfaceC0748aJ : null;
                            if (m4 == null) {
                                z7 = true;
                                if (Ag.c.w(m4)) {
                                    enumC0902c = EnumC0902c.FIELD;
                                }
                                EnumC0902c enumC0902c3 = enumC0902c;
                                Mf.a aVar2 = (Mf.a) interfaceC0748aJ;
                                AbstractC3250C abstractC3250CA = a(aVar2, interfaceC0748a, true, gVarB, enumC0902c3, nVar != null ? nVar.f8468a : null, false, q.f8471a);
                                returnType = aVar.getReturnType();
                                kotlin.jvm.internal.l.c(returnType);
                                oVar = o.f8469a;
                                if (o0.c(returnType, oVar)) {
                                    z10 = z7;
                                    We.j jVar = z10 ? new We.j(C2653c.f22291a, new Kf.l(aVar2)) : null;
                                    if (type != null || abstractC3250CA != null) {
                                        if (type == null) {
                                            P pB02 = aVar.b0();
                                            type = pB02 != null ? pB02.getType() : null;
                                        }
                                        i10 = 10;
                                        arrayList = new ArrayList(Xe.m.y(arrayList6, 10));
                                        it2 = arrayList6.iterator();
                                        while (true) {
                                            int i12 = i11;
                                            if (it2.hasNext()) {
                                                Object next = it2.next();
                                                i11 = i12 + 1;
                                                if (i12 < 0) {
                                                    Xe.m.E();
                                                    throw null;
                                                }
                                                AbstractC3250C type3 = (AbstractC3250C) next;
                                                if (type3 == null) {
                                                    type3 = aVar.e().get(i12).getType();
                                                    kotlin.jvm.internal.l.e(type3, "valueParameters[index].type");
                                                }
                                                arrayList.add(type3);
                                            } else {
                                                if (abstractC3250CA == null) {
                                                    abstractC3250CA = aVar.getReturnType();
                                                    kotlin.jvm.internal.l.c(abstractC3250CA);
                                                }
                                                interfaceC0748aJ = aVar.J(type, arrayList, abstractC3250CA, jVar);
                                            }
                                        }
                                    } else if (arrayList6.isEmpty()) {
                                        z11 = false;
                                        if (z11 && jVar == null) {
                                            i10 = 10;
                                        }
                                    } else {
                                        Iterator it6 = arrayList6.iterator();
                                        while (it6.hasNext()) {
                                            if (((AbstractC3250C) it6.next()) != null ? z7 : false) {
                                                z11 = z7;
                                                break;
                                            }
                                        }
                                        z11 = false;
                                        if (z11) {
                                            if (type == null) {
                                            }
                                            i10 = 10;
                                            arrayList = new ArrayList(Xe.m.y(arrayList6, 10));
                                            it2 = arrayList6.iterator();
                                            while (true) {
                                                int i122 = i11;
                                                if (it2.hasNext()) {
                                                }
                                                arrayList.add(type3);
                                            }
                                        }
                                    }
                                } else {
                                    P pB03 = aVar.b0();
                                    if (!((pB03 == null || (type2 = pB03.getType()) == null) ? false : o0.d(type2, oVar, null))) {
                                        List<d0> valueParameters = aVar.e();
                                        kotlin.jvm.internal.l.e(valueParameters, "valueParameters");
                                        List<d0> list6 = valueParameters;
                                        if ((list6 instanceof Collection) && list6.isEmpty()) {
                                            z12 = false;
                                            if (z12) {
                                            }
                                            if (z10) {
                                            }
                                            if (type != null) {
                                            }
                                        } else {
                                            Iterator<T> it7 = list6.iterator();
                                            while (it7.hasNext()) {
                                                AbstractC3250C type4 = ((d0) it7.next()).getType();
                                                kotlin.jvm.internal.l.e(type4, "it.type");
                                                if (o0.c(type4, o.f8469a)) {
                                                    z12 = z7;
                                                    break;
                                                }
                                            }
                                            z12 = false;
                                            if (z12) {
                                                z10 = false;
                                            }
                                            if (z10) {
                                            }
                                            if (type != null) {
                                                if (type == null) {
                                                }
                                                i10 = 10;
                                                arrayList = new ArrayList(Xe.m.y(arrayList6, 10));
                                                it2 = arrayList6.iterator();
                                                while (true) {
                                                    int i1222 = i11;
                                                    if (it2.hasNext()) {
                                                    }
                                                    arrayList.add(type3);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                z7 = true;
                            }
                            enumC0902c = EnumC0902c.METHOD_RETURN_TYPE;
                            EnumC0902c enumC0902c32 = enumC0902c;
                            Mf.a aVar22 = (Mf.a) interfaceC0748aJ;
                            AbstractC3250C abstractC3250CA2 = a(aVar22, interfaceC0748a, true, gVarB, enumC0902c32, nVar != null ? nVar.f8468a : null, false, q.f8471a);
                            returnType = aVar.getReturnType();
                            kotlin.jvm.internal.l.c(returnType);
                            oVar = o.f8469a;
                            if (o0.c(returnType, oVar)) {
                            }
                        } else {
                            gVarB.f5867a.f5856t.getClass();
                        }
                        z4 = false;
                        List<d0> listE2 = interfaceC0748a.e();
                        kotlin.jvm.internal.l.e(listE2, "annotationOwnerForMember.valueParameters");
                        List<d0> list52 = listE2;
                        ArrayList arrayList42 = new ArrayList(Xe.m.y(list52, i10));
                        while (r7.hasNext()) {
                        }
                        it = it3;
                        ArrayList arrayList62 = arrayList42;
                        if (!(interfaceC0748aJ instanceof M)) {
                        }
                        if (m4 == null) {
                        }
                        enumC0902c = EnumC0902c.METHOD_RETURN_TYPE;
                        EnumC0902c enumC0902c322 = enumC0902c;
                        Mf.a aVar222 = (Mf.a) interfaceC0748aJ;
                        AbstractC3250C abstractC3250CA22 = a(aVar222, interfaceC0748a, true, gVarB, enumC0902c322, nVar != null ? nVar.f8468a : null, false, q.f8471a);
                        returnType = aVar.getReturnType();
                        kotlin.jvm.internal.l.c(returnType);
                        oVar = o.f8469a;
                        if (o0.c(returnType, oVar)) {
                        }
                    }
                }
            } else {
                it = it3;
            }
            arrayList2.add(interfaceC0748aJ);
            c6 = gVar;
            it3 = it;
        }
        return arrayList2;
    }
}
