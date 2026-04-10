package Ef;

import Bf.AbstractC0763p;
import Bf.C0764q;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.U;
import Bf.d0;
import Cf.h;
import ag.C1199f;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import lg.C2918b;
import lg.C2919c;
import lg.InterfaceC2921e;
import rg.AbstractC3250C;
import rg.i0;
import rg.m0;

/* JADX INFO: loaded from: classes6.dex */
public class N extends b0 implements Bf.M {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C0817u f2282V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public C0817u f2283W;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bf.A f2284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bf.r f2285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Collection<? extends Bf.M> f2286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Bf.M f2287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InterfaceC0749b.a f2288m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2289n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2290o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f2293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public List<Bf.P> f2294s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bf.P f2295t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Q f2296u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f2297w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public O f2298x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public P f2299y;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC0758k f2300a;
        public Bf.A b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bf.r f2301c;
        public InterfaceC0749b.a e;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Bf.P f2304h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C1199f f2305i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC3250C f2306j;
        public Bf.M d = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public i0 f2302f = i0.f28018a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f2303g = true;

        public a() {
            this.f2300a = N.this.d();
            this.b = N.this.f();
            this.f2301c = N.this.getVisibility();
            this.e = N.this.getKind();
            this.f2304h = N.this.f2295t;
            this.f2305i = N.this.getName();
            this.f2306j = N.this.getType();
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX DEBUG: Class process forced to load method for inline: Ef.P.G(int):void */
        /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: Ef.N */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.internal.n, lf.a] */
        public final N b() {
            AbstractC0801d abstractC0801d;
            Q q10;
            O o10;
            P p10;
            ?? r02;
            N n5 = N.this;
            n5.getClass();
            InterfaceC0758k interfaceC0758k = this.f2300a;
            Bf.A a10 = this.b;
            Bf.r rVar = this.f2301c;
            Bf.M m4 = this.d;
            InterfaceC0749b.a aVar = this.e;
            U.a aVar2 = Bf.U.f1202v;
            N nE0 = n5.E0(interfaceC0758k, a10, rVar, m4, aVar, this.f2305i);
            List<Bf.Z> typeParameters = n5.getTypeParameters();
            ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
            m0 m0VarT = E2.x.t(typeParameters, this.f2302f, nE0, arrayList);
            AbstractC3250C abstractC3250C = this.f2306j;
            AbstractC3250C abstractC3250CJ = m0VarT.j(3, abstractC3250C);
            if (abstractC3250CJ != null) {
                int i10 = 2;
                AbstractC3250C abstractC3250CJ2 = m0VarT.j(2, abstractC3250C);
                if (abstractC3250CJ2 != null) {
                    nE0.G0(abstractC3250CJ2);
                }
                Bf.P p11 = this.f2304h;
                if (p11 != null) {
                    AbstractC0801d abstractC0801dB = p11.b(m0VarT);
                    abstractC0801d = abstractC0801dB != null ? abstractC0801dB : null;
                }
                Q q11 = n5.f2296u;
                if (q11 != null) {
                    AbstractC3250C abstractC3250CJ3 = m0VarT.j(2, q11.getType());
                    q10 = abstractC3250CJ3 == null ? null : new Q(nE0, new C2919c(nE0, abstractC3250CJ3, q11.getValue()), q11.getAnnotations());
                } else {
                    q10 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Bf.P p12 : n5.f2294s) {
                    AbstractC3250C abstractC3250CJ4 = m0VarT.j(i10, p12.getType());
                    Q q12 = abstractC3250CJ4 == null ? null : new Q(nE0, new C2918b(nE0, abstractC3250CJ4, ((InterfaceC2921e) p12.getValue()).a(), p12.getValue()), p12.getAnnotations());
                    if (q12 != null) {
                        arrayList2.add(q12);
                    }
                    i10 = 2;
                }
                nE0.H0(abstractC3250CJ, arrayList, abstractC0801d, q10, arrayList2);
                O o11 = n5.f2298x;
                InterfaceC0749b.a aVar3 = InterfaceC0749b.a.b;
                if (o11 == null) {
                    o10 = null;
                } else {
                    Cf.h annotations = o11.getAnnotations();
                    Bf.A a11 = this.b;
                    Bf.r visibility = n5.f2298x.getVisibility();
                    if (this.e == aVar3 && C0764q.e(visibility.d())) {
                        visibility = C0764q.f1232h;
                    }
                    Bf.r rVar2 = visibility;
                    O o12 = n5.f2298x;
                    boolean z4 = o12.e;
                    InterfaceC0749b.a aVar4 = this.e;
                    Bf.M m10 = this.d;
                    o10 = new O(nE0, annotations, a11, rVar2, z4, o12.f2275f, o12.f2278i, aVar4, m10 == null ? null : m10.getGetter(), aVar2);
                }
                if (o10 != null) {
                    O o13 = n5.f2298x;
                    AbstractC3250C abstractC3250C2 = o13.f2308m;
                    o10.f2281l = o13.t0() != null ? o13.t0().b(m0VarT) : null;
                    o10.E0(abstractC3250C2 != null ? m0VarT.j(3, abstractC3250C2) : null);
                }
                P p13 = n5.f2299y;
                if (p13 == null) {
                    p10 = null;
                } else {
                    Cf.h annotations2 = p13.getAnnotations();
                    Bf.A a12 = this.b;
                    Bf.r visibility2 = n5.f2299y.getVisibility();
                    if (this.e == aVar3 && C0764q.e(visibility2.d())) {
                        visibility2 = C0764q.f1232h;
                    }
                    Bf.r rVar3 = visibility2;
                    P p14 = n5.f2299y;
                    boolean z7 = p14.e;
                    boolean z10 = p14.f2275f;
                    boolean z11 = p14.f2278i;
                    InterfaceC0749b.a aVar5 = this.e;
                    Bf.M m11 = this.d;
                    p10 = new P(nE0, annotations2, a12, rVar3, z7, z10, z11, aVar5, m11 == null ? null : m11.getSetter(), aVar2);
                }
                if (p10 != null) {
                    List listE0 = AbstractC0820x.E0(p10, n5.f2299y.e(), m0VarT, false, false, null);
                    if (listE0 == null) {
                        listE0 = Collections.singletonList(P.D0(p10, C2718b.e(this.f2300a).n(), n5.f2299y.e().get(0).getAnnotations()));
                    }
                    if (listE0.size() != 1) {
                        throw new IllegalStateException();
                    }
                    P p15 = n5.f2299y;
                    if (p15 == null) {
                        N.G(31);
                        throw null;
                    }
                    p10.f2281l = p15.t0() != null ? p15.t0().b(m0VarT) : null;
                    d0 d0Var = (d0) listE0.get(0);
                    if (d0Var == null) {
                        P.G(6);
                        throw null;
                    }
                    p10.f2310m = d0Var;
                }
                C0817u c0817u = n5.f2282V;
                C0817u c0817u2 = c0817u == null ? null : new C0817u(c0817u.getAnnotations(), nE0);
                C0817u c0817u3 = n5.f2283W;
                nE0.F0(o10, p10, c0817u2, c0817u3 != null ? new C0817u(c0817u3.getAnnotations(), nE0) : null);
                if (this.f2303g) {
                    Ag.g gVar = new Ag.g();
                    Iterator<? extends Bf.M> it = n5.k().iterator();
                    while (it.hasNext()) {
                        gVar.add(it.next().b(m0VarT));
                    }
                    nE0.f2286k = gVar;
                }
                if (!n5.isConst() || (r02 = n5.f2339h) == 0) {
                    return nE0;
                }
                nE0.B0(n5.f2338g, r02);
                return nE0;
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC0758k interfaceC0758k, Bf.M m4, Cf.h hVar, Bf.A a10, Bf.r rVar, boolean z4, C1199f c1199f, InterfaceC0749b.a aVar, Bf.U u10, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13) {
        super(interfaceC0758k, hVar, c1199f, z4, u10);
        if (interfaceC0758k == null) {
            G(0);
            throw null;
        }
        if (hVar == null) {
            G(1);
            throw null;
        }
        if (a10 == null) {
            G(2);
            throw null;
        }
        if (rVar == null) {
            G(3);
            throw null;
        }
        if (c1199f == null) {
            G(4);
            throw null;
        }
        if (aVar == null) {
            G(5);
            throw null;
        }
        if (u10 == null) {
            G(6);
            throw null;
        }
        this.f2286k = null;
        this.f2294s = Collections.emptyList();
        this.f2284i = a10;
        this.f2285j = rVar;
        this.f2287l = m4 == null ? this : m4;
        this.f2288m = aVar;
        this.f2289n = z7;
        this.f2290o = z10;
        this.f2291p = z11;
        this.f2292q = z12;
        this.f2293r = z13;
    }

    public static N D0(InterfaceC0752e interfaceC0752e, Bf.A a10, C0764q.h hVar, boolean z4, C1199f c1199f, InterfaceC0749b.a aVar, Bf.U u10) {
        h.a.C0016a c0016a = h.a.f1738a;
        if (interfaceC0752e == null) {
            G(7);
            throw null;
        }
        if (hVar == null) {
            G(10);
            throw null;
        }
        if (c1199f == null) {
            G(11);
            throw null;
        }
        if (u10 != null) {
            return new N(interfaceC0752e, null, c0016a, a10, hVar, z4, c1199f, aVar, u10, false, false, false, false, false);
        }
        G(13);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void G(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX DEBUG: Method merged with bridge method: I(LBf/e;LBf/A;LBf/p;)LBf/b; */
    @Override // Bf.InterfaceC0749b
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public final N I(InterfaceC0752e interfaceC0752e, Bf.A a10, AbstractC0763p abstractC0763p) {
        InterfaceC0749b.a aVar = InterfaceC0749b.a.b;
        a aVar2 = new a();
        if (interfaceC0752e == null) {
            a.a(0);
            throw null;
        }
        aVar2.f2300a = interfaceC0752e;
        aVar2.d = null;
        aVar2.b = a10;
        if (abstractC0763p == null) {
            a.a(8);
            throw null;
        }
        aVar2.f2301c = abstractC0763p;
        aVar2.e = aVar;
        aVar2.f2303g = false;
        N nB = aVar2.b();
        if (nB != null) {
            return nB;
        }
        G(42);
        throw null;
    }

    public N E0(InterfaceC0758k interfaceC0758k, Bf.A a10, Bf.r rVar, Bf.M m4, InterfaceC0749b.a aVar, C1199f c1199f) {
        U.a aVar2 = Bf.U.f1202v;
        if (interfaceC0758k == null) {
            G(32);
            throw null;
        }
        if (a10 == null) {
            G(33);
            throw null;
        }
        if (rVar == null) {
            G(34);
            throw null;
        }
        if (aVar == null) {
            G(35);
            throw null;
        }
        if (c1199f == null) {
            G(36);
            throw null;
        }
        Cf.h annotations = getAnnotations();
        boolean zIsConst = isConst();
        boolean zIsExternal = isExternal();
        return new N(interfaceC0758k, m4, annotations, a10, rVar, this.f2337f, c1199f, aVar, aVar2, this.f2289n, zIsConst, this.f2291p, zIsExternal, this.f2293r);
    }

    public final void F0(O o10, P p10, C0817u c0817u, C0817u c0817u2) {
        this.f2298x = o10;
        this.f2299y = p10;
        this.f2282V = c0817u;
        this.f2283W = c0817u2;
    }

    public void G0(AbstractC3250C abstractC3250C) {
    }

    public final void H0(AbstractC3250C abstractC3250C, List list, Bf.P p10, Q q10, List list2) {
        if (abstractC3250C == null) {
            G(17);
            throw null;
        }
        if (list == null) {
            G(18);
            throw null;
        }
        if (list2 == null) {
            G(19);
            throw null;
        }
        this.e = abstractC3250C;
        this.f2297w = new ArrayList(list);
        this.f2296u = q10;
        this.f2295t = p10;
        this.f2294s = list2;
    }

    @Override // Bf.M
    public final C0817u K() {
        return this.f2282V;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Collection<? extends Bf.b> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Bf.InterfaceC0749b
    public final void N(Collection<? extends InterfaceC0749b> collection) {
        if (collection != 0) {
            this.f2286k = collection;
        } else {
            G(40);
            throw null;
        }
    }

    @Override // Bf.InterfaceC0748a
    public <V> V R(InterfaceC0748a.InterfaceC0012a<V> interfaceC0012a) {
        return null;
    }

    @Override // Bf.f0
    public final boolean V() {
        return this.f2293r;
    }

    @Override // Ef.a0, Bf.InterfaceC0748a
    public final Bf.P Z() {
        return this.f2295t;
    }

    @Override // Ef.a0, Bf.InterfaceC0748a
    public final Bf.P b0() {
        return this.f2296u;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean e0() {
        return false;
    }

    @Override // Bf.InterfaceC0772z
    public final Bf.A f() {
        Bf.A a10 = this.f2284i;
        if (a10 != null) {
            return a10;
        }
        G(24);
        throw null;
    }

    @Override // Bf.M
    public final O getGetter() {
        return this.f2298x;
    }

    @Override // Bf.InterfaceC0749b
    public final InterfaceC0749b.a getKind() {
        InterfaceC0749b.a aVar = this.f2288m;
        if (aVar != null) {
            return aVar;
        }
        G(39);
        throw null;
    }

    @Override // Ef.a0, Bf.InterfaceC0748a
    public final AbstractC3250C getReturnType() {
        AbstractC3250C type = getType();
        if (type != null) {
            return type;
        }
        G(23);
        throw null;
    }

    @Override // Bf.M
    public final Bf.O getSetter() {
        return this.f2299y;
    }

    @Override // Ef.a0, Bf.InterfaceC0748a
    public final List<Bf.Z> getTypeParameters() {
        ArrayList arrayList = this.f2297w;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for ".concat(AbstractC0813p.k0(this)));
    }

    @Override // Bf.InterfaceC0762o, Bf.InterfaceC0772z
    public final Bf.r getVisibility() {
        Bf.r rVar = this.f2285j;
        if (rVar != null) {
            return rVar;
        }
        G(25);
        throw null;
    }

    @Override // Bf.e0
    public boolean isConst() {
        return this.f2290o;
    }

    @Override // Bf.InterfaceC0772z
    public boolean isExternal() {
        return this.f2292q;
    }

    @Override // Bf.InterfaceC0748a
    public final Collection<? extends Bf.M> k() {
        Collection<? extends Bf.M> collectionEmptyList = this.f2286k;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList != null) {
            return collectionEmptyList;
        }
        G(41);
        throw null;
    }

    @Override // Bf.InterfaceC0772z
    public final boolean m0() {
        return this.f2291p;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d) {
        return (R) interfaceC0760m.g(this, d);
    }

    @Override // Bf.M
    public final ArrayList o() {
        ArrayList arrayList = new ArrayList(2);
        O o10 = this.f2298x;
        if (o10 != null) {
            arrayList.add(o10);
        }
        P p10 = this.f2299y;
        if (p10 != null) {
            arrayList.add(p10);
        }
        return arrayList;
    }

    @Override // Bf.InterfaceC0748a
    public final List<Bf.P> w0() {
        List<Bf.P> list = this.f2294s;
        if (list != null) {
            return list;
        }
        G(22);
        throw null;
    }

    @Override // Bf.e0
    public final boolean x0() {
        return this.f2289n;
    }

    @Override // Bf.M
    public final C0817u y() {
        return this.f2283W;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: b(Lrg/m0;)LBf/l; */
    @Override // Bf.W
    public final Bf.M b(m0 m0Var) {
        if (m0Var == null) {
            G(27);
            throw null;
        }
        if (m0Var.f28023a.e()) {
            return this;
        }
        a aVar = new a();
        i0 i0VarG = m0Var.g();
        if (i0VarG == null) {
            a.a(15);
            throw null;
        }
        aVar.f2302f = i0VarG;
        aVar.d = a();
        return aVar.b();
    }

    /* JADX DEBUG: Method merged with bridge method: a()LBf/a; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/b; */
    /* JADX DEBUG: Method merged with bridge method: a()LBf/k; */
    /* JADX DEBUG: Method merged with bridge method: z0()LBf/n; */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Bf.M] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // Ef.AbstractC0814q
    public final Bf.M a() {
        Bf.M m4 = this.f2287l;
        ?? A10 = this;
        if (m4 != this) {
            A10 = m4.a();
        }
        if (A10 != 0) {
            return A10;
        }
        G(38);
        throw null;
    }
}
