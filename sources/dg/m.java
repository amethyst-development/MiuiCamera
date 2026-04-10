package dg;

import Bf.A;
import Bf.C0764q;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.L;
import Bf.M;
import Bf.O;
import Bf.P;
import Bf.d0;
import Ef.AbstractC0820x;
import Ef.N;
import Eg.J;
import ag.C1199f;
import com.xiaomi.onetrack.api.al;
import dg.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import rg.AbstractC3250C;
import rg.C3260g;
import rg.Z;
import rg.a0;
import sg.d;
import sg.e;
import sg.g;

/* JADX INFO: loaded from: classes6.dex */
public final class m {
    public static final List<j> d = Xe.u.s0(ServiceLoader.load(j.class, j.class.getClassLoader()));
    public static final m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f21532f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g.a f21533a;
    public final e.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d.a f21534c;

    public static class a implements d.a {
        public static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // sg.d.a
        public final boolean a(a0 a0Var, a0 a0Var2) {
            if (a0Var == null) {
                b(0);
                throw null;
            }
            if (a0Var2 != null) {
                return a0Var.equals(a0Var2);
            }
            b(1);
            throw null;
        }
    }

    public static class b {
        public static final b b = new b(a.f21536a, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f21535a;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f21536a;
            public static final a b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final a f21537c;
            public static final /* synthetic */ a[] d;

            static {
                a aVar = new a("OVERRIDABLE", 0);
                f21536a = aVar;
                a aVar2 = new a("INCOMPATIBLE", 1);
                b = aVar2;
                a aVar3 = new a("CONFLICT", 2);
                f21537c = aVar3;
                d = new a[]{aVar, aVar2, aVar3};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) d.clone();
            }
        }

        public b(a aVar, String str) {
            this.f21535a = aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        public static b b(String str) {
            return new b(a.f21537c, str);
        }

        public static b d(String str) {
            return new b(a.b, str);
        }

        public final a c() {
            a aVar = this.f21535a;
            if (aVar != null) {
                return aVar;
            }
            a(5);
            throw null;
        }
    }

    static {
        a aVar = new a();
        f21532f = aVar;
        e = new m(aVar, g.a.f28358a, e.a.f28357a);
    }

    public m(d.a aVar, g.a aVar2, e.a aVar3) {
        if (aVar == null) {
            a(5);
            throw null;
        }
        if (aVar2 == null) {
            a(6);
            throw null;
        }
        if (aVar3 == null) {
            a(7);
            throw null;
        }
        this.f21534c = aVar;
        this.f21533a = aVar2;
        this.b = aVar3;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                            }
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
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
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = al.f19774N;
                break;
            case 19:
            case 22:
            case 30:
            case 40:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 31:
            case 41:
                objArr[0] = "subDescriptor";
                break;
            case 42:
                objArr[0] = "firstParameters";
                break;
            case 43:
                objArr[0] = "secondParameters";
                break;
            case 46:
                objArr[0] = "typeInSuper";
                break;
            case 47:
                objArr[0] = "typeInSub";
                break;
            case 48:
            case 51:
            case 77:
                objArr[0] = "typeCheckerState";
                break;
            case 49:
                objArr[0] = "superTypeParameter";
                break;
            case 50:
                objArr[0] = "subTypeParameter";
                break;
            case 52:
                objArr[0] = "name";
                break;
            case 53:
                objArr[0] = "membersFromSupertypes";
                break;
            case 54:
                objArr[0] = "membersFromCurrent";
                break;
            case 55:
            case 61:
            case 64:
            case 86:
            case 89:
            case 96:
                objArr[0] = "current";
                break;
            case 56:
            case 62:
            case 66:
            case 87:
            case 106:
                objArr[0] = "strategy";
                break;
            case 57:
                objArr[0] = "overriding";
                break;
            case 58:
                objArr[0] = "fromSuper";
                break;
            case 59:
                objArr[0] = "fromCurrent";
                break;
            case 60:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 63:
            case 65:
                objArr[0] = "notOverridden";
                break;
            case 67:
            case 69:
            case 73:
                objArr[0] = "a";
                break;
            case 68:
            case 70:
            case 75:
                objArr[0] = "b";
                break;
            case 71:
                objArr[0] = "candidate";
                break;
            case 72:
            case 88:
            case 93:
            case 109:
                objArr[0] = "descriptors";
                break;
            case 74:
                objArr[0] = "aReturnType";
                break;
            case 76:
                objArr[0] = "bReturnType";
                break;
            case 78:
            case 85:
                objArr[0] = "overridables";
                break;
            case 79:
            case 101:
                objArr[0] = "descriptorByHandle";
                break;
            case 94:
                objArr[0] = "classModality";
                break;
            case 97:
                objArr[0] = "toFilter";
                break;
            case 99:
            case 104:
                objArr[0] = "overrider";
                break;
            case 100:
            case 105:
                objArr[0] = "extractFrom";
                break;
            case 102:
                objArr[0] = "onConflict";
                break;
            case 107:
            case 108:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 95) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 98) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 103) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 44:
            case 45:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case 103:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 30:
            case 31:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 40:
            case 41:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 42:
            case 43:
                objArr[2] = "createTypeCheckerState";
                break;
            case 46:
            case 47:
            case 48:
                objArr[2] = "areTypesEquivalent";
                break;
            case 49:
            case 50:
            case 51:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 57:
            case 58:
                objArr[2] = "isVisibleForOverride";
                break;
            case 59:
            case 60:
            case 61:
            case 62:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 63:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 64:
            case 65:
            case 66:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 67:
            case 68:
                objArr[2] = "isMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 71:
            case 72:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 78:
            case 79:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 85:
            case 86:
            case 87:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 88:
            case 89:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 93:
            case 94:
                objArr[2] = "getMinimalModality";
                break;
            case 96:
            case 97:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 99:
            case 100:
            case 101:
            case 102:
            case 104:
            case 105:
            case 106:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 107:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 108:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 109:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 95 && i10 != 98 && i10 != 103 && i10 != 44 && i10 != 45) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    break;
                default:
                    switch (i10) {
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                            break;
                        default:
                            switch (i10) {
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                    break;
                                default:
                                    switch (i10) {
                                        case 90:
                                        case 91:
                                        case 92:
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

    public static boolean b(AbstractC3250C abstractC3250C, AbstractC3250C abstractC3250C2, Z z4) {
        if (abstractC3250C == null) {
            a(46);
            throw null;
        }
        if (abstractC3250C2 == null) {
            a(47);
            throw null;
        }
        if (J.f(abstractC3250C) && J.f(abstractC3250C2)) {
            return true;
        }
        return C3260g.e(z4, abstractC3250C.G0(), abstractC3250C2.G0());
    }

    public static void c(InterfaceC0749b interfaceC0749b, LinkedHashSet linkedHashSet) {
        if (interfaceC0749b == null) {
            a(17);
            throw null;
        }
        InterfaceC0749b.a kind = interfaceC0749b.getKind();
        kind.getClass();
        if (kind != InterfaceC0749b.a.b) {
            linkedHashSet.add(interfaceC0749b);
            return;
        }
        if (interfaceC0749b.k().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + interfaceC0749b);
        }
        Iterator<? extends InterfaceC0749b> it = interfaceC0749b.k().iterator();
        while (it.hasNext()) {
            c(it.next(), linkedHashSet);
        }
    }

    public static ArrayList d(InterfaceC0748a interfaceC0748a) {
        P pB0 = interfaceC0748a.b0();
        ArrayList arrayList = new ArrayList();
        if (pB0 != null) {
            arrayList.add(pB0.getType());
        }
        Iterator<d0> it = interfaceC0748a.e().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x016e, code lost:
    
        if (r1 == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0170, code lost:
    
        r1 = Bf.C0764q.f1232h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0173, code lost:
    
        r1 = Bf.C0764q.f1231g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0175, code lost:
    
        r12 = ((Bf.InterfaceC0749b) s(r11, new dg.n())).I(r12, r0, r1);
        r13.z(r12, r11);
        r13.h(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(Collection collection, InterfaceC0752e interfaceC0752e, Wg.b bVar) {
        A a10;
        if (collection == null) {
            a(85);
            throw null;
        }
        if (interfaceC0752e == null) {
            a(86);
            throw null;
        }
        o oVar = new o(interfaceC0752e);
        Collection collection2 = collection;
        kotlin.jvm.internal.l.f(collection2, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            if (oVar.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            collection = arrayList;
        }
        Iterator it = collection.iterator();
        boolean z4 = false;
        boolean z7 = false;
        boolean z10 = false;
        while (true) {
            if (it.hasNext()) {
                InterfaceC0749b interfaceC0749b = (InterfaceC0749b) it.next();
                int iOrdinal = interfaceC0749b.f().ordinal();
                if (iOrdinal == 0) {
                    a10 = A.f1182a;
                    break;
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("Member cannot have SEALED modality: " + interfaceC0749b);
                }
                if (iOrdinal == 2) {
                    z7 = true;
                } else if (iOrdinal == 3) {
                    z10 = true;
                }
            } else {
                boolean zM0 = interfaceC0752e.m0();
                A a11 = A.d;
                if (zM0 && interfaceC0752e.f() != a11 && interfaceC0752e.f() != A.b) {
                    z4 = true;
                }
                if (z7 && !z10) {
                    a10 = A.f1183c;
                } else if (z7 || !z10) {
                    HashSet<InterfaceC0749b> hashSet = new HashSet();
                    for (InterfaceC0749b interfaceC0749b2 : collection) {
                        if (interfaceC0749b2 == null) {
                            a(15);
                            throw null;
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        c(interfaceC0749b2, linkedHashSet);
                        hashSet.addAll(linkedHashSet);
                    }
                    if (!hashSet.isEmpty()) {
                    }
                    if (hashSet.size() > 1) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        for (Object obj2 : hashSet) {
                            Iterator it2 = linkedHashSet2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    linkedHashSet2.add(obj2);
                                    break;
                                }
                                InterfaceC0748a interfaceC0748a = (InterfaceC0748a) obj2;
                                InterfaceC0748a interfaceC0748a2 = (InterfaceC0748a) it2.next();
                                if (!q(interfaceC0748a, interfaceC0748a2)) {
                                    if (q(interfaceC0748a2, interfaceC0748a)) {
                                        break;
                                    }
                                } else {
                                    it2.remove();
                                }
                            }
                        }
                        hashSet = linkedHashSet2;
                    }
                    A aF = interfaceC0752e.f();
                    if (aF == null) {
                        a(94);
                        throw null;
                    }
                    A a12 = a11;
                    for (InterfaceC0749b interfaceC0749b3 : hashSet) {
                        A aF2 = (z4 && interfaceC0749b3.f() == a11) ? aF : interfaceC0749b3.f();
                        if (aF2.compareTo(a12) < 0) {
                            a12 = aF2;
                        }
                    }
                    if (a12 == null) {
                        a(95);
                        throw null;
                    }
                    a10 = a12;
                } else {
                    A aF3 = z4 ? interfaceC0752e.f() : a11;
                    if (aF3 == null) {
                        a(92);
                        throw null;
                    }
                    a10 = aF3;
                }
            }
        }
    }

    public static ArrayList g(Object obj, LinkedList linkedList, lf.l lVar, lf.l lVar2) {
        if (obj == null) {
            a(99);
            throw null;
        }
        if (lVar == null) {
            a(101);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        InterfaceC0748a interfaceC0748a = (InterfaceC0748a) lVar.invoke(obj);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC0748a interfaceC0748a2 = (InterfaceC0748a) lVar.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                b.a aVarJ = j(interfaceC0748a, interfaceC0748a2);
                if (aVarJ == b.a.f21536a) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarJ == b.a.f21537c) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static b i(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        boolean z4;
        if (interfaceC0748a == null) {
            a(40);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(41);
            throw null;
        }
        boolean z7 = interfaceC0748a instanceof InterfaceC0767u;
        if ((z7 && !(interfaceC0748a2 instanceof InterfaceC0767u)) || (((z4 = interfaceC0748a instanceof M)) && !(interfaceC0748a2 instanceof M))) {
            return b.d("Member kind mismatch");
        }
        if (!z7 && !z4) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + interfaceC0748a);
        }
        if (!interfaceC0748a.getName().equals(interfaceC0748a2.getName())) {
            return b.d("Name mismatch");
        }
        b bVarD = (interfaceC0748a.b0() == null) != (interfaceC0748a2.b0() == null) ? b.d("Receiver presence mismatch") : interfaceC0748a.e().size() != interfaceC0748a2.e().size() ? b.d("Value parameter number mismatch") : null;
        if (bVarD != null) {
            return bVarD;
        }
        return null;
    }

    public static b.a j(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        m mVar = e;
        b.a aVarC = mVar.l(interfaceC0748a2, interfaceC0748a, null).c();
        b.a aVarC2 = mVar.m(interfaceC0748a, interfaceC0748a2, null, false).c();
        b.a aVar = b.a.f21536a;
        if (aVarC == aVar && aVarC2 == aVar) {
            return aVar;
        }
        b.a aVar2 = b.a.f21537c;
        return (aVarC == aVar2 || aVarC2 == aVar2) ? aVar2 : b.a.b;
    }

    public static boolean k(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        if (interfaceC0748a == null) {
            a(67);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(68);
            throw null;
        }
        AbstractC3250C returnType = interfaceC0748a.getReturnType();
        AbstractC3250C returnType2 = interfaceC0748a2.getReturnType();
        if (!p(interfaceC0748a, interfaceC0748a2)) {
            return false;
        }
        Z zF = e.f(interfaceC0748a.getTypeParameters(), interfaceC0748a2.getTypeParameters());
        if (interfaceC0748a instanceof InterfaceC0767u) {
            return o(interfaceC0748a, returnType, interfaceC0748a2, returnType2, zF);
        }
        if (!(interfaceC0748a instanceof M)) {
            throw new IllegalArgumentException("Unexpected callable: " + interfaceC0748a.getClass());
        }
        M m4 = (M) interfaceC0748a;
        M m10 = (M) interfaceC0748a2;
        O setter = m4.getSetter();
        O setter2 = m10.getSetter();
        if ((setter == null || setter2 == null) ? true : p(setter, setter2)) {
            return (m4.w() && m10.w()) ? C3260g.e(zF, returnType.G0(), returnType2.G0()) : (m4.w() || !m10.w()) && o(interfaceC0748a, returnType, interfaceC0748a2, returnType2, zF);
        }
        return false;
    }

    public static boolean o(InterfaceC0748a interfaceC0748a, AbstractC3250C abstractC3250C, InterfaceC0748a interfaceC0748a2, AbstractC3250C abstractC3250C2, Z z4) {
        if (interfaceC0748a == null) {
            a(73);
            throw null;
        }
        if (abstractC3250C == null) {
            a(74);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(75);
            throw null;
        }
        if (abstractC3250C2 != null) {
            return C3260g.i(C3260g.f28011a, z4, abstractC3250C.G0(), abstractC3250C2.G0());
        }
        a(76);
        throw null;
    }

    public static boolean p(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        if (interfaceC0748a == null) {
            a(69);
            throw null;
        }
        if (interfaceC0748a2 != null) {
            Integer numB = C0764q.b(interfaceC0748a.getVisibility(), interfaceC0748a2.getVisibility());
            return numB == null || numB.intValue() >= 0;
        }
        a(70);
        throw null;
    }

    public static boolean q(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2) {
        if (interfaceC0748a == null) {
            a(13);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(14);
            throw null;
        }
        boolean zEquals = interfaceC0748a.equals(interfaceC0748a2);
        g gVar = g.f21525a;
        if (!zEquals && gVar.a(interfaceC0748a.a(), interfaceC0748a2.a(), false, true)) {
            return true;
        }
        InterfaceC0748a interfaceC0748aA = interfaceC0748a2.a();
        int i10 = i.f21526a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        i.b(interfaceC0748a.a(), linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (gVar.a(interfaceC0748aA, (InterfaceC0748a) it.next(), false, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Class process forced to load method for inline: Ef.x.G(int):void */
    public static void r(InterfaceC0749b interfaceC0749b, lf.l<InterfaceC0749b, We.s> lVar) {
        Bf.r rVar;
        Bf.r rVarD;
        Bf.r rVar2;
        if (interfaceC0749b == null) {
            a(107);
            throw null;
        }
        for (InterfaceC0749b interfaceC0749b2 : interfaceC0749b.k()) {
            if (interfaceC0749b2.getVisibility() == C0764q.f1231g) {
                r(interfaceC0749b2, lVar);
            }
        }
        if (interfaceC0749b.getVisibility() != C0764q.f1231g) {
            return;
        }
        Collection<? extends InterfaceC0749b> collectionK = interfaceC0749b.k();
        if (collectionK == null) {
            a(109);
            throw null;
        }
        if (collectionK.isEmpty()) {
            rVarD = C0764q.f1235k;
        } else {
            Iterator<? extends InterfaceC0749b> it = collectionK.iterator();
            loop3: while (true) {
                rVar = null;
                while (it.hasNext()) {
                    Bf.r visibility = it.next().getVisibility();
                    if (rVar != null) {
                        Integer numB = C0764q.b(visibility, rVar);
                        if (numB == null) {
                            break;
                        } else if (numB.intValue() > 0) {
                        }
                    }
                    rVar = visibility;
                }
            }
            if (rVar == null) {
                rVarD = null;
                break;
            }
            Iterator<? extends InterfaceC0749b> it2 = collectionK.iterator();
            while (it2.hasNext()) {
                Integer numB2 = C0764q.b(rVar, it2.next().getVisibility());
                if (numB2 == null || numB2.intValue() < 0) {
                    rVarD = null;
                    break;
                }
            }
            rVarD = rVar;
        }
        if (rVarD == null) {
            rVarD = null;
            break;
        }
        if (interfaceC0749b.getKind() == InterfaceC0749b.a.b) {
            for (InterfaceC0749b interfaceC0749b3 : collectionK) {
                if (interfaceC0749b3.f() != A.d && !interfaceC0749b3.getVisibility().equals(rVarD)) {
                    rVarD = null;
                    break;
                }
            }
        } else {
            rVarD = rVarD.d();
        }
        if (rVarD == null) {
            if (lVar != null) {
                lVar.invoke(interfaceC0749b);
            }
            rVar2 = C0764q.e;
        } else {
            rVar2 = rVarD;
        }
        if (interfaceC0749b instanceof N) {
            N n5 = (N) interfaceC0749b;
            if (rVar2 == null) {
                N.G(20);
                throw null;
            }
            n5.f2285j = rVar2;
            Iterator it3 = ((M) interfaceC0749b).o().iterator();
            while (it3.hasNext()) {
                r((L) it3.next(), rVarD == null ? null : lVar);
            }
            return;
        }
        if (interfaceC0749b instanceof AbstractC0820x) {
            AbstractC0820x abstractC0820x = (AbstractC0820x) interfaceC0749b;
            if (rVar2 != null) {
                abstractC0820x.f2388l = rVar2;
                return;
            } else {
                AbstractC0820x.G(10);
                throw null;
            }
        }
        Ef.M m4 = (Ef.M) interfaceC0749b;
        m4.f2280k = rVar2;
        if (rVar2 != m4.d0().getVisibility()) {
            m4.e = false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: lf.l<H, Bf.a> */
    /* JADX WARN: Multi-variable type inference failed */
    public static <H> H s(Collection<H> collection, lf.l<H, InterfaceC0748a> lVar) {
        H h10;
        if (lVar == 0) {
            a(79);
            throw null;
        }
        if (collection.size() == 1) {
            H h11 = (H) Xe.u.T(collection);
            if (h11 != null) {
                return h11;
            }
            a(80);
            throw null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(Xe.m.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList2.add(lVar.invoke(it.next()));
        }
        H h12 = (H) Xe.u.T(collection);
        InterfaceC0748a interfaceC0748a = (InterfaceC0748a) lVar.invoke(h12);
        for (H h13 : collection) {
            InterfaceC0748a interfaceC0748a2 = (InterfaceC0748a) lVar.invoke(h13);
            if (interfaceC0748a2 == null) {
                a(71);
                throw null;
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    arrayList.add(h13);
                    break;
                }
                if (!k(interfaceC0748a2, (InterfaceC0748a) it2.next())) {
                    break;
                }
            }
            if (k(interfaceC0748a2, interfaceC0748a) && !k(interfaceC0748a, interfaceC0748a2)) {
                h12 = h13;
            }
        }
        if (arrayList.isEmpty()) {
            if (h12 != null) {
                return h12;
            }
            a(81);
            throw null;
        }
        if (arrayList.size() == 1) {
            H h14 = (H) Xe.u.T(arrayList);
            if (h14 != null) {
                return h14;
            }
            a(82);
            throw null;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                h10 = null;
                break;
            }
            h10 = (H) it3.next();
            if (!Ae.b.n(((InterfaceC0748a) lVar.invoke(h10)).getReturnType())) {
                break;
            }
        }
        if (h10 != null) {
            return h10;
        }
        H h15 = (H) Xe.u.T(arrayList);
        if (h15 != null) {
            return h15;
        }
        a(84);
        throw null;
    }

    public final Z f(List<Bf.Z> list, List<Bf.Z> list2) {
        if (list == null) {
            a(42);
            throw null;
        }
        if (list2 == null) {
            a(43);
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        g.a kotlinTypeRefiner = this.f21533a;
        d.a aVar = this.f21534c;
        e.a kotlinTypePreparator = this.b;
        if (zIsEmpty) {
            r rVar = new r(null, aVar, kotlinTypeRefiner, kotlinTypePreparator);
            kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return new Z(true, true, rVar, kotlinTypePreparator, kotlinTypeRefiner);
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(list.get(i10).i(), list2.get(i10).i());
        }
        r rVar2 = new r(map, aVar, kotlinTypeRefiner, kotlinTypePreparator);
        kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new Z(true, true, rVar2, kotlinTypePreparator, kotlinTypeRefiner);
    }

    public final void h(C1199f c1199f, Collection collection, Collection collection2, InterfaceC0752e interfaceC0752e, Wg.b bVar) {
        Integer numB;
        if (c1199f == null) {
            a(52);
            throw null;
        }
        if (collection == null) {
            a(53);
            throw null;
        }
        if (collection2 == null) {
            a(54);
            throw null;
        }
        if (interfaceC0752e == null) {
            a(55);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC0749b interfaceC0749b = (InterfaceC0749b) it.next();
            if (interfaceC0749b == null) {
                a(59);
                throw null;
            }
            ArrayList arrayList = new ArrayList(collection.size());
            Ag.g gVar = new Ag.g();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                InterfaceC0749b interfaceC0749b2 = (InterfaceC0749b) it2.next();
                b.a aVarC = l(interfaceC0749b2, interfaceC0749b, interfaceC0752e).c();
                boolean z4 = !C0764q.e(interfaceC0749b2.getVisibility()) && C0764q.c(C0764q.f1237m, interfaceC0749b2, interfaceC0749b) == null;
                int iOrdinal = aVarC.ordinal();
                if (iOrdinal == 0) {
                    if (z4) {
                        gVar.add(interfaceC0749b2);
                    }
                    arrayList.add(interfaceC0749b2);
                } else if (iOrdinal == 2) {
                    if (z4) {
                        bVar.j(interfaceC0749b2, interfaceC0749b);
                    }
                    arrayList.add(interfaceC0749b2);
                }
            }
            bVar.z(interfaceC0749b, gVar);
            linkedHashSet.removeAll(arrayList);
        }
        if (linkedHashSet.size() >= 2) {
            InterfaceC0758k interfaceC0758kD = ((InterfaceC0749b) linkedHashSet.iterator().next()).d();
            if (!linkedHashSet.isEmpty()) {
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    if (((InterfaceC0749b) it3.next()).d() != interfaceC0758kD) {
                        LinkedList<InterfaceC0749b> linkedList = new LinkedList(linkedHashSet);
                        while (!linkedList.isEmpty()) {
                            linkedList.isEmpty();
                            InterfaceC0749b interfaceC0749b3 = null;
                            for (InterfaceC0749b interfaceC0749b4 : linkedList) {
                                if (interfaceC0749b3 == null || ((numB = C0764q.b(interfaceC0749b3.getVisibility(), interfaceC0749b4.getVisibility())) != null && numB.intValue() < 0)) {
                                    interfaceC0749b3 = interfaceC0749b4;
                                }
                            }
                            kotlin.jvm.internal.l.c(interfaceC0749b3);
                            e(g(interfaceC0749b3, linkedList, new p(), new q(bVar, interfaceC0749b3)), interfaceC0752e, bVar);
                        }
                        return;
                    }
                }
            }
        }
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            e(Collections.singleton((InterfaceC0749b) it4.next()), interfaceC0752e, bVar);
        }
    }

    public final b l(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2, InterfaceC0752e interfaceC0752e) {
        if (interfaceC0748a == null) {
            a(19);
            throw null;
        }
        if (interfaceC0748a2 != null) {
            return m(interfaceC0748a, interfaceC0748a2, interfaceC0752e, false);
        }
        a(20);
        throw null;
    }

    public final b m(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2, InterfaceC0752e interfaceC0752e, boolean z4) {
        if (interfaceC0748a == null) {
            a(22);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(23);
            throw null;
        }
        b bVarN = n(interfaceC0748a, interfaceC0748a2, z4);
        boolean z7 = bVarN.c() == b.a.f21536a;
        List<j> list = d;
        Iterator<j> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            j.a aVar = j.a.f21527a;
            if (!zHasNext) {
                if (!z7) {
                    return bVarN;
                }
                for (j jVar : list) {
                    if (jVar.b() == aVar) {
                        int iOrdinal = jVar.a(interfaceC0748a, interfaceC0748a2, interfaceC0752e).ordinal();
                        if (iOrdinal == 0) {
                            throw new IllegalStateException("Contract violation in " + jVar.getClass().getName() + " condition. It's not supposed to end with success");
                        }
                        if (iOrdinal == 1) {
                            return b.b("External condition failed");
                        }
                        if (iOrdinal == 2) {
                            return b.d("External condition");
                        }
                    }
                }
                b bVar = b.b;
                if (bVar != null) {
                    return bVar;
                }
                b.a(0);
                throw null;
            }
            j next = it.next();
            if (next.b() != aVar && (!z7 || next.b() != j.a.b)) {
                int iOrdinal2 = next.a(interfaceC0748a, interfaceC0748a2, interfaceC0752e).ordinal();
                if (iOrdinal2 == 0) {
                    z7 = true;
                } else {
                    if (iOrdinal2 == 1) {
                        return b.b("External condition failed");
                    }
                    if (iOrdinal2 == 2) {
                        return b.d("External condition");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a9, code lost:
    
        r10.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b n(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2, boolean z4) {
        if (interfaceC0748a == null) {
            a(30);
            throw null;
        }
        if (interfaceC0748a2 == null) {
            a(31);
            throw null;
        }
        b bVarI = i(interfaceC0748a, interfaceC0748a2);
        if (bVarI != null) {
            return bVarI;
        }
        ArrayList arrayListD = d(interfaceC0748a);
        ArrayList arrayListD2 = d(interfaceC0748a2);
        List<Bf.Z> typeParameters = interfaceC0748a.getTypeParameters();
        List<Bf.Z> typeParameters2 = interfaceC0748a2.getTypeParameters();
        if (typeParameters.size() != typeParameters2.size()) {
            for (int i10 = 0; i10 < arrayListD.size(); i10++) {
                if (!sg.d.f28356a.c((AbstractC3250C) arrayListD.get(i10), (AbstractC3250C) arrayListD2.get(i10))) {
                    return b.d("Type parameter number mismatch");
                }
            }
            return b.b("Type parameter number mismatch");
        }
        Z zF = f(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            Bf.Z z7 = typeParameters.get(i11);
            Bf.Z z10 = typeParameters2.get(i11);
            if (z7 == null) {
                a(49);
                throw null;
            }
            if (z10 == null) {
                a(50);
                throw null;
            }
            List<AbstractC3250C> upperBounds = z7.getUpperBounds();
            ArrayList arrayList = new ArrayList(z10.getUpperBounds());
            if (upperBounds.size() == arrayList.size()) {
                for (AbstractC3250C abstractC3250C : upperBounds) {
                    ListIterator listIterator = arrayList.listIterator();
                    while (listIterator.hasNext()) {
                        if (b(abstractC3250C, (AbstractC3250C) listIterator.next(), zF)) {
                            break;
                        }
                    }
                }
            }
            return b.d("Type parameter bounds mismatch");
        }
        for (int i12 = 0; i12 < arrayListD.size(); i12++) {
            if (!b((AbstractC3250C) arrayListD.get(i12), (AbstractC3250C) arrayListD2.get(i12), zF)) {
                return b.d("Value parameter type mismatch");
            }
        }
        if ((interfaceC0748a instanceof InterfaceC0767u) && (interfaceC0748a2 instanceof InterfaceC0767u) && ((InterfaceC0767u) interfaceC0748a).isSuspend() != ((InterfaceC0767u) interfaceC0748a2).isSuspend()) {
            return b.b("Incompatible suspendability");
        }
        if (z4) {
            AbstractC3250C returnType = interfaceC0748a.getReturnType();
            AbstractC3250C returnType2 = interfaceC0748a2.getReturnType();
            if (returnType != null && returnType2 != null && ((!J.f(returnType2) || !J.f(returnType)) && !C3260g.i(C3260g.f28011a, zF, returnType2.G0(), returnType.G0()))) {
                return b.b("Return type mismatch");
            }
        }
        b bVar = b.b;
        if (bVar != null) {
            return bVar;
        }
        b.a(0);
        throw null;
    }
}
