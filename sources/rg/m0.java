package rg;

import A3.s2;
import eg.InterfaceC2273b;
import java.util.ArrayList;
import java.util.List;
import tg.C3393i;
import tg.EnumC3392h;
import wg.C3605b;
import wg.C3606c;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 {
    public static final m0 b = e(i0.f28018a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f28023a;

    public static final class a extends Exception {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28024a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f28025c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("NO_CONFLICT", 0);
            f28024a = bVar;
            b bVar2 = new b("IN_IN_OUT_POSITION", 1);
            b = bVar2;
            b bVar3 = new b("OUT_IN_IN_POSITION", 2);
            f28025c = bVar3;
            d = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    public m0(i0 i0Var) {
        if (i0Var != null) {
            this.f28023a = i0Var;
        } else {
            a(7);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    public static int b(int i10, int i11) {
        if (i10 == 0) {
            a(38);
            throw null;
        }
        if (i11 == 0) {
            a(39);
            throw null;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return i11;
            }
            a(40);
            throw null;
        }
        if (i11 == 1) {
            if (i10 != 0) {
                return i10;
            }
            a(41);
            throw null;
        }
        if (i10 == i11) {
            if (i11 != 0) {
                return i11;
            }
            a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + A.W.m(i10) + "' and projection kind '" + A.W.m(i11) + "' cannot be combined");
    }

    public static b c(int i10, int i11) {
        return (i10 == 2 && i11 == 3) ? b.f28025c : (i10 == 3 && i11 == 2) ? b.b : b.f28024a;
    }

    public static m0 d(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(6);
            throw null;
        }
        return e(c0.b.a(abstractC3250C.D0(), abstractC3250C.B0()));
    }

    public static m0 e(i0 i0Var) {
        if (i0Var != null) {
            return new m0(i0Var);
        }
        a(0);
        throw null;
    }

    public static m0 f(i0 i0Var, i0 i0Var2) {
        if (i0Var == null) {
            a(3);
            throw null;
        }
        if (i0Var2 == null) {
            a(4);
            throw null;
        }
        int i10 = C3272t.d;
        if (i0Var.e()) {
            i0Var = i0Var2;
        } else if (!i0Var2.e()) {
            i0Var = new C3272t(i0Var, i0Var2);
        }
        return e(i0Var);
    }

    public static String i(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th2) {
            if (Ag.d.n(th2)) {
                throw th2;
            }
            return "[Exception while computing toString(): " + th2 + "]";
        }
    }

    public final i0 g() {
        i0 i0Var = this.f28023a;
        if (i0Var != null) {
            return i0Var;
        }
        a(8);
        throw null;
    }

    public final AbstractC3250C h(int i10, AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(9);
            throw null;
        }
        if (i10 == 0) {
            a(10);
            throw null;
        }
        if (this.f28023a.e()) {
            return abstractC3250C;
        }
        try {
            AbstractC3250C type = k(new h0(i10, abstractC3250C), null, 0).getType();
            if (type != null) {
                return type;
            }
            a(12);
            throw null;
        } catch (a e) {
            return C3393i.c(EnumC3392h.UNABLE_TO_SUBSTITUTE_TYPE, e.getMessage());
        }
    }

    public final AbstractC3250C j(int i10, AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(14);
            throw null;
        }
        if (i10 == 0) {
            a(15);
            throw null;
        }
        f0 h0Var = new h0(i10, g().f(i10, abstractC3250C));
        i0 i0Var = this.f28023a;
        if (!i0Var.e()) {
            try {
                h0Var = k(h0Var, null, 0);
            } catch (a unused) {
                h0Var = null;
            }
        }
        if (i0Var.a() || i0Var.b()) {
            boolean zB = i0Var.b();
            if (h0Var == null) {
                h0Var = null;
            } else if (!h0Var.a()) {
                AbstractC3250C type = h0Var.getType();
                kotlin.jvm.internal.l.e(type, "typeProjection.type");
                if (o0.c(type, C3605b.f29944a)) {
                    int iB = h0Var.b();
                    androidx.appcompat.widget.a.i(iB, "typeProjection.projectionKind");
                    if (iB == 3) {
                        h0Var = new h0(iB, wg.d.a(type).b);
                    } else if (zB) {
                        h0Var = new h0(iB, wg.d.a(type).f29943a);
                    } else {
                        m0 m0VarE = e(new C3606c());
                        if (!m0VarE.f28023a.e()) {
                            try {
                                h0Var = m0VarE.k(h0Var, null, 0);
                            } catch (a unused2) {
                                h0Var = null;
                            }
                        }
                    }
                }
            }
        }
        if (h0Var == null) {
            return null;
        }
        return h0Var.getType();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: rg.C */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final f0 k(f0 f0Var, Bf.Z z4, int i10) throws a {
        char c6;
        int i11;
        m0 m0Var;
        int i12 = 0;
        AbstractC3250C abstractC3250CJ = null;
        if (f0Var == null) {
            a(18);
            throw null;
        }
        i0 i0Var = this.f28023a;
        if (i10 > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + i(f0Var) + "; substitution: " + i(i0Var));
        }
        if (f0Var.a()) {
            return f0Var;
        }
        AbstractC3250C type = f0Var.getType();
        if (type instanceof p0) {
            p0 p0Var = (p0) type;
            q0 origin = p0Var.getOrigin();
            AbstractC3250C abstractC3250CK0 = p0Var.k0();
            f0 f0VarK = k(new h0(f0Var.b(), origin), z4, i10 + 1);
            return f0VarK.a() ? f0VarK : new h0(f0VarK.b(), E2.x.w(f0VarK.getType().G0(), j(f0Var.b(), abstractC3250CK0)));
        }
        if (!C3274v.a(type) && !(type.G0() instanceof I)) {
            f0 f0VarD = i0Var.d(type);
            if (f0VarD == null) {
                f0VarD = null;
            } else if (type.getAnnotations().e(m.a.f30505y)) {
                a0 a0VarD0 = f0VarD.getType().D0();
                if (a0VarD0 instanceof sg.j) {
                    f0 f0Var2 = ((sg.j) a0VarD0).f28363a;
                    int iB = f0Var2.b();
                    b bVarC = c(f0Var.b(), iB);
                    b bVar = b.f28025c;
                    if (bVarC == bVar) {
                        f0VarD = new h0(f0Var2.getType());
                    } else if (z4 != null && c(z4.r(), iB) == bVar) {
                        f0VarD = new h0(f0Var2.getType());
                    }
                }
            }
            int iB2 = f0Var.b();
            if (f0VarD == null && Ae.b.n(type)) {
                Cf.a aVarG0 = type.G0();
                InterfaceC3268o interfaceC3268o = aVarG0 instanceof InterfaceC3268o ? (InterfaceC3268o) aVarG0 : null;
                if (!(interfaceC3268o != null ? interfaceC3268o.z0() : false)) {
                    AbstractC3275w abstractC3275w = (AbstractC3275w) type.G0();
                    J j10 = abstractC3275w.b;
                    int i13 = i10 + 1;
                    f0 f0VarK2 = k(new h0(iB2, j10), z4, i13);
                    J j11 = abstractC3275w.f28034c;
                    f0 f0VarK3 = k(new h0(iB2, j11), z4, i13);
                    return (f0VarK2.getType() == j10 && f0VarK3.getType() == j11) ? f0Var : new h0(f0VarK2.b(), C3251D.c(k0.a(f0VarK2.getType()), k0.a(f0VarK3.getType())));
                }
            }
            if (!yf.j.E(type) && !Eg.J.f(type)) {
                if (f0VarD != null) {
                    b bVarC2 = c(iB2, f0VarD.b());
                    if (!(type.D0() instanceof InterfaceC2273b)) {
                        int iOrdinal = bVarC2.ordinal();
                        if (iOrdinal == 1) {
                            return new h0(3, type.D0().j().o());
                        }
                        if (iOrdinal == 2) {
                            throw new a("Out-projection in in-position");
                        }
                    }
                    Cf.a aVarG02 = type.G0();
                    InterfaceC3268o interfaceC3268o2 = aVarG02 instanceof InterfaceC3268o ? (InterfaceC3268o) aVarG02 : null;
                    if (interfaceC3268o2 == null || !interfaceC3268o2.z0()) {
                        interfaceC3268o2 = null;
                    }
                    if (f0VarD.a()) {
                        return f0VarD;
                    }
                    AbstractC3250C abstractC3250CG = interfaceC3268o2 != null ? interfaceC3268o2.G(f0VarD.getType()) : o0.i(f0VarD.getType(), type.E0());
                    if (!type.getAnnotations().isEmpty()) {
                        Cf.h hVarC = i0Var.c(type.getAnnotations());
                        if (hVarC == null) {
                            a(33);
                            throw null;
                        }
                        if (hVarC.e(m.a.f30505y)) {
                            hVarC = new Cf.l(hVarC, new l0());
                        }
                        abstractC3250CG = s2.r(abstractC3250CG, new Cf.k(abstractC3250CG.getAnnotations(), hVarC));
                    }
                    if (bVarC2 == b.f28024a) {
                        iB2 = b(iB2, f0VarD.b());
                    }
                    return new h0(iB2, abstractC3250CG);
                }
                AbstractC3250C type2 = f0Var.getType();
                int iB3 = f0Var.b();
                if (type2.D0().c() instanceof Bf.Z) {
                    return f0Var;
                }
                q0 q0VarG0 = type2.G0();
                C3254a c3254a = q0VarG0 instanceof C3254a ? (C3254a) q0VarG0 : null;
                J j12 = c3254a != null ? c3254a.f28001c : null;
                if (j12 != null) {
                    if ((i0Var instanceof C3278z) && i0Var.b()) {
                        C3278z c3278z = (C3278z) i0Var;
                        m0Var = new m0(new C3278z(c3278z.b, c3278z.f28035c, false));
                    } else {
                        m0Var = this;
                    }
                    abstractC3250CJ = m0Var.j(1, j12);
                }
                List<Bf.Z> parameters = type2.D0().getParameters();
                List<f0> newArguments = type2.B0();
                ArrayList arrayList = new ArrayList(parameters.size());
                int i14 = 0;
                while (i12 < parameters.size()) {
                    Bf.Z z7 = parameters.get(i12);
                    f0 f0Var3 = newArguments.get(i12);
                    f0 f0VarK4 = k(f0Var3, z7, i10 + 1);
                    int iOrdinal2 = c(z7.r(), f0VarK4.b()).ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 != 1) {
                            c6 = 2;
                            if (iOrdinal2 == 2) {
                            }
                            i11 = 1;
                        } else {
                            c6 = 2;
                        }
                        f0VarK4 = o0.k(z7);
                        i11 = 1;
                    } else {
                        c6 = 2;
                        int iR = z7.r();
                        i11 = 1;
                        if (iR != 1 && !f0VarK4.a()) {
                            f0VarK4 = new h0(1, f0VarK4.getType());
                        }
                    }
                    if (f0VarK4 != f0Var3) {
                        i14 = i11;
                    }
                    arrayList.add(f0VarK4);
                    i12 += i11;
                }
                if (i14 != 0) {
                    newArguments = arrayList;
                }
                Cf.h newAnnotations = i0Var.c(type2.getAnnotations());
                kotlin.jvm.internal.l.f(newArguments, "newArguments");
                kotlin.jvm.internal.l.f(newAnnotations, "newAnnotations");
                AbstractC3250C abstractC3250CC = k0.c(type2, newArguments, newAnnotations, 4);
                if ((abstractC3250CC instanceof J) && (abstractC3250CJ instanceof J)) {
                    abstractC3250CC = N.c((J) abstractC3250CC, (J) abstractC3250CJ);
                }
                return new h0(iB3, abstractC3250CC);
            }
        }
        return f0Var;
    }
}
