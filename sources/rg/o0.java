package rg;

import Bf.InterfaceC0752e;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import tg.C3390f;
import tg.C3393i;
import tg.EnumC3392h;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3390f f28029a = C3393i.c(EnumC3392h.DONT_CARE, new String[0]);
    public static final C3390f b = C3393i.c(EnumC3392h.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28030c = new a("NO_EXPECTED_TYPE");
    public static final a d = new a("UNIT_EXPECTED_TYPE");

    public static class a extends r {
        public final String b;

        public a(String str) {
            this.b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void P0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // rg.r, rg.AbstractC3250C
        public final AbstractC3250C F0(sg.g gVar) {
            if (gVar != null) {
                return this;
            }
            P0(3);
            throw null;
        }

        @Override // rg.J, rg.q0
        public final /* bridge */ /* synthetic */ q0 H0(boolean z4) {
            H0(z4);
            throw null;
        }

        @Override // rg.r, rg.q0
        /* JADX INFO: renamed from: I0 */
        public final q0 F0(sg.g gVar) {
            if (gVar != null) {
                return this;
            }
            P0(3);
            throw null;
        }

        @Override // rg.J, rg.q0
        public final /* bridge */ /* synthetic */ q0 J0(Y y10) {
            J0(y10);
            throw null;
        }

        @Override // rg.J
        /* JADX INFO: renamed from: K0 */
        public final J H0(boolean z4) {
            throw new IllegalStateException(this.b);
        }

        @Override // rg.J
        /* JADX INFO: renamed from: L0 */
        public final J J0(Y y10) {
            if (y10 != null) {
                throw new IllegalStateException(this.b);
            }
            P0(0);
            throw null;
        }

        @Override // rg.r
        public final J M0() {
            throw new IllegalStateException(this.b);
        }

        @Override // rg.r
        /* JADX INFO: renamed from: N0 */
        public final J F0(sg.g gVar) {
            if (gVar != null) {
                return this;
            }
            P0(3);
            throw null;
        }

        @Override // rg.r
        public final r O0(J j10) {
            throw new IllegalStateException(this.b);
        }

        @Override // rg.J
        public final String toString() {
            String str = this.b;
            if (str != null) {
                return str;
            }
            P0(1);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = al.f19774N;
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(28);
            throw null;
        }
        if (abstractC3250C.E0()) {
            return true;
        }
        return Ae.b.n(abstractC3250C) && b(((AbstractC3275w) abstractC3250C.G0()).f28034c);
    }

    public static boolean c(AbstractC3250C abstractC3250C, lf.l<q0, Boolean> lVar) {
        if (lVar != null) {
            return d(abstractC3250C, lVar, null);
        }
        a(43);
        throw null;
    }

    public static boolean d(AbstractC3250C abstractC3250C, lf.l<q0, Boolean> lVar, Ag.g<AbstractC3250C> gVar) {
        if (lVar == null) {
            a(44);
            throw null;
        }
        if (abstractC3250C == null) {
            return false;
        }
        q0 q0VarG0 = abstractC3250C.G0();
        if (n(abstractC3250C)) {
            return lVar.invoke(q0VarG0).booleanValue();
        }
        if (gVar != null && gVar.contains(abstractC3250C)) {
            return false;
        }
        if (lVar.invoke(q0VarG0).booleanValue()) {
            return true;
        }
        if (gVar == null) {
            gVar = new Ag.g<>();
        }
        gVar.add(abstractC3250C);
        AbstractC3275w abstractC3275w = q0VarG0 instanceof AbstractC3275w ? (AbstractC3275w) q0VarG0 : null;
        if (abstractC3275w != null && (d(abstractC3275w.b, lVar, gVar) || d(abstractC3275w.f28034c, lVar, gVar))) {
            return true;
        }
        if ((q0VarG0 instanceof C3270q) && d(((C3270q) q0VarG0).b, lVar, gVar)) {
            return true;
        }
        a0 a0VarD0 = abstractC3250C.D0();
        if (a0VarD0 instanceof C3248A) {
            Iterator<AbstractC3250C> it = ((C3248A) a0VarD0).b.iterator();
            while (it.hasNext()) {
                if (d(it.next(), lVar, gVar)) {
                    return true;
                }
            }
            return false;
        }
        for (f0 f0Var : abstractC3250C.B0()) {
            if (!f0Var.a() && d(f0Var.getType(), lVar, gVar)) {
                return true;
            }
        }
        return false;
    }

    public static List<f0> e(List<Bf.Z> list) {
        if (list == null) {
            a(16);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Bf.Z> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new h0(it.next().m()));
        }
        return Xe.u.s0(arrayList);
    }

    public static boolean f(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(27);
            throw null;
        }
        if (abstractC3250C.E0()) {
            return true;
        }
        if (Ae.b.n(abstractC3250C) && f(((AbstractC3275w) abstractC3250C.G0()).f28034c)) {
            return true;
        }
        if (abstractC3250C.G0() instanceof C3270q) {
            return false;
        }
        if (!g(abstractC3250C)) {
            if (abstractC3250C instanceof AbstractC3257d) {
                throw null;
            }
            a0 a0VarD0 = abstractC3250C.D0();
            if (a0VarD0 instanceof C3248A) {
                Iterator<AbstractC3250C> it = ((C3248A) a0VarD0).b.iterator();
                while (it.hasNext()) {
                    if (f(it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (abstractC3250C == null) {
            a(29);
            throw null;
        }
        if (abstractC3250C.D0().c() instanceof InterfaceC0752e) {
            return false;
        }
        m0 m0VarD = m0.d(abstractC3250C);
        Collection<AbstractC3250C> collectionG = abstractC3250C.D0().g();
        ArrayList arrayList = new ArrayList(collectionG.size());
        for (AbstractC3250C abstractC3250C2 : collectionG) {
            if (abstractC3250C2 == null) {
                a(21);
                throw null;
            }
            AbstractC3250C abstractC3250CJ = m0VarD.j(1, abstractC3250C2);
            AbstractC3250C abstractC3250CI = abstractC3250CJ != null ? i(abstractC3250CJ, abstractC3250C.E0()) : null;
            if (abstractC3250CI != null) {
                arrayList.add(abstractC3250CI);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (f((AbstractC3250C) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            return (abstractC3250C.D0().c() instanceof Bf.Z ? (Bf.Z) abstractC3250C.D0().c() : null) != null || (abstractC3250C.D0() instanceof sg.m);
        }
        a(60);
        throw null;
    }

    public static q0 h(AbstractC3250C abstractC3250C, boolean z4) {
        if (abstractC3250C == null) {
            a(3);
            throw null;
        }
        q0 q0VarH0 = abstractC3250C.G0().H0(z4);
        if (q0VarH0 != null) {
            return q0VarH0;
        }
        a(4);
        throw null;
    }

    public static AbstractC3250C i(AbstractC3250C abstractC3250C, boolean z4) {
        if (abstractC3250C != null) {
            return z4 ? h(abstractC3250C, true) : abstractC3250C;
        }
        a(8);
        throw null;
    }

    public static J j(J j10, boolean z4) {
        if (j10 == null) {
            a(5);
            throw null;
        }
        if (!z4) {
            if (j10 != null) {
                return j10;
            }
            a(7);
            throw null;
        }
        J jH0 = j10.H0(true);
        if (jH0 != null) {
            return jH0;
        }
        a(6);
        throw null;
    }

    public static P k(Bf.Z z4) {
        if (z4 != null) {
            return new P(z4);
        }
        a(45);
        throw null;
    }

    public static g0 l(Bf.Z z4, Pf.a aVar) {
        if (z4 != null) {
            return aVar.f7935a == n0.f28027a ? new h0(1, Ag.c.A(z4)) : new P(z4);
        }
        a(46);
        throw null;
    }

    public static J m(a0 a0Var, kg.i iVar, lf.l<sg.g, J> lVar) {
        if (a0Var == null) {
            a(12);
            throw null;
        }
        if (iVar == null) {
            a(13);
            throw null;
        }
        List<f0> listE = e(a0Var.getParameters());
        Y.b.getClass();
        return C3251D.g(Y.f27991c, a0Var, listE, false, iVar, lVar);
    }

    public static boolean n(AbstractC3250C abstractC3250C) {
        if (abstractC3250C != null) {
            return abstractC3250C == f28030c || abstractC3250C == d;
        }
        a(0);
        throw null;
    }
}
