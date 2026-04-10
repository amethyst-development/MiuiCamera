package Ef;

import Bf.C0764q;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import ag.C1199f;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kg.i;
import lf.InterfaceC2906a;
import qg.c;
import rg.AbstractC3261h;
import rg.C3266m;

/* JADX INFO: renamed from: Ef.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0815s extends AbstractC0810m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3266m f2365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f2366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qg.i<Set<C1199f>> f2367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Cf.h f2368j;

    /* JADX INFO: renamed from: Ef.s$a */
    public class a extends kg.j {
        public final qg.g<C1199f, Collection<? extends Bf.T>> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final qg.g<C1199f, Collection<? extends Bf.M>> f2369c;
        public final qg.i<Collection<InterfaceC0758k>> d;
        public final /* synthetic */ C0815s e;

        /* JADX INFO: renamed from: Ef.s$a$a, reason: collision with other inner class name */
        public class C0032a implements lf.l<C1199f, Collection<? extends Bf.T>> {
            public C0032a() {
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final Collection<? extends Bf.T> invoke(C1199f c1199f) {
                C1199f c1199f2 = c1199f;
                a aVar = a.this;
                if (c1199f2 != null) {
                    return aVar.j(c1199f2, aVar.i().g(c1199f2, Jf.b.f4083f));
                }
                aVar.getClass();
                a.h(8);
                throw null;
            }
        }

        /* JADX INFO: renamed from: Ef.s$a$b */
        public class b implements lf.l<C1199f, Collection<? extends Bf.M>> {
            public b() {
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final Collection<? extends Bf.M> invoke(C1199f c1199f) {
                C1199f c1199f2 = c1199f;
                a aVar = a.this;
                if (c1199f2 != null) {
                    return aVar.j(c1199f2, aVar.i().b(c1199f2, Jf.b.f4083f));
                }
                aVar.getClass();
                a.h(4);
                throw null;
            }
        }

        /* JADX INFO: renamed from: Ef.s$a$c */
        public class c implements InterfaceC2906a<Collection<InterfaceC0758k>> {
            public c() {
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final Collection<InterfaceC0758k> invoke() {
                a aVar = a.this;
                aVar.getClass();
                HashSet hashSet = new HashSet();
                for (C1199f c1199f : aVar.e.f2367i.invoke()) {
                    if (c1199f == null) {
                        a.h(5);
                        throw null;
                    }
                    hashSet.addAll((Collection) ((c.k) aVar.b).invoke(c1199f));
                    hashSet.addAll((Collection) ((c.k) aVar.f2369c).invoke(c1199f));
                }
                return hashSet;
            }
        }

        public a(C0815s c0815s, qg.l lVar) {
            if (lVar == null) {
                h(0);
                throw null;
            }
            this.e = c0815s;
            this.b = lVar.c(new C0032a());
            this.f2369c = lVar.c(new b());
            this.d = lVar.e(new c());
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void h(int i10) {
            String str;
            int i11;
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                        break;
                }
            } else {
                str = "@NotNull method %s.%s must not return null";
            }
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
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
                case 1:
                case 4:
                case 5:
                case 8:
                case 10:
                    objArr[0] = "name";
                    break;
                case 2:
                case 6:
                    objArr[0] = "location";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
                case 11:
                    objArr[0] = "fromSupertypes";
                    break;
                case 13:
                    objArr[0] = "kindFilter";
                    break;
                case 14:
                    objArr[0] = "nameFilter";
                    break;
                case 20:
                    objArr[0] = TtmlNode.TAG_P;
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 3) {
                objArr[1] = "getContributedVariables";
            } else if (i10 == 7) {
                objArr[1] = "getContributedFunctions";
            } else if (i10 == 9) {
                objArr[1] = "getSupertypeScope";
            } else if (i10 != 12) {
                switch (i10) {
                    case 15:
                        objArr[1] = "getContributedDescriptors";
                        break;
                    case 16:
                        objArr[1] = "computeAllDeclarations";
                        break;
                    case 17:
                        objArr[1] = "getFunctionNames";
                        break;
                    case 18:
                        objArr[1] = "getClassifierNames";
                        break;
                    case 19:
                        objArr[1] = "getVariableNames";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                        break;
                }
            } else {
                objArr[1] = "resolveFakeOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                    objArr[2] = "getContributedVariables";
                    break;
                case 3:
                case 7:
                case 9:
                case 12:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                case 4:
                    objArr[2] = "computeProperties";
                    break;
                case 5:
                case 6:
                    objArr[2] = "getContributedFunctions";
                    break;
                case 8:
                    objArr[2] = "computeFunctions";
                    break;
                case 10:
                case 11:
                    objArr[2] = "resolveFakeOverrides";
                    break;
                case 13:
                case 14:
                    objArr[2] = "getContributedDescriptors";
                    break;
                case 20:
                    objArr[2] = "printScopeStructure";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 7 && i10 != 9 && i10 != 12) {
                switch (i10) {
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        throw new IllegalArgumentException(str2);
                }
            }
            throw new IllegalStateException(str2);
        }

        @Override // kg.j, kg.i
        public final Set<C1199f> a() {
            Set<C1199f> setInvoke = this.e.f2367i.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(17);
            throw null;
        }

        @Override // kg.j, kg.i
        public final Collection b(C1199f c1199f, Jf.b bVar) {
            if (c1199f != null) {
                return (Collection) ((c.k) this.f2369c).invoke(c1199f);
            }
            h(1);
            throw null;
        }

        @Override // kg.j, kg.i
        public final Set<C1199f> c() {
            Set<C1199f> setInvoke = this.e.f2367i.invoke();
            if (setInvoke != null) {
                return setInvoke;
            }
            h(19);
            throw null;
        }

        @Override // kg.j, kg.l
        public final Collection<InterfaceC0758k> d(kg.d dVar, lf.l<? super C1199f, Boolean> lVar) {
            if (dVar == null) {
                h(13);
                throw null;
            }
            if (lVar == null) {
                h(14);
                throw null;
            }
            Collection<InterfaceC0758k> collectionInvoke = this.d.invoke();
            if (collectionInvoke != null) {
                return collectionInvoke;
            }
            h(15);
            throw null;
        }

        @Override // kg.j, kg.i
        public final Set<C1199f> f() {
            Set<C1199f> setEmptySet = Collections.emptySet();
            if (setEmptySet != null) {
                return setEmptySet;
            }
            h(18);
            throw null;
        }

        @Override // kg.j, kg.i
        public final Collection<? extends Bf.T> g(C1199f c1199f, Jf.b bVar) {
            if (c1199f != null) {
                return (Collection) ((c.k) this.b).invoke(c1199f);
            }
            h(5);
            throw null;
        }

        public final kg.i i() {
            kg.i iVarL = ((AbstractC3261h) this.e.i()).g().iterator().next().l();
            if (iVarL != null) {
                return iVarL;
            }
            h(9);
            throw null;
        }

        public final LinkedHashSet j(C1199f c1199f, Collection collection) {
            if (c1199f == null) {
                h(10);
                throw null;
            }
            if (collection == null) {
                h(11);
                throw null;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            dg.m.e.h(c1199f, collection, Collections.emptySet(), this.e, new C0816t(linkedHashSet));
            return linkedHashSet;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0815s(qg.l lVar, InterfaceC0752e interfaceC0752e, rg.J j10, C1199f c1199f, qg.i iVar, Cf.h hVar, Bf.U u10) {
        super(lVar, interfaceC0752e, c1199f, u10);
        if (lVar == null) {
            z0(6);
            throw null;
        }
        if (interfaceC0752e == null) {
            z0(7);
            throw null;
        }
        if (j10 == null) {
            z0(8);
            throw null;
        }
        if (c1199f == null) {
            z0(9);
            throw null;
        }
        if (iVar == null) {
            z0(10);
            throw null;
        }
        if (u10 == null) {
            z0(12);
            throw null;
        }
        this.f2368j = hVar;
        this.f2365g = new C3266m(this, Collections.emptyList(), Collections.singleton(j10), lVar);
        this.f2366h = new a(this, lVar);
        this.f2367i = iVar;
    }

    public static C0815s C0(qg.l lVar, InterfaceC0752e interfaceC0752e, C1199f c1199f, qg.i<Set<C1199f>> iVar, Cf.h hVar, Bf.U u10) {
        if (lVar == null) {
            z0(0);
            throw null;
        }
        if (interfaceC0752e == null) {
            z0(1);
            throw null;
        }
        if (c1199f == null) {
            z0(2);
            throw null;
        }
        if (iVar == null) {
            z0(3);
            throw null;
        }
        if (u10 != null) {
            return new C0815s(lVar, interfaceC0752e, interfaceC0752e.m(), c1199f, iVar, hVar, u10);
        }
        z0(5);
        throw null;
    }

    public static /* synthetic */ void z0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i10) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Bf.InterfaceC0752e
    public final boolean A0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0752e> T() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(23);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Bf.b0<rg.J> c0() {
        return null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
    public final Bf.A f() {
        return Bf.A.f1182a;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean g0() {
        return false;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        Cf.h hVar = this.f2368j;
        if (hVar != null) {
            return hVar;
        }
        z0(21);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final Collection<InterfaceC0751d> getConstructors() {
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(16);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final EnumC0753f getKind() {
        return EnumC0753f.d;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        C0764q.h hVar = C0764q.e;
        if (hVar != null) {
            return hVar;
        }
        z0(20);
        throw null;
    }

    @Override // Bf.InterfaceC0755h
    public final rg.a0 i() {
        C3266m c3266m = this.f2365g;
        if (c3266m != null) {
            return c3266m;
        }
        z0(17);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean i0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.E
    public final kg.i k0(sg.g gVar) {
        if (gVar == null) {
            z0(13);
            throw null;
        }
        a aVar = this.f2366h;
        if (aVar != null) {
            return aVar;
        }
        z0(14);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final boolean l0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return false;
    }

    @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
    public final List<Bf.Z> n() {
        List<Bf.Z> listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        z0(22);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final kg.i o0() {
        i.b bVar = i.b.b;
        if (bVar != null) {
            return bVar;
        }
        z0(15);
        throw null;
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0752e p0() {
        return null;
    }

    @Override // Bf.InterfaceC0756i
    public final boolean q() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // Bf.InterfaceC0752e
    public final InterfaceC0751d u() {
        return null;
    }
}
