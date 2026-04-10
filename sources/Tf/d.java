package Tf;

import A.W;
import Bf.U;
import Tf.a;
import Tf.d.a;
import Tf.t;
import Vf.b;
import Yf.a;
import Zf.d;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import bg.AbstractC1383h;
import bg.C1381f;
import ig.C2776b;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import ng.AbstractC3044E;
import ng.EnumC3052c;
import ng.InterfaceC3056g;
import org.apache.xmlbeans.impl.common.NameUtil;
import qg.c;
import xf.C3636a;
import xf.C3637b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d<A, S extends a<? extends A>> implements InterfaceC3056g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gf.e f8642a;

    public static abstract class a<A> {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8643a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f8644c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("PROPERTY", 0);
            f8643a = bVar;
            b bVar2 = new b("BACKING_FIELD", 1);
            b = bVar2;
            b bVar3 = new b("DELEGATE_FIELD", 2);
            f8644c = bVar3;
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

    public d(Gf.e eVar) {
        this.f8642a = eVar;
    }

    public static /* synthetic */ List m(d dVar, AbstractC3044E abstractC3044E, t tVar, boolean z4, Boolean bool, boolean z7, int i10) {
        boolean z10 = (i10 & 4) != 0 ? false : z4;
        if ((i10 & 16) != 0) {
            bool = null;
        }
        return dVar.l(abstractC3044E, tVar, z10, false, bool, (i10 & 32) != 0 ? false : z7);
    }

    public static t n(AbstractC1383h.c proto, Xf.c nameResolver, Xf.g typeTable, EnumC3052c enumC3052c, boolean z4) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        if (proto instanceof Vf.c) {
            C1381f c1381f = Zf.h.f10616a;
            d.b bVarA = Zf.h.a((Vf.c) proto, nameResolver, typeTable);
            if (bVarA == null) {
                return null;
            }
            return t.a.a(bVarA);
        }
        if (proto instanceof Vf.h) {
            C1381f c1381f2 = Zf.h.f10616a;
            d.b bVarC = Zf.h.c((Vf.h) proto, nameResolver, typeTable);
            if (bVarC == null) {
                return null;
            }
            return t.a.a(bVarC);
        }
        if (!(proto instanceof Vf.m)) {
            return null;
        }
        AbstractC1383h.e<Vf.m, a.c> propertySignature = Yf.a.d;
        kotlin.jvm.internal.l.e(propertySignature, "propertySignature");
        a.c cVar = (a.c) Xf.e.a(proto, propertySignature);
        if (cVar == null) {
            return null;
        }
        int iOrdinal = enumC3052c.ordinal();
        if (iOrdinal == 1) {
            return f.a((Vf.m) proto, nameResolver, typeTable, true, true, z4);
        }
        if (iOrdinal == 2) {
            if ((cVar.b & 4) != 4) {
                return null;
            }
            a.b bVar = cVar.e;
            kotlin.jvm.internal.l.e(bVar, "signature.getter");
            return new t(nameResolver.getString(bVar.f10350c).concat(nameResolver.getString(bVar.d)));
        }
        if (iOrdinal != 3 || (cVar.b & 8) != 8) {
            return null;
        }
        a.b bVar2 = cVar.f10357f;
        kotlin.jvm.internal.l.e(bVar2, "signature.setter");
        return new t(nameResolver.getString(bVar2.f10350c).concat(nameResolver.getString(bVar2.d)));
    }

    public static r t(AbstractC3044E.a aVar) {
        U u10 = aVar.f26821c;
        s sVar = u10 instanceof s ? (s) u10 : null;
        if (sVar != null) {
            return sVar.f8674a;
        }
        return null;
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList a(Vf.r proto, Xf.c nameResolver) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        Object objF = proto.f(Yf.a.f10334h);
        kotlin.jvm.internal.l.e(objF, "proto.getExtension(JvmPr….typeParameterAnnotation)");
        Iterable<Vf.a> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable, 10));
        for (Vf.a it : iterable) {
            kotlin.jvm.internal.l.e(it, "it");
            arrayList.add(((h) this).e.a(it, nameResolver));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList b(AbstractC3044E.a container) {
        kotlin.jvm.internal.l.f(container, "container");
        r rVarT = t(container);
        if (rVarT != null) {
            ArrayList arrayList = new ArrayList(1);
            rVarT.a(new e(this, arrayList));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.f26822f.b()).toString());
    }

    @Override // ng.InterfaceC3056g
    public final ArrayList d(Vf.p proto, Xf.c nameResolver) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        Object objF = proto.f(Yf.a.f10332f);
        kotlin.jvm.internal.l.e(objF, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
        Iterable<Vf.a> iterable = (Iterable) objF;
        ArrayList arrayList = new ArrayList(Xe.m.y(iterable, 10));
        for (Vf.a it : iterable) {
            kotlin.jvm.internal.l.e(it, "it");
            arrayList.add(((h) this).e.a(it, nameResolver));
        }
        return arrayList;
    }

    @Override // ng.InterfaceC3056g
    public final List<A> e(AbstractC3044E container, Vf.f fVar) {
        kotlin.jvm.internal.l.f(container, "container");
        String string = container.f26820a.getString(fVar.d);
        String desc = Zf.b.b(((AbstractC3044E.a) container).f26822f.c());
        kotlin.jvm.internal.l.f(desc, "desc");
        return m(this, container, new t(string + '#' + desc), false, null, false, 60);
    }

    @Override // ng.InterfaceC3056g
    public final List f(AbstractC3044E abstractC3044E, AbstractC1383h.c proto, EnumC3052c enumC3052c) {
        kotlin.jvm.internal.l.f(proto, "proto");
        if (enumC3052c == EnumC3052c.b) {
            return s(abstractC3044E, (Vf.m) proto, b.f8643a);
        }
        t tVarN = n(proto, abstractC3044E.f26820a, abstractC3044E.b, enumC3052c, false);
        return tVarN == null ? Xe.w.f10168a : m(this, abstractC3044E, tVarN, false, null, false, 60);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // ng.InterfaceC3056g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List g(AbstractC3044E abstractC3044E, AbstractC1383h.c callableProto, EnumC3052c enumC3052c, int i10, Vf.t tVar) {
        kotlin.jvm.internal.l.f(callableProto, "callableProto");
        int i11 = 0;
        t tVarN = n(callableProto, abstractC3044E.f26820a, abstractC3044E.b, enumC3052c, false);
        if (tVarN == null) {
            return Xe.w.f10168a;
        }
        if (callableProto instanceof Vf.h) {
            Vf.h hVar = (Vf.h) callableProto;
            if (hVar.l() || (hVar.f9206c & 64) == 64) {
                i11 = 1;
            }
        } else if (callableProto instanceof Vf.m) {
            Vf.m mVar = (Vf.m) callableProto;
            if (mVar.l() || (mVar.f9261c & 64) == 64) {
            }
        } else {
            if (!(callableProto instanceof Vf.c)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            AbstractC3044E.a aVar = (AbstractC3044E.a) abstractC3044E;
            if (aVar.f26823g == b.c.ENUM_CLASS) {
                i11 = 2;
            } else if (aVar.f26824h) {
            }
        }
        return m(this, abstractC3044E, new t(tVarN.f8675a + '@' + (i10 + i11)), false, null, false, 60);
    }

    @Override // ng.InterfaceC3056g
    public final List<A> h(AbstractC3044E abstractC3044E, Vf.m proto) {
        kotlin.jvm.internal.l.f(proto, "proto");
        return s(abstractC3044E, proto, b.f8644c);
    }

    @Override // ng.InterfaceC3056g
    public final List<A> i(AbstractC3044E abstractC3044E, Vf.m proto) {
        kotlin.jvm.internal.l.f(proto, "proto");
        return s(abstractC3044E, proto, b.b);
    }

    @Override // ng.InterfaceC3056g
    public final List k(AbstractC3044E abstractC3044E, AbstractC1383h.c proto, EnumC3052c enumC3052c) {
        kotlin.jvm.internal.l.f(proto, "proto");
        t tVarN = n(proto, abstractC3044E.f26820a, abstractC3044E.b, enumC3052c, false);
        return tVarN != null ? m(this, abstractC3044E, new t(W.h(new StringBuilder(), tVarN.f8675a, "@0")), false, null, false, 60) : Xe.w.f10168a;
    }

    public final List<A> l(AbstractC3044E abstractC3044E, t tVar, boolean z4, boolean z7, Boolean bool, boolean z10) {
        List<A> list;
        r rVarO = o(abstractC3044E, z4, z7, bool, z10);
        if (rVarO == null) {
            rVarO = abstractC3044E instanceof AbstractC3044E.a ? t((AbstractC3044E.a) abstractC3044E) : null;
        }
        Xe.w wVar = Xe.w.f10168a;
        return (rVarO == null || (list = (List) ((a.C0104a) ((c.k) ((Tf.a) this).b).invoke(rVarO)).f8633a.get(tVar)) == null) ? wVar : list;
    }

    public final r o(AbstractC3044E container, boolean z4, boolean z7, Boolean bool, boolean z10) {
        AbstractC3044E.a aVar;
        kotlin.jvm.internal.l.f(container, "container");
        b.c cVar = b.c.INTERFACE;
        Gf.e eVar = this.f8642a;
        U u10 = container.f26821c;
        if (z4) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof AbstractC3044E.a) {
                AbstractC3044E.a aVar2 = (AbstractC3044E.a) container;
                if (aVar2.f26823g == cVar) {
                    return q.a(eVar, aVar2.f26822f.d(C1199f.f("DefaultImpls")), ((h) this).f8649f);
                }
            }
            if (bool.booleanValue() && (container instanceof AbstractC3044E.b)) {
                m mVar = u10 instanceof m ? (m) u10 : null;
                C2776b c2776b = mVar != null ? mVar.b : null;
                if (c2776b != null) {
                    String strE = c2776b.e();
                    kotlin.jvm.internal.l.e(strE, "facadeClassName.internalName");
                    return q.a(eVar, C1195b.j(new C1196c(Cg.m.M(strE, '/', NameUtil.PERIOD))), ((h) this).f8649f);
                }
            }
        }
        if (z7 && (container instanceof AbstractC3044E.a)) {
            AbstractC3044E.a aVar3 = (AbstractC3044E.a) container;
            if (aVar3.f26823g == b.c.COMPANION_OBJECT && (aVar = aVar3.e) != null) {
                b.c cVar2 = b.c.CLASS;
                b.c cVar3 = aVar.f26823g;
                if (cVar3 == cVar2 || cVar3 == b.c.ENUM_CLASS || (z10 && (cVar3 == cVar || cVar3 == b.c.ANNOTATION_CLASS))) {
                    return t(aVar);
                }
            }
        }
        if (!(container instanceof AbstractC3044E.b) || !(u10 instanceof m)) {
            return null;
        }
        kotlin.jvm.internal.l.d(u10, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
        m mVar2 = (m) u10;
        r rVar = mVar2.f8663c;
        return rVar == null ? q.a(eVar, mVar2.b(), ((h) this).f8649f) : rVar;
    }

    public final boolean p(C1195b c1195b) {
        if (c1195b.f() == null || !kotlin.jvm.internal.l.a(c1195b.i().b(), "Container")) {
            return false;
        }
        r rVarA = q.a(this.f8642a, c1195b, ((h) this).f8649f);
        if (rVarA == null) {
            return false;
        }
        LinkedHashSet linkedHashSet = C3637b.f30154a;
        kotlin.jvm.internal.z zVar = new kotlin.jvm.internal.z();
        ((Gf.d) rVarA).a(new C3636a(zVar));
        return zVar.f23421a;
    }

    public abstract i q(C1195b c1195b, U u10, List list);

    public final i r(C1195b c1195b, Gf.b bVar, List result) {
        kotlin.jvm.internal.l.f(result, "result");
        if (C3637b.f30154a.contains(c1195b)) {
            return null;
        }
        return q(c1195b, bVar, result);
    }

    /* JADX DEBUG: Class process forced to load method for inline: Tf.f.b(Vf.m, Xf.c, Xf.g, boolean, boolean, int):Tf.t */
    public final List<A> s(AbstractC3044E abstractC3044E, Vf.m mVar, b bVar) {
        Boolean boolC = Xf.b.f10174A.c(mVar.d);
        boolean zD = Zf.h.d(mVar);
        b bVar2 = b.f8643a;
        Xe.w wVar = Xe.w.f10168a;
        if (bVar == bVar2) {
            t tVarA = f.a(mVar, abstractC3044E.f26820a, abstractC3044E.b, (40 & 8) != 0 ? false : false, (40 & 16) != 0 ? false : true, true);
            return tVarA == null ? wVar : m(this, abstractC3044E, tVarA, true, boolC, zD, 8);
        }
        t tVarA2 = f.a(mVar, abstractC3044E.f26820a, abstractC3044E.b, (40 & 8) != 0 ? false : true, (40 & 16) != 0 ? false : false, true);
        if (tVarA2 == null) {
            return wVar;
        }
        return Cg.p.Q(tVarA2.f8675a, "$delegate", false) != (bVar == b.f8644c) ? wVar : l(abstractC3044E, tVarA2, true, true, boolC, zD);
    }
}
