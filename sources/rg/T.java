package rg;

import A3.s2;
import Bf.InterfaceC0755h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kg.i;
import rg.U;
import rg.Y;
import tg.C3393i;
import tg.EnumC3392h;
import vg.C3556a;
import vg.C3557b;

/* JADX INFO: loaded from: classes6.dex */
public final class T {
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
    public static Y b(q0 q0Var, Y y10) {
        if (Eg.J.f(q0Var)) {
            return q0Var.C0();
        }
        Y other = q0Var.C0();
        y10.getClass();
        kotlin.jvm.internal.l.f(other, "other");
        if (y10.isEmpty() && other.isEmpty()) {
            return y10;
        }
        ArrayList arrayList = new ArrayList();
        Collection<Integer> collectionValues = Y.b.f30200a.values();
        kotlin.jvm.internal.l.e(collectionValues, "idPerType.values");
        Iterator<Integer> it = collectionValues.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            W w5 = (W) y10.f30158a.get(iIntValue);
            W w10 = (W) other.f30158a.get(iIntValue);
            Ag.a.e(arrayList, w5 == null ? w10 != null ? w10.a(w5) : null : w5.a(w10));
        }
        return Y.a.c(arrayList);
    }

    public final void a(Cf.h hVar, Cf.h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator<Cf.c> it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().c());
        }
        Iterator<Cf.c> it2 = hVar2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(it2.next().c());
        }
    }

    public final J c(U u10, Y y10, boolean z4, int i10, boolean z7) {
        Bf.Y y11 = u10.b;
        f0 f0VarD = d(new h0(1, y11.u0()), u10, null, i10);
        AbstractC3250C type = f0VarD.getType();
        kotlin.jvm.internal.l.e(type, "expandedProjection.type");
        J jA = k0.a(type);
        if (Eg.J.f(jA)) {
            return jA;
        }
        f0VarD.b();
        a(jA.getAnnotations(), C3265l.a(y10));
        if (!Eg.J.f(jA)) {
            jA = k0.d(jA, null, b(jA, y10), 1);
        }
        J j10 = o0.j(jA, z4);
        kotlin.jvm.internal.l.e(j10, "expandedType.combineAttr…fNeeded(it, isNullable) }");
        if (!z7) {
            return j10;
        }
        a0 a0VarI = y11.i();
        kotlin.jvm.internal.l.e(a0VarI, "descriptor.typeConstructor");
        return N.c(j10, C3251D.f(u10.f27989c, i.b.b, y10, a0VarI, z4));
    }

    public final f0 d(f0 f0Var, U u10, Bf.Z z4, int i10) {
        int iR;
        AbstractC3250C abstractC3250CD;
        f0 h0Var;
        Bf.Y y10 = u10.b;
        if (i10 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + y10.getName());
        }
        if (f0Var.a()) {
            kotlin.jvm.internal.l.c(z4);
            return o0.k(z4);
        }
        AbstractC3250C type = f0Var.getType();
        kotlin.jvm.internal.l.e(type, "underlyingProjection.type");
        a0 constructor = type.D0();
        kotlin.jvm.internal.l.f(constructor, "constructor");
        InterfaceC0755h interfaceC0755hC = constructor.c();
        f0 f0Var2 = interfaceC0755hC instanceof Bf.Z ? u10.d.get(interfaceC0755hC) : null;
        V v2 = V.f27990a;
        if (f0Var2 != null) {
            if (f0Var2.a()) {
                kotlin.jvm.internal.l.c(z4);
                return o0.k(z4);
            }
            q0 q0VarG0 = f0Var2.getType().G0();
            int iB = f0Var2.b();
            androidx.appcompat.widget.a.i(iB, "argument.projectionKind");
            int iB2 = f0Var.b();
            androidx.appcompat.widget.a.i(iB2, "underlyingProjection.projectionKind");
            if (iB2 != iB && iB2 != 1) {
                if (iB == 1) {
                    iB = iB2;
                } else {
                    v2.a(y10, q0VarG0);
                }
            }
            if (z4 == null || (iR = z4.r()) == 0) {
                iR = 1;
            }
            if (iR != iB && iR != 1) {
                if (iB == 1) {
                    iB = 1;
                } else {
                    v2.a(y10, q0VarG0);
                }
            }
            a(type.getAnnotations(), q0VarG0.getAnnotations());
            if (q0VarG0 instanceof C3273u) {
                C3273u c3273u = (C3273u) q0VarG0;
                Y newAttributes = b(c3273u, type.C0());
                kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
                abstractC3250CD = new C3273u(s2.i(c3273u.f28034c), newAttributes);
            } else {
                J j10 = o0.j(k0.a(q0VarG0), type.E0());
                kotlin.jvm.internal.l.e(j10, "makeNullableIfNeeded(thi…romType.isMarkedNullable)");
                Y yC0 = type.C0();
                boolean zF = Eg.J.f(j10);
                abstractC3250CD = j10;
                if (!zF) {
                    abstractC3250CD = k0.d(j10, null, b(j10, yC0), 1);
                }
            }
            return new h0(iB, abstractC3250CD);
        }
        q0 q0VarG02 = f0Var.getType().G0();
        if (!C3274v.a(q0VarG02)) {
            J jA = k0.a(q0VarG02);
            if (!Eg.J.f(jA)) {
                C3557b predicate = C3557b.f29612a;
                kotlin.jvm.internal.l.f(predicate, "predicate");
                if (o0.d(jA, predicate, null)) {
                    a0 a0VarD0 = jA.D0();
                    InterfaceC0755h interfaceC0755hC2 = a0VarD0.c();
                    a0VarD0.getParameters().size();
                    jA.B0().size();
                    if (interfaceC0755hC2 instanceof Bf.Z) {
                        h0Var = f0Var;
                    } else {
                        int i11 = 0;
                        if (interfaceC0755hC2 instanceof Bf.Y) {
                            Bf.Y y11 = (Bf.Y) interfaceC0755hC2;
                            if (u10.a(y11)) {
                                EnumC3392h enumC3392h = EnumC3392h.RECURSIVE_TYPE_ALIAS;
                                String str = y11.getName().f10869a;
                                kotlin.jvm.internal.l.e(str, "typeDescriptor.name.toString()");
                                return new h0(1, C3393i.c(enumC3392h, str));
                            }
                            List<f0> listB0 = jA.B0();
                            ArrayList arrayList = new ArrayList(Xe.m.y(listB0, 10));
                            for (Object obj : listB0) {
                                int i12 = i11 + 1;
                                if (i11 < 0) {
                                    Xe.m.E();
                                    throw null;
                                }
                                arrayList.add(d((f0) obj, u10, a0VarD0.getParameters().get(i11), i10 + 1));
                                i11 = i12;
                            }
                            J jC = c(U.a.a(u10, y11, arrayList), jA.C0(), jA.E0(), i10 + 1, false);
                            J jE = e(jA, u10, i10);
                            if (!C3274v.a(jC)) {
                                jC = N.c(jC, jE);
                            }
                            h0Var = new h0(f0Var.b(), jC);
                        } else {
                            J jE2 = e(jA, u10, i10);
                            m0.d(jE2);
                            for (Object obj2 : jE2.B0()) {
                                int i13 = i11 + 1;
                                if (i11 < 0) {
                                    Xe.m.E();
                                    throw null;
                                }
                                f0 f0Var3 = (f0) obj2;
                                if (!f0Var3.a()) {
                                    AbstractC3250C type2 = f0Var3.getType();
                                    kotlin.jvm.internal.l.e(type2, "substitutedArgument.type");
                                    C3556a predicate2 = C3556a.f29611a;
                                    kotlin.jvm.internal.l.f(predicate2, "predicate");
                                    if (!o0.d(type2, predicate2, null)) {
                                        jA.B0().get(i11);
                                        jA.D0().getParameters().get(i11);
                                    }
                                }
                                i11 = i13;
                            }
                            h0Var = new h0(f0Var.b(), jE2);
                        }
                    }
                    return h0Var;
                }
            }
        }
        return f0Var;
    }

    public final J e(J j10, U u10, int i10) {
        a0 a0VarD0 = j10.D0();
        List<f0> listB0 = j10.B0();
        ArrayList arrayList = new ArrayList(Xe.m.y(listB0, 10));
        int i11 = 0;
        for (Object obj : listB0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                Xe.m.E();
                throw null;
            }
            f0 f0Var = (f0) obj;
            f0 f0VarD = d(f0Var, u10, a0VarD0.getParameters().get(i11), i10 + 1);
            if (!f0VarD.a()) {
                f0VarD = new h0(f0VarD.b(), o0.i(f0VarD.getType(), f0Var.getType().E0()));
            }
            arrayList.add(f0VarD);
            i11 = i12;
        }
        return k0.d(j10, arrayList, null, 2);
    }
}
