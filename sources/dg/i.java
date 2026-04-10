package dg;

import Bf.A;
import Bf.B;
import Bf.C0764q;
import Bf.E;
import Bf.EnumC0753f;
import Bf.I;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0761n;
import Bf.InterfaceC0762o;
import Bf.O;
import Bf.V;
import ag.C1196c;
import ag.C1197d;
import ag.C1201h;
import com.xiaomi.onetrack.api.al;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import rg.AbstractC3250C;
import rg.a0;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21526a = 0;

    static {
        new C1196c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = al.f19774N;
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(InterfaceC0748a interfaceC0748a, LinkedHashSet linkedHashSet) {
        if (interfaceC0748a == null) {
            a(73);
            throw null;
        }
        if (linkedHashSet.contains(interfaceC0748a)) {
            return;
        }
        Iterator<? extends InterfaceC0748a> it = interfaceC0748a.a().k().iterator();
        while (it.hasNext()) {
            InterfaceC0748a interfaceC0748aA = it.next().a();
            b(interfaceC0748aA, linkedHashSet);
            linkedHashSet.add(interfaceC0748aA);
        }
    }

    public static InterfaceC0752e c(AbstractC3250C abstractC3250C) {
        if (abstractC3250C == null) {
            a(45);
            throw null;
        }
        a0 a0VarD0 = abstractC3250C.D0();
        if (a0VarD0 == null) {
            a(46);
            throw null;
        }
        InterfaceC0752e interfaceC0752e = (InterfaceC0752e) a0VarD0.c();
        if (interfaceC0752e != null) {
            return interfaceC0752e;
        }
        a(47);
        throw null;
    }

    public static B d(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(21);
            throw null;
        }
        B bE = e(interfaceC0758k);
        if (bE != null) {
            return bE;
        }
        a(22);
        throw null;
    }

    public static B e(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(23);
            throw null;
        }
        while (interfaceC0758k != null) {
            if (interfaceC0758k instanceof B) {
                return (B) interfaceC0758k;
            }
            if (interfaceC0758k instanceof I) {
                return ((I) interfaceC0758k).getModule();
            }
            interfaceC0758k = interfaceC0758k.d();
        }
        return null;
    }

    public static V f(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(82);
            throw null;
        }
        if (interfaceC0758k instanceof O) {
            interfaceC0758k = ((O) interfaceC0758k).d0();
        }
        boolean z4 = interfaceC0758k instanceof InterfaceC0761n;
        V.a aVar = V.f1203a;
        if (z4) {
            ((InterfaceC0761n) interfaceC0758k).getSource().getClass();
        }
        return aVar;
    }

    public static C1197d g(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k != null) {
            C1196c c1196cH = h(interfaceC0758k);
            return c1196cH != null ? c1196cH.i() : g(interfaceC0758k.d()).b(interfaceC0758k.getName());
        }
        a(2);
        throw null;
    }

    public static C1196c h(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(5);
            throw null;
        }
        if ((interfaceC0758k instanceof B) || C3393i.f(interfaceC0758k)) {
            return C1196c.f10863c;
        }
        if (interfaceC0758k instanceof I) {
            return ((I) interfaceC0758k).c();
        }
        if (interfaceC0758k instanceof E) {
            return ((E) interfaceC0758k).c();
        }
        return null;
    }

    public static <D extends InterfaceC0758k> D i(InterfaceC0758k interfaceC0758k, Class<D> cls, boolean z4) {
        if (interfaceC0758k == null) {
            return null;
        }
        if (z4) {
            interfaceC0758k = (D) interfaceC0758k.d();
        }
        while (interfaceC0758k != null) {
            if (cls.isInstance(interfaceC0758k)) {
                return (D) interfaceC0758k;
            }
            interfaceC0758k = (D) interfaceC0758k.d();
        }
        return null;
    }

    public static InterfaceC0752e j(InterfaceC0752e interfaceC0752e) {
        if (interfaceC0752e == null) {
            a(44);
            throw null;
        }
        Iterator<AbstractC3250C> it = interfaceC0752e.i().g().iterator();
        while (it.hasNext()) {
            InterfaceC0752e interfaceC0752eC = c(it.next());
            if (interfaceC0752eC.getKind() != EnumC0753f.b) {
                return interfaceC0752eC;
            }
        }
        return null;
    }

    public static boolean k(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k != null) {
            return n(interfaceC0758k, EnumC0753f.f1212a) && interfaceC0758k.getName().equals(C1201h.f10871a);
        }
        a(34);
        throw null;
    }

    public static boolean l(InterfaceC0758k interfaceC0758k) {
        return n(interfaceC0758k, EnumC0753f.f1214f) && ((InterfaceC0752e) interfaceC0758k).g0();
    }

    public static boolean m(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k != null) {
            return n(interfaceC0758k, EnumC0753f.d);
        }
        a(36);
        throw null;
    }

    public static boolean n(InterfaceC0758k interfaceC0758k, EnumC0753f enumC0753f) {
        return (interfaceC0758k instanceof InterfaceC0752e) && ((InterfaceC0752e) interfaceC0758k).getKind() == enumC0753f;
    }

    public static boolean o(InterfaceC0758k interfaceC0758k) {
        if (interfaceC0758k == null) {
            a(1);
            throw null;
        }
        while (interfaceC0758k != null) {
            if (k(interfaceC0758k) || ((interfaceC0758k instanceof InterfaceC0762o) && ((InterfaceC0762o) interfaceC0758k).getVisibility() == C0764q.f1230f)) {
                return true;
            }
            interfaceC0758k = interfaceC0758k.d();
        }
        return false;
    }

    public static boolean p(AbstractC3250C abstractC3250C, InterfaceC0752e interfaceC0752e) {
        if (abstractC3250C == null) {
            a(30);
            throw null;
        }
        if (interfaceC0752e == null) {
            a(31);
            throw null;
        }
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC == null) {
            return false;
        }
        InterfaceC0758k interfaceC0758kA = interfaceC0755hC.a();
        return (interfaceC0758kA instanceof InterfaceC0755h) && interfaceC0752e.i().equals(((InterfaceC0755h) interfaceC0758kA).i());
    }

    public static boolean q(InterfaceC0758k interfaceC0758k) {
        return (n(interfaceC0758k, EnumC0753f.f1212a) || n(interfaceC0758k, EnumC0753f.b)) && ((InterfaceC0752e) interfaceC0758k).f() == A.b;
    }

    public static boolean r(AbstractC3250C abstractC3250C, InterfaceC0752e interfaceC0752e) {
        if (abstractC3250C == null) {
            a(32);
            throw null;
        }
        if (interfaceC0752e == null) {
            a(33);
            throw null;
        }
        if (p(abstractC3250C, interfaceC0752e)) {
            return true;
        }
        Iterator<AbstractC3250C> it = abstractC3250C.D0().g().iterator();
        while (it.hasNext()) {
            if (r(it.next(), interfaceC0752e)) {
                return true;
            }
        }
        return false;
    }

    public static boolean s(InterfaceC0758k interfaceC0758k) {
        return interfaceC0758k != null && (interfaceC0758k.d() instanceof E);
    }

    public static <D extends InterfaceC0749b> D t(D d) {
        if (d == null) {
            a(59);
            throw null;
        }
        while (d.getKind() == InterfaceC0749b.a.b) {
            Collection<? extends InterfaceC0749b> collectionK = d.k();
            if (collectionK.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d);
            }
            d = (D) collectionK.iterator().next();
        }
        return d;
    }
}
