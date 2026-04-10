package cg;

import A.C0542c0;
import A.Q;
import A3.C0671c2;
import Bf.A;
import Bf.AbstractC0763p;
import Bf.C0764q;
import Bf.D;
import Bf.EnumC0753f;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0761n;
import Bf.InterfaceC0767u;
import Bf.InterfaceC0772z;
import Bf.L;
import Bf.M;
import Bf.P;
import Bf.Y;
import Bf.d0;
import Bf.e0;
import Bf.r;
import Cg.q;
import Ef.AbstractC0801d;
import Ef.AbstractC0803f;
import Ef.AbstractC0808k;
import Ef.C;
import Ef.C0809l;
import Ef.C0817u;
import Ef.E;
import Ef.I;
import Ef.K;
import Ef.N;
import Ef.O;
import Ef.Z;
import P9.B;
import We.s;
import Xe.u;
import Xe.w;
import ag.C1196c;
import ag.C1197d;
import ag.C1199f;
import ag.C1201h;
import cg.AbstractC1455c;
import cg.EnumC1468p;
import com.android.camera.module.FunModule;
import fg.AbstractC2610g;
import fg.C2604a;
import fg.C2605b;
import fg.r;
import hg.C2718b;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import of.AbstractC3110a;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3248A;
import rg.C3254a;
import rg.C3270q;
import rg.J;
import rg.S;
import rg.a0;
import rg.f0;
import rg.o0;
import rg.q0;
import rg.r0;
import sf.InterfaceC3332d;
import sf.InterfaceC3339k;
import tg.C3390f;
import tg.C3391g;
import tg.C3393i;
import tg.EnumC3392h;
import yf.m;

/* JADX INFO: renamed from: cg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1456d extends AbstractC1455c implements InterfaceC1460h {
    public final C1461i d;
    public final We.n e = Ag.a.w(new b());

    /* JADX INFO: renamed from: cg.d$a */
    public final class a implements InterfaceC0760m<s, StringBuilder> {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // Bf.InterfaceC0760m
        public final Object a(Z z4, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d.this.g0(z4, true, builder, true);
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object b(E e, Object obj) {
            InterfaceC0751d interfaceC0751dU;
            String str;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            boolean z4 = e.getKind() == EnumC0753f.d;
            if (!c1456d.r()) {
                c1456d.y(builder, e, null);
                List<P> listF0 = e.f0();
                kotlin.jvm.internal.l.e(listF0, "klass.contextReceivers");
                c1456d.C(listF0, builder);
                if (!z4) {
                    r visibility = e.getVisibility();
                    kotlin.jvm.internal.l.e(visibility, "klass.visibility");
                    c1456d.i0(visibility, builder);
                }
                if ((e.getKind() != EnumC0753f.b || e.f() != A.d) && (!e.getKind().a() || e.f() != A.f1182a)) {
                    A aF = e.f();
                    kotlin.jvm.internal.l.e(aF, "klass.modality");
                    c1456d.L(aF, builder, C1456d.v(e));
                }
                c1456d.K(e, builder);
                c1456d.N(builder, c1456d.q().contains(EnumC1459g.INNER) && e.q(), "inner");
                c1456d.N(builder, c1456d.q().contains(EnumC1459g.DATA) && e.A0(), "data");
                c1456d.N(builder, c1456d.q().contains(EnumC1459g.INLINE) && e.isInline(), "inline");
                c1456d.N(builder, c1456d.q().contains(EnumC1459g.VALUE) && e.l0(), "value");
                c1456d.N(builder, c1456d.q().contains(EnumC1459g.FUN) && e.i0(), FunModule.VIDEO_MODE_FUN);
                if (e instanceof Y) {
                    str = "typealias";
                } else if (e.g0()) {
                    str = "companion object";
                } else {
                    int iOrdinal = e.getKind().ordinal();
                    if (iOrdinal == 0) {
                        str = "class";
                    } else if (iOrdinal == 1) {
                        str = JamXmlElements.INTERFACE;
                    } else if (iOrdinal == 2) {
                        str = "enum class";
                    } else if (iOrdinal == 3) {
                        str = "enum entry";
                    } else if (iOrdinal == 4) {
                        str = "annotation class";
                    } else {
                        if (iOrdinal != 5) {
                            throw new We.h();
                        }
                        str = "object";
                    }
                }
                builder.append(c1456d.I(str));
            }
            boolean zL = dg.i.l(e);
            C1461i c1461i = c1456d.d;
            if (zL) {
                if (((Boolean) c1461i.f11884F.getValue(c1461i, C1461i.f11878W[30])).booleanValue()) {
                    if (c1456d.r()) {
                        builder.append("companion object");
                    }
                    C1456d.X(builder);
                    InterfaceC0758k interfaceC0758kD = e.d();
                    if (interfaceC0758kD != null) {
                        builder.append("of ");
                        C1199f name = interfaceC0758kD.getName();
                        kotlin.jvm.internal.l.e(name, "containingDeclaration.name");
                        builder.append(c1456d.O(name, false));
                    }
                }
                if (c1456d.u() || !kotlin.jvm.internal.l.a(e.getName(), C1201h.b)) {
                    if (!c1456d.r()) {
                        C1456d.X(builder);
                    }
                    C1199f name2 = e.getName();
                    kotlin.jvm.internal.l.e(name2, "descriptor.name");
                    builder.append(c1456d.O(name2, true));
                }
            } else {
                if (!c1456d.r()) {
                    C1456d.X(builder);
                }
                c1456d.P(e, builder, true);
            }
            if (!z4) {
                List<Bf.Z> listN = e.n();
                kotlin.jvm.internal.l.e(listN, "klass.declaredTypeParameters");
                c1456d.d0(listN, builder, false);
                c1456d.A(e, builder);
                if (!e.getKind().a() && ((Boolean) c1461i.f11905i.getValue(c1461i, C1461i.f11878W[7])).booleanValue() && (interfaceC0751dU = e.u()) != null) {
                    builder.append(" ");
                    c1456d.y(builder, interfaceC0751dU, null);
                    r visibility2 = interfaceC0751dU.getVisibility();
                    kotlin.jvm.internal.l.e(visibility2, "primaryConstructor.visibility");
                    c1456d.i0(visibility2, builder);
                    builder.append(c1456d.I(JamXmlElements.CONSTRUCTOR));
                    List<d0> listE = interfaceC0751dU.e();
                    kotlin.jvm.internal.l.e(listE, "primaryConstructor.valueParameters");
                    c1456d.h0(listE, interfaceC0751dU.j0(), builder);
                }
                if (!((Boolean) c1461i.f11919w.getValue(c1461i, C1461i.f11878W[21])).booleanValue() && !yf.j.E(e.m())) {
                    Collection<AbstractC3250C> collectionG = e.i().g();
                    kotlin.jvm.internal.l.e(collectionG, "klass.typeConstructor.supertypes");
                    if (!collectionG.isEmpty() && (collectionG.size() != 1 || !yf.j.x(collectionG.iterator().next()))) {
                        C1456d.X(builder);
                        builder.append(": ");
                        u.Y(collectionG, builder, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new Of.j(c1456d, 1));
                    }
                }
                c1456d.j0(listN, builder);
            }
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object c(AbstractC0808k abstractC0808k, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d.this.b0(abstractC0808k, builder, true);
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object d(K k10, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            c1456d.T(k10.e, "package-fragment", builder);
            if (c1456d.d.n()) {
                builder.append(" in ");
                c1456d.P(k10.d(), builder, false);
            }
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object e(Ef.P p10, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            o(p10, builder, "setter");
            return s.f9920a;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01ac  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void f(InterfaceC0767u interfaceC0767u, StringBuilder builder) {
            boolean z4;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            boolean zR = c1456d.r();
            C1461i c1461i = c1456d.d;
            if (!zR) {
                C1462j c1462j = c1461i.f11903g;
                InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
                if (!((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[5])).booleanValue()) {
                    c1456d.y(builder, interfaceC0767u, null);
                    List<P> listW0 = interfaceC0767u.w0();
                    kotlin.jvm.internal.l.e(listW0, "function.contextReceiverParameters");
                    c1456d.C(listW0, builder);
                    r visibility = interfaceC0767u.getVisibility();
                    kotlin.jvm.internal.l.e(visibility, "function.visibility");
                    c1456d.i0(visibility, builder);
                    c1456d.M(interfaceC0767u, builder);
                    if (((Boolean) c1461i.f11895R.getValue(c1461i, interfaceC3339kArr[42])).booleanValue()) {
                        c1456d.K(interfaceC0767u, builder);
                    }
                    c1456d.S(interfaceC0767u, builder);
                    if (((Boolean) c1461i.f11895R.getValue(c1461i, interfaceC3339kArr[42])).booleanValue()) {
                        boolean z7 = false;
                        if (interfaceC0767u.isOperator()) {
                            Collection<? extends InterfaceC0749b> collectionK = interfaceC0767u.k();
                            kotlin.jvm.internal.l.e(collectionK, "functionDescriptor.overriddenDescriptors");
                            Collection<? extends InterfaceC0749b> collection = collectionK;
                            if (!collection.isEmpty()) {
                                Iterator<T> it = collection.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (((InterfaceC0767u) it.next()).isOperator()) {
                                        if (((Boolean) c1461i.f11891N.getValue(c1461i, C1461i.f11878W[38])).booleanValue()) {
                                            break;
                                        }
                                        if (interfaceC0767u.isInfix()) {
                                            Collection<? extends InterfaceC0749b> collectionK2 = interfaceC0767u.k();
                                            kotlin.jvm.internal.l.e(collectionK2, "functionDescriptor.overriddenDescriptors");
                                            Collection<? extends InterfaceC0749b> collection2 = collectionK2;
                                            if (collection2.isEmpty()) {
                                                z7 = true;
                                            } else {
                                                Iterator<T> it2 = collection2.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        break;
                                                    } else if (((InterfaceC0767u) it2.next()).isInfix()) {
                                                        if (((Boolean) c1461i.f11891N.getValue(c1461i, C1461i.f11878W[38])).booleanValue()) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        c1456d.N(builder, interfaceC0767u.s(), "tailrec");
                                        c1456d.N(builder, interfaceC0767u.isSuspend(), "suspend");
                                        c1456d.N(builder, interfaceC0767u.isInline(), "inline");
                                        c1456d.N(builder, z7, "infix");
                                        c1456d.N(builder, z4, "operator");
                                    }
                                }
                                z4 = false;
                                if (interfaceC0767u.isInfix()) {
                                }
                                c1456d.N(builder, interfaceC0767u.s(), "tailrec");
                                c1456d.N(builder, interfaceC0767u.isSuspend(), "suspend");
                                c1456d.N(builder, interfaceC0767u.isInline(), "inline");
                                c1456d.N(builder, z7, "infix");
                                c1456d.N(builder, z4, "operator");
                            }
                            z4 = true;
                            if (interfaceC0767u.isInfix()) {
                            }
                            c1456d.N(builder, interfaceC0767u.s(), "tailrec");
                            c1456d.N(builder, interfaceC0767u.isSuspend(), "suspend");
                            c1456d.N(builder, interfaceC0767u.isInline(), "inline");
                            c1456d.N(builder, z7, "infix");
                            c1456d.N(builder, z4, "operator");
                        } else {
                            z4 = false;
                            if (interfaceC0767u.isInfix()) {
                            }
                            c1456d.N(builder, interfaceC0767u.s(), "tailrec");
                            c1456d.N(builder, interfaceC0767u.isSuspend(), "suspend");
                            c1456d.N(builder, interfaceC0767u.isInline(), "inline");
                            c1456d.N(builder, z7, "infix");
                            c1456d.N(builder, z4, "operator");
                        }
                    } else {
                        c1456d.N(builder, interfaceC0767u.isSuspend(), "suspend");
                    }
                    c1456d.J(interfaceC0767u, builder);
                    if (c1456d.u()) {
                        if (interfaceC0767u.y0()) {
                            builder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                        }
                        if (interfaceC0767u.O()) {
                            builder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                        }
                    }
                }
                builder.append(c1456d.I(FunModule.VIDEO_MODE_FUN));
                builder.append(" ");
                List<Bf.Z> typeParameters = interfaceC0767u.getTypeParameters();
                kotlin.jvm.internal.l.e(typeParameters, "function.typeParameters");
                c1456d.d0(typeParameters, builder, true);
                c1456d.V(interfaceC0767u, builder);
            }
            c1456d.P(interfaceC0767u, builder, true);
            List<d0> listE = interfaceC0767u.e();
            kotlin.jvm.internal.l.e(listE, "function.valueParameters");
            c1456d.h0(listE, interfaceC0767u.j0(), builder);
            c1456d.W(interfaceC0767u, builder);
            AbstractC3250C returnType = interfaceC0767u.getReturnType();
            C1462j c1462j2 = c1461i.f11908l;
            InterfaceC3339k<?>[] interfaceC3339kArr2 = C1461i.f11878W;
            if (!((Boolean) c1462j2.getValue(c1461i, interfaceC3339kArr2[10])).booleanValue()) {
                if (((Boolean) c1461i.f11907k.getValue(c1461i, interfaceC3339kArr2[9])).booleanValue() || returnType == null) {
                    builder.append(": ");
                    builder.append(returnType == null ? "[NULL]" : c1456d.Y(returnType));
                } else {
                    C1199f c1199f = yf.j.e;
                    if (!yf.j.D(returnType, m.a.d)) {
                    }
                }
            }
            List<Bf.Z> typeParameters2 = interfaceC0767u.getTypeParameters();
            kotlin.jvm.internal.l.e(typeParameters2, "function.typeParameters");
            c1456d.j0(typeParameters2, builder);
        }

        @Override // Bf.InterfaceC0760m
        public final Object g(N descriptor, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(descriptor, "descriptor");
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d.n(C1456d.this, descriptor, builder);
            return s.f9920a;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [Bf.u, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Bf.InterfaceC0760m
        public final /* bridge */ /* synthetic */ s h(InterfaceC0767u interfaceC0767u, StringBuilder sb2) {
            f(interfaceC0767u, sb2);
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object i(AbstractC0801d abstractC0801d, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            builder.append(abstractC0801d.getName());
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object j(AbstractC0803f abstractC0803f, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            c1456d.y(builder, abstractC0803f, null);
            AbstractC0763p abstractC0763p = abstractC0803f.e;
            kotlin.jvm.internal.l.e(abstractC0763p, "typeAlias.visibility");
            c1456d.i0(abstractC0763p, builder);
            c1456d.K(abstractC0803f, builder);
            builder.append(c1456d.I("typealias"));
            builder.append(" ");
            c1456d.P(abstractC0803f, builder, true);
            c1456d.d0(abstractC0803f.n(), builder, false);
            c1456d.A(abstractC0803f, builder);
            builder.append(" = ");
            builder.append(c1456d.Y(((pg.p) abstractC0803f).u0()));
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object k(O o10, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            o(o10, builder, "getter");
            return s.f9920a;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
        @Override // Bf.InterfaceC0760m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object l(C0809l c0809l, Object obj) {
            boolean z4;
            InterfaceC0751d interfaceC0751dU;
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            c1456d.y(builder, c0809l, null);
            C1461i c1461i = c1456d.d;
            c1461i.getClass();
            InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
            if (((Boolean) c1461i.f11911o.getValue(c1461i, interfaceC3339kArr[13])).booleanValue() || c0809l.E().f() != A.b) {
                r visibility = c0809l.getVisibility();
                kotlin.jvm.internal.l.e(visibility, "constructor.visibility");
                z4 = c1456d.i0(visibility, builder);
            }
            c1456d.J(c0809l, builder);
            boolean zBooleanValue = ((Boolean) c1461i.f11892O.getValue(c1461i, interfaceC3339kArr[39])).booleanValue();
            boolean z7 = c0809l.f2355c0;
            boolean z10 = zBooleanValue || !z7 || z4;
            if (z10) {
                builder.append(c1456d.I(JamXmlElements.CONSTRUCTOR));
            }
            InterfaceC0752e interfaceC0752eM0 = c0809l.d();
            kotlin.jvm.internal.l.e(interfaceC0752eM0, "constructor.containingDeclaration");
            if (((Boolean) c1461i.f11922z.getValue(c1461i, interfaceC3339kArr[24])).booleanValue()) {
                if (z10) {
                    builder.append(" ");
                }
                c1456d.P(interfaceC0752eM0, builder, true);
                c1456d.d0(c0809l.getTypeParameters(), builder, false);
            }
            List<d0> listE = c0809l.e();
            kotlin.jvm.internal.l.e(listE, "constructor.valueParameters");
            c1456d.h0(listE, c0809l.j0(), builder);
            if (((Boolean) c1461i.f11913q.getValue(c1461i, interfaceC3339kArr[15])).booleanValue() && !z7 && (interfaceC0751dU = interfaceC0752eM0.u()) != null) {
                List<d0> listE2 = interfaceC0751dU.e();
                kotlin.jvm.internal.l.e(listE2, "primaryConstructor.valueParameters");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listE2) {
                    d0 d0Var = (d0) obj2;
                    if (!d0Var.M() && d0Var.v0() == null) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    builder.append(" : ");
                    builder.append(c1456d.I("this"));
                    builder.append(u.a0(arrayList, ", ", "(", ")", C1458f.f11862a, 24));
                }
            }
            if (((Boolean) c1461i.f11922z.getValue(c1461i, C1461i.f11878W[24])).booleanValue()) {
                c1456d.j0(c0809l.getTypeParameters(), builder);
            }
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object m(C c6, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            c1456d.T(c6.d, "package", builder);
            if (c1456d.d.n()) {
                builder.append(" in context of ");
                c1456d.P(c6.f2249c, builder, false);
            }
            return s.f9920a;
        }

        @Override // Bf.InterfaceC0760m
        public final Object n(I i10, Object obj) {
            StringBuilder builder = (StringBuilder) obj;
            kotlin.jvm.internal.l.f(builder, "builder");
            C1456d.this.P(i10, builder, true);
            return s.f9920a;
        }

        public final void o(L l8, StringBuilder sb2, String str) {
            C1456d c1456d = C1456d.this;
            C1461i c1461i = c1456d.d;
            int iOrdinal = ((EnumC1467o) c1461i.f11885G.getValue(c1461i, C1461i.f11878W[31])).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    return;
                }
                f(l8, sb2);
            } else {
                c1456d.K(l8, sb2);
                sb2.append(str.concat(" for "));
                M mD0 = l8.d0();
                kotlin.jvm.internal.l.e(mD0, "descriptor.correspondingProperty");
                C1456d.n(c1456d, mD0, sb2);
            }
        }
    }

    /* JADX INFO: renamed from: cg.d$b */
    public static final class b extends Lambda implements InterfaceC2906a<C1456d> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C1456d invoke() throws IllegalAccessException {
            C1457e changeOptions = C1457e.f11861a;
            C1456d c1456d = C1456d.this;
            c1456d.getClass();
            kotlin.jvm.internal.l.f(changeOptions, "changeOptions");
            C1461i c1461i = c1456d.d;
            c1461i.getClass();
            C1461i c1461i2 = new C1461i();
            Field[] declaredFields = C1461i.class.getDeclaredFields();
            kotlin.jvm.internal.l.e(declaredFields, "this::class.java.declaredFields");
            for (Field field : declaredFields) {
                if ((field.getModifiers() & 8) == 0) {
                    field.setAccessible(true);
                    Object obj = field.get(c1461i);
                    AbstractC3110a abstractC3110a = obj instanceof AbstractC3110a ? (AbstractC3110a) obj : null;
                    if (abstractC3110a != null) {
                        String name = field.getName();
                        kotlin.jvm.internal.l.e(name, "field.name");
                        Cg.m.P(name, "is", false);
                        InterfaceC3332d interfaceC3332dB = D.f23411a.b(C1461i.class);
                        String name2 = field.getName();
                        StringBuilder sb2 = new StringBuilder("get");
                        String name3 = field.getName();
                        kotlin.jvm.internal.l.e(name3, "field.name");
                        if (name3.length() > 0) {
                            char upperCase = Character.toUpperCase(name3.charAt(0));
                            String strSubstring = name3.substring(1);
                            kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                            name3 = upperCase + strSubstring;
                        }
                        sb2.append(name3);
                        new v(interfaceC3332dB, name2, sb2.toString());
                        field.set(c1461i2, new C1462j(abstractC3110a.f27258a, c1461i2));
                    }
                }
            }
            changeOptions.invoke(c1461i2);
            c1461i2.f11900a = true;
            return new C1456d(c1461i2);
        }
    }

    /* JADX INFO: renamed from: cg.d$c */
    public static final class c extends Lambda implements lf.l<AbstractC2610g<?>, CharSequence> {
        public c() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final CharSequence invoke(AbstractC2610g<?> abstractC2610g) {
            AbstractC2610g<?> it = abstractC2610g;
            kotlin.jvm.internal.l.f(it, "it");
            return C1456d.this.B(it);
        }
    }

    /* JADX INFO: renamed from: cg.d$d, reason: collision with other inner class name */
    public static final class C0200d extends Lambda implements lf.l<AbstractC3250C, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0200d f11860a = new C0200d(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // lf.l
        public final Object invoke(AbstractC3250C abstractC3250C) {
            AbstractC3250C it = abstractC3250C;
            kotlin.jvm.internal.l.f(it, "it");
            if (!(it instanceof S)) {
                return it;
            }
            return null;
        }
    }

    public C1456d(C1461i c1461i) {
        this.d = c1461i;
    }

    public static void X(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean k0(AbstractC3250C abstractC3250C) {
        if (yf.f.h(abstractC3250C)) {
            List<f0> listB0 = abstractC3250C.B0();
            if (!(listB0 instanceof Collection) || !listB0.isEmpty()) {
                Iterator<T> it = listB0.iterator();
                while (it.hasNext()) {
                    if (((f0) it.next()).a()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void n(C1456d c1456d, M m4, StringBuilder sb2) {
        if (!c1456d.r()) {
            C1461i c1461i = c1456d.d;
            C1462j c1462j = c1461i.f11903g;
            InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
            if (!((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[5])).booleanValue()) {
                if (c1456d.q().contains(EnumC1459g.ANNOTATIONS)) {
                    c1456d.y(sb2, m4, null);
                    C0817u c0817uK = m4.K();
                    if (c0817uK != null) {
                        c1456d.y(sb2, c0817uK, Cf.e.FIELD);
                    }
                    C0817u c0817uY = m4.y();
                    if (c0817uY != null) {
                        c1456d.y(sb2, c0817uY, Cf.e.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((EnumC1467o) c1461i.f11885G.getValue(c1461i, interfaceC3339kArr[31])) == EnumC1467o.b) {
                        O getter = m4.getGetter();
                        if (getter != null) {
                            c1456d.y(sb2, getter, Cf.e.PROPERTY_GETTER);
                        }
                        Bf.O setter = m4.getSetter();
                        if (setter != null) {
                            c1456d.y(sb2, setter, Cf.e.PROPERTY_SETTER);
                            List<d0> listE = setter.e();
                            kotlin.jvm.internal.l.e(listE, "setter.valueParameters");
                            d0 it = (d0) u.j0(listE);
                            kotlin.jvm.internal.l.e(it, "it");
                            c1456d.y(sb2, it, Cf.e.SETTER_PARAMETER);
                        }
                    }
                }
                List<P> listW0 = m4.w0();
                kotlin.jvm.internal.l.e(listW0, "property.contextReceiverParameters");
                c1456d.C(listW0, sb2);
                r visibility = m4.getVisibility();
                kotlin.jvm.internal.l.e(visibility, "property.visibility");
                c1456d.i0(visibility, sb2);
                c1456d.N(sb2, c1456d.q().contains(EnumC1459g.CONST) && m4.isConst(), "const");
                c1456d.K(m4, sb2);
                c1456d.M(m4, sb2);
                c1456d.S(m4, sb2);
                c1456d.N(sb2, c1456d.q().contains(EnumC1459g.LATEINIT) && m4.x0(), "lateinit");
                c1456d.J(m4, sb2);
            }
            c1456d.f0(m4, sb2, false);
            List<Bf.Z> typeParameters = m4.getTypeParameters();
            kotlin.jvm.internal.l.e(typeParameters, "property.typeParameters");
            c1456d.d0(typeParameters, sb2, true);
            c1456d.V(m4, sb2);
        }
        c1456d.P(m4, sb2, true);
        sb2.append(": ");
        AbstractC3250C type = m4.getType();
        kotlin.jvm.internal.l.e(type, "property.type");
        sb2.append(c1456d.Y(type));
        c1456d.W(m4, sb2);
        c1456d.H(m4, sb2);
        List<Bf.Z> typeParameters2 = m4.getTypeParameters();
        kotlin.jvm.internal.l.e(typeParameters2, "property.typeParameters");
        c1456d.j0(typeParameters2, sb2);
    }

    public static A v(InterfaceC0772z interfaceC0772z) {
        boolean z4 = interfaceC0772z instanceof InterfaceC0752e;
        A a10 = A.d;
        EnumC0753f enumC0753f = EnumC0753f.b;
        A a11 = A.f1182a;
        if (z4) {
            return ((InterfaceC0752e) interfaceC0772z).getKind() == enumC0753f ? a10 : a11;
        }
        InterfaceC0758k interfaceC0758kD = interfaceC0772z.d();
        InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
        if (interfaceC0752e == null || !(interfaceC0772z instanceof InterfaceC0749b)) {
            return a11;
        }
        InterfaceC0749b interfaceC0749b = (InterfaceC0749b) interfaceC0772z;
        Collection<? extends InterfaceC0749b> collectionK = interfaceC0749b.k();
        kotlin.jvm.internal.l.e(collectionK, "this.overriddenDescriptors");
        boolean zIsEmpty = collectionK.isEmpty();
        A a12 = A.f1183c;
        return (zIsEmpty || interfaceC0752e.f() == a11) ? (interfaceC0752e.getKind() != enumC0753f || kotlin.jvm.internal.l.a(interfaceC0749b.getVisibility(), C0764q.f1228a)) ? a11 : interfaceC0749b.f() == a10 ? a10 : a12 : a12;
    }

    public final void A(InterfaceC0756i interfaceC0756i, StringBuilder sb2) {
        List<Bf.Z> listN = interfaceC0756i.n();
        kotlin.jvm.internal.l.e(listN, "classifier.declaredTypeParameters");
        List<Bf.Z> parameters = interfaceC0756i.i().getParameters();
        kotlin.jvm.internal.l.e(parameters, "classifier.typeConstructor.parameters");
        if (u() && interfaceC0756i.q() && parameters.size() > listN.size()) {
            sb2.append(" /*captured type parameters: ");
            c0(parameters.subList(listN.size(), parameters.size()), sb2);
            sb2.append("*/");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public final String B(AbstractC2610g<?> abstractC2610g) {
        if (abstractC2610g instanceof C2605b) {
            return u.a0((Iterable) ((C2605b) abstractC2610g).f22162a, ", ", "{", "}", new c(), 24);
        }
        if (abstractC2610g instanceof C2604a) {
            return Cg.p.d0(x((Cf.c) ((C2604a) abstractC2610g).f22162a, null), "@");
        }
        if (!(abstractC2610g instanceof fg.r)) {
            return abstractC2610g.toString();
        }
        r.a aVar = (r.a) ((fg.r) abstractC2610g).f22162a;
        if (aVar instanceof r.a.C0303a) {
            return ((r.a.C0303a) aVar).f22169a + "::class";
        }
        if (!(aVar instanceof r.a.b)) {
            throw new We.h();
        }
        r.a.b bVar = (r.a.b) aVar;
        String strB = bVar.f22170a.f22161a.b().b();
        int i10 = bVar.f22170a.b;
        for (int i11 = 0; i11 < i10; i11++) {
            strB = C0542c0.h('>', "kotlin.Array<", strB);
        }
        return androidx.concurrent.futures.a.g(strB, "::class");
    }

    public final void C(List<? extends P> list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        int i10 = 0;
        for (P p10 : list) {
            int i11 = i10 + 1;
            y(sb2, p10, Cf.e.RECEIVER);
            AbstractC3250C type = p10.getType();
            kotlin.jvm.internal.l.e(type, "contextReceiver.type");
            sb2.append(G(type));
            if (i10 == Xe.m.z(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i10 = i11;
        }
    }

    public final void D(StringBuilder sb2, J j10) {
        y(sb2, j10, null);
        C3270q c3270q = j10 instanceof C3270q ? (C3270q) j10 : null;
        J j11 = c3270q != null ? c3270q.b : null;
        if (Eg.J.f(j10)) {
            boolean z4 = j10 instanceof C3390f;
            boolean z7 = z4 && ((C3390f) j10).d.b;
            C1461i c1461i = this.d;
            if (z7 && ((Boolean) c1461i.f11897T.getValue(c1461i, C1461i.f11878W[45])).booleanValue()) {
                C3393i c3393i = C3393i.f28580a;
                if (z4) {
                    boolean z10 = ((C3390f) j10).d.b;
                }
                a0 a0VarD0 = j10.D0();
                kotlin.jvm.internal.l.d(a0VarD0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(E(((C3391g) a0VarD0).b[0]));
            } else {
                if (!z4 || ((Boolean) c1461i.f11899V.getValue(c1461i, C1461i.f11878W[47])).booleanValue()) {
                    sb2.append(j10.D0().toString());
                } else {
                    sb2.append(((C3390f) j10).f28548h);
                }
                sb2.append(Z(j10.B0()));
            }
        } else {
            if (j10 instanceof S) {
                throw null;
            }
            if (j11 instanceof S) {
                ((S) j11).getClass();
                throw null;
            }
            a0 a0VarD02 = j10.D0();
            InterfaceC0755h interfaceC0755hC = j10.D0().c();
            Bf.K kA = Bf.a0.a(j10, interfaceC0755hC instanceof InterfaceC0756i ? (InterfaceC0756i) interfaceC0755hC : null, 0);
            if (kA == null) {
                sb2.append(a0(a0VarD02));
                sb2.append(Z(j10.B0()));
            } else {
                U(sb2, kA);
            }
        }
        if (j10.E0()) {
            sb2.append("?");
        }
        if (j10 instanceof C3270q) {
            sb2.append(" & Any");
        }
    }

    public final String E(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal == 1) {
            return Q.e("<font color=red><b>", str, "</b></font>");
        }
        throw new We.h();
    }

    public final String F(String lowerRendered, String upperRendered, yf.j jVar) {
        kotlin.jvm.internal.l.f(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.l.f(upperRendered, "upperRendered");
        if (B.p(lowerRendered, upperRendered)) {
            return Cg.m.P(upperRendered, "(", false) ? Q.e("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        String strL0 = Cg.p.l0(p().a(jVar.i(m.a.f30457B), this), "Collection");
        String strK = B.k(lowerRendered, strL0.concat("Mutable"), upperRendered, strL0, strL0.concat("(Mutable)"));
        if (strK != null) {
            return strK;
        }
        String strK2 = B.k(lowerRendered, strL0.concat("MutableMap.MutableEntry"), upperRendered, strL0.concat("Map.Entry"), strL0.concat("(Mutable)Map.(Mutable)Entry"));
        if (strK2 != null) {
            return strK2;
        }
        String strL02 = Cg.p.l0(p().a(jVar.j(SoapEncSchemaTypeSystem.SOAP_ARRAY), this), SoapEncSchemaTypeSystem.SOAP_ARRAY);
        String strK3 = B.k(lowerRendered, strL02.concat(o("Array<")), upperRendered, strL02.concat(o("Array<out ")), strL02.concat(o("Array<(out) ")));
        if (strK3 != null) {
            return strK3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String G(AbstractC3250C abstractC3250C) {
        String strY = Y(abstractC3250C);
        return ((!k0(abstractC3250C) || o0.f(abstractC3250C)) && !(abstractC3250C instanceof C3270q)) ? strY : C0542c0.h(')', "(", strY);
    }

    public final void H(e0 e0Var, StringBuilder sb2) {
        AbstractC2610g<?> abstractC2610gQ0;
        C1461i c1461i = this.d;
        if (!((Boolean) c1461i.f11917u.getValue(c1461i, C1461i.f11878W[19])).booleanValue() || (abstractC2610gQ0 = e0Var.q0()) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(B(abstractC2610gQ0)));
    }

    public final String I(String str) {
        int iOrdinal = s().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal != 1) {
            throw new We.h();
        }
        C1461i c1461i = this.d;
        return ((Boolean) c1461i.f11898U.getValue(c1461i, C1461i.f11878W[46])).booleanValue() ? str : Q.e("<b>", str, "</b>");
    }

    public final void J(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        if (q().contains(EnumC1459g.MEMBER_KIND) && u() && interfaceC0749b.getKind() != InterfaceC0749b.a.f1208a) {
            sb2.append("/*");
            sb2.append(Hg.g.H(interfaceC0749b.getKind().name()));
            sb2.append("*/ ");
        }
    }

    public final void K(InterfaceC0772z interfaceC0772z, StringBuilder sb2) {
        N(sb2, interfaceC0772z.isExternal(), "external");
        boolean z4 = false;
        N(sb2, q().contains(EnumC1459g.EXPECT) && interfaceC0772z.m0(), "expect");
        if (q().contains(EnumC1459g.ACTUAL) && interfaceC0772z.e0()) {
            z4 = true;
        }
        N(sb2, z4, "actual");
    }

    public final void L(A a10, StringBuilder sb2, A a11) {
        C1461i c1461i = this.d;
        if (((Boolean) c1461i.f11912p.getValue(c1461i, C1461i.f11878W[14])).booleanValue() || a10 != a11) {
            N(sb2, q().contains(EnumC1459g.MODALITY), Hg.g.H(a10.name()));
        }
    }

    public final void M(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        if (dg.i.s(interfaceC0749b) && interfaceC0749b.f() == A.f1182a) {
            return;
        }
        C1461i c1461i = this.d;
        if (((EnumC1465m) c1461i.f11879A.getValue(c1461i, C1461i.f11878W[25])) == EnumC1465m.f11927a && interfaceC0749b.f() == A.f1183c && !interfaceC0749b.k().isEmpty()) {
            return;
        }
        A aF = interfaceC0749b.f();
        kotlin.jvm.internal.l.e(aF, "callable.modality");
        L(aF, sb2, v(interfaceC0749b));
    }

    public final void N(StringBuilder sb2, boolean z4, String str) {
        if (z4) {
            sb2.append(I(str));
            sb2.append(" ");
        }
    }

    public final String O(C1199f c1199f, boolean z4) {
        String strO = o(B.i(c1199f));
        C1461i c1461i = this.d;
        return (((Boolean) c1461i.f11898U.getValue(c1461i, C1461i.f11878W[46])).booleanValue() && s() == EnumC1468p.b && z4) ? Q.e("<b>", strO, "</b>") : strO;
    }

    public final void P(InterfaceC0758k interfaceC0758k, StringBuilder sb2, boolean z4) {
        C1199f name = interfaceC0758k.getName();
        kotlin.jvm.internal.l.e(name, "descriptor.name");
        sb2.append(O(name, z4));
    }

    public final void Q(StringBuilder sb2, AbstractC3250C abstractC3250C) {
        q0 q0VarG0 = abstractC3250C.G0();
        C3254a c3254a = q0VarG0 instanceof C3254a ? (C3254a) q0VarG0 : null;
        if (c3254a == null) {
            R(sb2, abstractC3250C);
            return;
        }
        C1461i c1461i = this.d;
        C1462j c1462j = c1461i.f11894Q;
        InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
        boolean zBooleanValue = ((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[41])).booleanValue();
        J j10 = c3254a.b;
        if (zBooleanValue) {
            R(sb2, j10);
            return;
        }
        R(sb2, c3254a.f28001c);
        if (((Boolean) c1461i.f11893P.getValue(c1461i, interfaceC3339kArr[40])).booleanValue()) {
            EnumC1468p enumC1468pS = s();
            EnumC1468p.a aVar = EnumC1468p.b;
            if (enumC1468pS == aVar) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* = ");
            R(sb2, j10);
            sb2.append(" */");
            if (s() == aVar) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void R(StringBuilder sb2, AbstractC3250C abstractC3250C) {
        C1199f c1199fC;
        String strO;
        boolean z4 = abstractC3250C instanceof r0;
        C1461i c1461i = this.d;
        if (z4 && c1461i.n() && !((r0) abstractC3250C).I0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        q0 q0VarG0 = abstractC3250C.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            sb2.append(((AbstractC3275w) q0VarG0).L0(this, this));
            return;
        }
        if (q0VarG0 instanceof J) {
            J j10 = (J) q0VarG0;
            if (j10.equals(o0.b) || j10.D0() == o0.f28029a.b) {
                sb2.append("???");
                return;
            }
            a0 a0VarD0 = j10.D0();
            if ((a0VarD0 instanceof C3391g) && ((C3391g) a0VarD0).f28549a == EnumC3392h.UNINFERRED_TYPE_VARIABLE) {
                if (!((Boolean) c1461i.f11916t.getValue(c1461i, C1461i.f11878W[18])).booleanValue()) {
                    sb2.append("???");
                    return;
                }
                a0 a0VarD02 = j10.D0();
                kotlin.jvm.internal.l.d(a0VarD02, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(E(((C3391g) a0VarD02).b[0]));
                return;
            }
            if (Eg.J.f(j10)) {
                D(sb2, j10);
                return;
            }
            if (!k0(j10)) {
                D(sb2, j10);
                return;
            }
            int length = sb2.length();
            ((C1456d) this.e.getValue()).y(sb2, j10, null);
            boolean z7 = sb2.length() != length;
            AbstractC3250C abstractC3250CF = yf.f.f(j10);
            List<AbstractC3250C> listD = yf.f.d(j10);
            if (!listD.isEmpty()) {
                sb2.append("context(");
                Iterator<AbstractC3250C> it = listD.subList(0, Xe.m.z(listD)).iterator();
                while (it.hasNext()) {
                    Q(sb2, it.next());
                    sb2.append(", ");
                }
                Q(sb2, (AbstractC3250C) u.c0(listD));
                sb2.append(") ");
            }
            boolean zI = yf.f.i(j10);
            boolean zE0 = j10.E0();
            boolean z10 = zE0 || (z7 && abstractC3250CF != null);
            if (z10) {
                if (zI) {
                    sb2.insert(length, '(');
                } else {
                    if (z7) {
                        C0671c2.r(q.p0(sb2));
                        if (sb2.charAt(Cg.p.T(sb2) - 1) != ')') {
                            sb2.insert(Cg.p.T(sb2), "()");
                        }
                    }
                    sb2.append("(");
                }
            }
            N(sb2, zI, "suspend");
            if (abstractC3250CF != null) {
                boolean z11 = (k0(abstractC3250CF) && !abstractC3250CF.E0()) || yf.f.i(abstractC3250CF) || !abstractC3250CF.getAnnotations().isEmpty() || (abstractC3250CF instanceof C3270q);
                if (z11) {
                    sb2.append("(");
                }
                Q(sb2, abstractC3250CF);
                if (z11) {
                    sb2.append(")");
                }
                sb2.append(".");
            }
            sb2.append("(");
            if (!yf.f.h(j10) || j10.getAnnotations().a(m.a.f30496p) == null || j10.B0().size() > 1) {
                int i10 = 0;
                for (f0 f0Var : yf.f.g(j10)) {
                    int i11 = i10 + 1;
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    if (((Boolean) c1461i.f11896S.getValue(c1461i, C1461i.f11878W[43])).booleanValue()) {
                        AbstractC3250C type = f0Var.getType();
                        kotlin.jvm.internal.l.e(type, "typeProjection.type");
                        c1199fC = yf.f.c(type);
                    } else {
                        c1199fC = null;
                    }
                    if (c1199fC != null) {
                        sb2.append(O(c1199fC, false));
                        sb2.append(": ");
                    }
                    sb2.append(e0(f0Var));
                    i10 = i11;
                }
            } else {
                sb2.append("???");
            }
            sb2.append(") ");
            int iOrdinal = s().ordinal();
            if (iOrdinal == 0) {
                strO = o("->");
            } else {
                if (iOrdinal != 1) {
                    throw new We.h();
                }
                strO = "&rarr;";
            }
            sb2.append(strO);
            sb2.append(" ");
            yf.f.h(j10);
            AbstractC3250C type2 = ((f0) u.c0(j10.B0())).getType();
            kotlin.jvm.internal.l.e(type2, "arguments.last().type");
            Q(sb2, type2);
            if (z10) {
                sb2.append(")");
            }
            if (zE0) {
                sb2.append("?");
            }
        }
    }

    public final void S(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        if (q().contains(EnumC1459g.OVERRIDE) && !interfaceC0749b.k().isEmpty()) {
            C1461i c1461i = this.d;
            if (((EnumC1465m) c1461i.f11879A.getValue(c1461i, C1461i.f11878W[25])) != EnumC1465m.b) {
                N(sb2, true, "override");
                if (u()) {
                    sb2.append("/*");
                    sb2.append(interfaceC0749b.k().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void T(C1196c c1196c, String str, StringBuilder sb2) {
        sb2.append(I(str));
        C1197d c1197dI = c1196c.i();
        kotlin.jvm.internal.l.e(c1197dI, "fqName.toUnsafe()");
        String strO = o(B.j(c1197dI.e()));
        if (strO.length() > 0) {
            sb2.append(" ");
            sb2.append(strO);
        }
    }

    public final void U(StringBuilder sb2, Bf.K k10) {
        Bf.K k11 = k10.f1197c;
        InterfaceC0756i interfaceC0756i = k10.f1196a;
        if (k11 != null) {
            U(sb2, k11);
            sb2.append(NameUtil.PERIOD);
            C1199f name = interfaceC0756i.getName();
            kotlin.jvm.internal.l.e(name, "possiblyInnerType.classifierDescriptor.name");
            sb2.append(O(name, false));
        } else {
            a0 a0VarI = interfaceC0756i.i();
            kotlin.jvm.internal.l.e(a0VarI, "possiblyInnerType.classi…escriptor.typeConstructor");
            sb2.append(a0(a0VarI));
        }
        sb2.append(Z(k10.b));
    }

    public final void V(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        P pB0 = interfaceC0749b.b0();
        if (pB0 != null) {
            y(sb2, pB0, Cf.e.RECEIVER);
            AbstractC3250C type = pB0.getType();
            kotlin.jvm.internal.l.e(type, "receiver.type");
            sb2.append(G(type));
            sb2.append(".");
        }
    }

    public final void W(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        P pB0;
        C1461i c1461i = this.d;
        if (((Boolean) c1461i.f11883E.getValue(c1461i, C1461i.f11878W[29])).booleanValue() && (pB0 = interfaceC0749b.b0()) != null) {
            sb2.append(" on ");
            AbstractC3250C type = pB0.getType();
            kotlin.jvm.internal.l.e(type, "receiver.type");
            sb2.append(Y(type));
        }
    }

    public final String Y(AbstractC3250C type) {
        kotlin.jvm.internal.l.f(type, "type");
        StringBuilder sb2 = new StringBuilder();
        C1461i c1461i = this.d;
        Q(sb2, (AbstractC3250C) ((lf.l) c1461i.f11920x.getValue(c1461i, C1461i.f11878W[22])).invoke(type));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String Z(List<? extends f0> typeArguments) {
        kotlin.jvm.internal.l.f(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        u.Y(typeArguments, sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new Of.i(this, 1));
        sb2.append(o(">"));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // cg.InterfaceC1460h
    public final void a(InterfaceC1454b interfaceC1454b) {
        this.d.a(interfaceC1454b);
    }

    public final String a0(a0 typeConstructor) {
        kotlin.jvm.internal.l.f(typeConstructor, "typeConstructor");
        InterfaceC0755h klass = typeConstructor.c();
        if (klass instanceof Bf.Z ? true : klass instanceof InterfaceC0752e ? true : klass instanceof Y) {
            kotlin.jvm.internal.l.f(klass, "klass");
            return C3393i.f(klass) ? klass.i().toString() : p().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C3248A ? ((C3248A) typeConstructor).f(C0200d.f11860a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // cg.InterfaceC1460h
    public final Set<C1196c> b() {
        return this.d.b();
    }

    public final void b0(Bf.Z z4, StringBuilder sb2, boolean z7) {
        String str;
        if (z7) {
            sb2.append(o("<"));
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(z4.getIndex());
            sb2.append("*/ ");
        }
        N(sb2, z4.p(), "reified");
        int iR = z4.r();
        if (iR == 1) {
            str = "";
        } else if (iR == 2) {
            str = "in";
        } else {
            if (iR != 3) {
                throw null;
            }
            str = "out";
        }
        boolean z10 = true;
        N(sb2, str.length() > 0, str);
        y(sb2, z4, null);
        P(z4, sb2, z7);
        int size = z4.getUpperBounds().size();
        if ((size > 1 && !z7) || size == 1) {
            AbstractC3250C next = z4.getUpperBounds().iterator().next();
            if (next == null) {
                yf.j.a(141);
                throw null;
            }
            if (!yf.j.x(next) || !next.E0()) {
                sb2.append(" : ");
                sb2.append(Y(next));
            }
        } else if (z7) {
            for (AbstractC3250C abstractC3250C : z4.getUpperBounds()) {
                if (abstractC3250C == null) {
                    yf.j.a(141);
                    throw null;
                }
                if (!yf.j.x(abstractC3250C) || !abstractC3250C.E0()) {
                    if (z10) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(Y(abstractC3250C));
                    z10 = false;
                }
            }
        }
        if (z7) {
            sb2.append(o(">"));
        }
    }

    @Override // cg.InterfaceC1460h
    public final void c() {
        this.d.c();
    }

    public final void c0(List list, StringBuilder sb2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b0((Bf.Z) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // cg.InterfaceC1460h
    public final void d(Set<? extends EnumC1459g> set) {
        kotlin.jvm.internal.l.f(set, "<set-?>");
        this.d.d(set);
    }

    public final void d0(List<? extends Bf.Z> list, StringBuilder sb2, boolean z4) {
        C1461i c1461i = this.d;
        if (((Boolean) c1461i.f11918v.getValue(c1461i, C1461i.f11878W[20])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        c0(list, sb2);
        sb2.append(o(">"));
        if (z4) {
            sb2.append(" ");
        }
    }

    @Override // cg.InterfaceC1460h
    public final void e(EnumC1466n enumC1466n) {
        this.d.e(enumC1466n);
    }

    public final String e0(f0 typeProjection) {
        kotlin.jvm.internal.l.f(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        u.Y(Bg.l.q(typeProjection), sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : new Of.i(this, 1));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // cg.InterfaceC1460h
    public final void f(LinkedHashSet linkedHashSet) {
        this.d.f(linkedHashSet);
    }

    public final void f0(e0 e0Var, StringBuilder sb2, boolean z4) {
        if (z4 || !(e0Var instanceof d0)) {
            sb2.append(I(e0Var.w() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // cg.InterfaceC1460h
    public final void g() {
        this.d.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0(d0 d0Var, boolean z4, StringBuilder sb2, boolean z7) {
        boolean z10;
        if (z7) {
            sb2.append(I("value-parameter"));
            sb2.append(" ");
        }
        if (u()) {
            sb2.append("/*");
            sb2.append(d0Var.getIndex());
            sb2.append("*/ ");
        }
        y(sb2, d0Var, null);
        N(sb2, d0Var.s0(), "crossinline");
        N(sb2, d0Var.r0(), "noinline");
        C1461i c1461i = this.d;
        C1462j c1462j = c1461i.f11914r;
        InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
        boolean z11 = false;
        if (((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[16])).booleanValue()) {
            InterfaceC0748a interfaceC0748aD = d0Var.d();
            InterfaceC0751d interfaceC0751d = interfaceC0748aD instanceof InterfaceC0751d ? (InterfaceC0751d) interfaceC0748aD : null;
            z10 = interfaceC0751d != null && interfaceC0751d.h0();
        }
        if (z10) {
            N(sb2, ((Boolean) c1461i.f11915s.getValue(c1461i, interfaceC3339kArr[17])).booleanValue(), "actual");
        }
        AbstractC3250C type = d0Var.getType();
        kotlin.jvm.internal.l.e(type, "variable.type");
        AbstractC3250C abstractC3250CV0 = d0Var.v0();
        AbstractC3250C abstractC3250C = abstractC3250CV0 == null ? type : abstractC3250CV0;
        N(sb2, abstractC3250CV0 != null, "vararg");
        if (z10 || (z7 && !r())) {
            f0(d0Var, sb2, z10);
        }
        if (z4) {
            P(d0Var, sb2, z7);
            sb2.append(": ");
        }
        sb2.append(Y(abstractC3250C));
        H(d0Var, sb2);
        if (u() && abstractC3250CV0 != null) {
            sb2.append(" /*");
            sb2.append(Y(type));
            sb2.append("*/");
        }
        if (((lf.l) c1461i.f11921y.getValue(c1461i, interfaceC3339kArr[23])) != null) {
            if (c1461i.n() ? d0Var.M() : C2718b.a(d0Var)) {
                z11 = true;
            }
        }
        if (z11) {
            StringBuilder sb3 = new StringBuilder(" = ");
            lf.l lVar = (lf.l) c1461i.f11921y.getValue(c1461i, interfaceC3339kArr[23]);
            kotlin.jvm.internal.l.c(lVar);
            sb3.append((String) lVar.invoke(d0Var));
            sb2.append(sb3.toString());
        }
    }

    @Override // cg.InterfaceC1460h
    public final void h() {
        this.d.h();
    }

    public final void h0(Collection<? extends d0> collection, boolean z4, StringBuilder sb2) {
        C1461i c1461i = this.d;
        int iOrdinal = ((EnumC1466n) c1461i.f11882D.getValue(c1461i, C1461i.f11878W[28])).ordinal();
        boolean z7 = true;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new We.h();
                }
            } else if (z4) {
            }
            z7 = false;
        }
        int size = collection.size();
        t().a(sb2);
        int i10 = 0;
        for (d0 d0Var : collection) {
            t().d(d0Var, sb2);
            g0(d0Var, z7, sb2, false);
            t().c(d0Var, i10, size, sb2);
            i10++;
        }
        t().b(sb2);
    }

    @Override // cg.InterfaceC1460h
    public final void i() {
        this.d.i();
    }

    public final boolean i0(Bf.r rVar, StringBuilder sb2) {
        if (!q().contains(EnumC1459g.VISIBILITY)) {
            return false;
        }
        C1461i c1461i = this.d;
        C1462j c1462j = c1461i.f11910n;
        InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
        if (((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[12])).booleanValue()) {
            rVar = rVar.d();
        }
        if (!((Boolean) c1461i.f11911o.getValue(c1461i, interfaceC3339kArr[13])).booleanValue() && rVar.equals(C0764q.f1235k)) {
            return false;
        }
        sb2.append(I(rVar.b()));
        sb2.append(" ");
        return true;
    }

    @Override // cg.InterfaceC1460h
    public final void j() {
        this.d.j();
    }

    public final void j0(List<? extends Bf.Z> list, StringBuilder sb2) {
        C1461i c1461i = this.d;
        if (((Boolean) c1461i.f11918v.getValue(c1461i, C1461i.f11878W[20])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (Bf.Z z4 : list) {
            List<AbstractC3250C> upperBounds = z4.getUpperBounds();
            kotlin.jvm.internal.l.e(upperBounds, "typeParameter.upperBounds");
            for (AbstractC3250C it : u.P(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                C1199f name = z4.getName();
                kotlin.jvm.internal.l.e(name, "typeParameter.name");
                sb3.append(O(name, false));
                sb3.append(" : ");
                kotlin.jvm.internal.l.e(it, "it");
                sb3.append(Y(it));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(I("where"));
        sb2.append(" ");
        u.Y(arrayList, sb2, ", ", (124 & 4) != 0 ? "" : null, (124 & 8) != 0 ? "" : null, -1, "...", (124 & 64) != 0 ? null : null);
    }

    @Override // cg.InterfaceC1460h
    public final void k() {
        this.d.k();
    }

    @Override // cg.InterfaceC1460h
    public final void l() {
        this.d.l();
    }

    @Override // cg.InterfaceC1460h
    public final void m() {
        this.d.m();
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final InterfaceC1454b p() {
        C1461i c1461i = this.d;
        return (InterfaceC1454b) c1461i.b.getValue(c1461i, C1461i.f11878W[0]);
    }

    public final Set<EnumC1459g> q() {
        C1461i c1461i = this.d;
        return (Set) c1461i.e.getValue(c1461i, C1461i.f11878W[3]);
    }

    public final boolean r() {
        C1461i c1461i = this.d;
        return ((Boolean) c1461i.f11902f.getValue(c1461i, C1461i.f11878W[4])).booleanValue();
    }

    public final EnumC1468p s() {
        C1461i c1461i = this.d;
        return (EnumC1468p) c1461i.f11881C.getValue(c1461i, C1461i.f11878W[27]);
    }

    public final AbstractC1455c.l t() {
        C1461i c1461i = this.d;
        return (AbstractC1455c.l) c1461i.f11880B.getValue(c1461i, C1461i.f11878W[26]);
    }

    public final boolean u() {
        C1461i c1461i = this.d;
        return ((Boolean) c1461i.f11906j.getValue(c1461i, C1461i.f11878W[8])).booleanValue();
    }

    public final String w(InterfaceC0758k declarationDescriptor) {
        InterfaceC0758k interfaceC0758kD;
        String str;
        kotlin.jvm.internal.l.f(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.n0(new a(), sb2);
        C1461i c1461i = this.d;
        C1462j c1462j = c1461i.f11901c;
        InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
        if (((Boolean) c1462j.getValue(c1461i, interfaceC3339kArr[1])).booleanValue() && !(declarationDescriptor instanceof Bf.E) && !(declarationDescriptor instanceof Bf.I) && (interfaceC0758kD = declarationDescriptor.d()) != null && !(interfaceC0758kD instanceof Bf.B)) {
            sb2.append(" ");
            int iOrdinal = s().ordinal();
            if (iOrdinal == 0) {
                str = "defined in";
            } else {
                if (iOrdinal != 1) {
                    throw new We.h();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            C1197d c1197dG = dg.i.g(interfaceC0758kD);
            kotlin.jvm.internal.l.e(c1197dG, "getFqName(containingDeclaration)");
            sb2.append(c1197dG.f10867a.isEmpty() ? "root package" : o(B.j(c1197dG.e())));
            if (((Boolean) c1461i.d.getValue(c1461i, interfaceC3339kArr[2])).booleanValue() && (interfaceC0758kD instanceof Bf.E) && (declarationDescriptor instanceof InterfaceC0761n)) {
                ((InterfaceC0761n) declarationDescriptor).getSource().getClass();
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String x(Cf.c annotation, Cf.e eVar) {
        InterfaceC0751d interfaceC0751dU;
        List<d0> listE;
        kotlin.jvm.internal.l.f(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.f1734a + NameUtil.COLON);
        }
        AbstractC3250C type = annotation.getType();
        sb2.append(Y(type));
        C1461i c1461i = this.d;
        c1461i.getClass();
        InterfaceC3339k<?>[] interfaceC3339kArr = C1461i.f11878W;
        InterfaceC3339k<?> interfaceC3339k = interfaceC3339kArr[37];
        C1462j c1462j = c1461i.f11890M;
        if (((EnumC1453a) c1462j.getValue(c1461i, interfaceC3339k)).f11840a) {
            Map<C1199f, AbstractC2610g<?>> mapB = annotation.b();
            List list = null;
            InterfaceC0752e interfaceC0752eD = ((Boolean) c1461i.f11886H.getValue(c1461i, interfaceC3339kArr[32])).booleanValue() ? C2718b.d(annotation) : null;
            if (interfaceC0752eD != null && (interfaceC0751dU = interfaceC0752eD.u()) != null && (listE = interfaceC0751dU.e()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listE) {
                    if (((d0) obj).M()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d0) it.next()).getName());
                }
                list = arrayList2;
            }
            if (list == null) {
                list = w.f10168a;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                C1199f it2 = (C1199f) obj2;
                kotlin.jvm.internal.l.e(it2, "it");
                if (!mapB.containsKey(it2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(Xe.m.y(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((C1199f) it3.next()).b() + " = ...");
            }
            Set<Map.Entry<C1199f, AbstractC2610g<?>>> setEntrySet = mapB.entrySet();
            ArrayList arrayList5 = new ArrayList(Xe.m.y(setEntrySet, 10));
            Iterator<T> it4 = setEntrySet.iterator();
            while (it4.hasNext()) {
                Map.Entry entry = (Map.Entry) it4.next();
                C1199f c1199f = (C1199f) entry.getKey();
                AbstractC2610g<?> abstractC2610g = (AbstractC2610g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(c1199f.b());
                sb3.append(" = ");
                sb3.append(!list.contains(c1199f) ? B(abstractC2610g) : "...");
                arrayList5.add(sb3.toString());
            }
            List listM0 = u.m0(u.h0(arrayList4, arrayList5));
            if (((EnumC1453a) c1462j.getValue(c1461i, C1461i.f11878W[37])).b || !listM0.isEmpty()) {
                u.Y(listM0, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : null);
            }
        }
        if (u() && (Eg.J.f(type) || (type.D0().c() instanceof D.b))) {
            sb2.append(" /* annotation class not found */");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void y(StringBuilder sb2, Cf.a aVar, Cf.e eVar) {
        if (q().contains(EnumC1459g.ANNOTATIONS)) {
            boolean z4 = aVar instanceof AbstractC3250C;
            C1461i c1461i = this.d;
            Set<C1196c> setB = z4 ? c1461i.b() : (Set) c1461i.f11888J.getValue(c1461i, C1461i.f11878W[34]);
            lf.l lVar = (lf.l) c1461i.L.getValue(c1461i, C1461i.f11878W[36]);
            for (Cf.c cVar : aVar.getAnnotations()) {
                if (!u.O(setB, cVar.c()) && !kotlin.jvm.internal.l.a(cVar.c(), m.a.f30498r) && (lVar == null || ((Boolean) lVar.invoke(cVar)).booleanValue())) {
                    sb2.append(x(cVar, eVar));
                    if (((Boolean) c1461i.f11887I.getValue(c1461i, C1461i.f11878W[33])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }
}
