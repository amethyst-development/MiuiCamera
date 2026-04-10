package ng;

import Bf.C0766t;
import Bf.EnumC0753f;
import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.U;
import Bf.d0;
import Vf.a;
import ag.C1199f;
import fg.AbstractC2610g;
import fg.C2602A;
import fg.C2604a;
import fg.C2605b;
import fg.C2606c;
import fg.C2607d;
import fg.C2608e;
import fg.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import rf.C3245c;
import rf.C3246d;
import rg.AbstractC3250C;
import tg.C3393i;
import yf.m;

/* JADX INFO: renamed from: ng.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3055f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bf.B f26845a;
    public final Bf.D b;

    /* JADX INFO: renamed from: ng.f$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26846a;

        static {
            int[] iArr = new int[a.b.c.EnumC0122c.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[5] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[6] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[9] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[10] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[11] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[12] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f26846a = iArr;
        }
    }

    public C3055f(Bf.B module, Bf.D notFoundClasses) {
        kotlin.jvm.internal.l.f(module, "module");
        kotlin.jvm.internal.l.f(notFoundClasses, "notFoundClasses");
        this.f26845a = module;
        this.b = notFoundClasses;
    }

    public final Cf.d a(Vf.a proto, Xf.c nameResolver) {
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        InterfaceC0752e interfaceC0752eC = C0766t.c(this.f26845a, Ag.a.q(nameResolver, proto.f9054c), this.b);
        Map mapP = Xe.x.f10169a;
        if (proto.d.size() != 0 && !C3393i.f(interfaceC0752eC) && dg.i.n(interfaceC0752eC, EnumC0753f.e)) {
            Collection<InterfaceC0751d> constructors = interfaceC0752eC.getConstructors();
            kotlin.jvm.internal.l.e(constructors, "annotationClass.constructors");
            InterfaceC0751d interfaceC0751d = (InterfaceC0751d) Xe.u.k0(constructors);
            if (interfaceC0751d != null) {
                List<d0> listE = interfaceC0751d.e();
                kotlin.jvm.internal.l.e(listE, "constructor.valueParameters");
                List<d0> list = listE;
                int iH = Xe.F.H(Xe.m.y(list, 10));
                if (iH < 16) {
                    iH = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
                for (Object obj : list) {
                    linkedHashMap.put(((d0) obj).getName(), obj);
                }
                List<a.b> list2 = proto.d;
                kotlin.jvm.internal.l.e(list2, "proto.argumentList");
                ArrayList arrayList = new ArrayList();
                for (a.b it : list2) {
                    kotlin.jvm.internal.l.e(it, "it");
                    d0 d0Var = (d0) linkedHashMap.get(Ag.a.s(nameResolver, it.f9059c));
                    if (d0Var != null) {
                        C1199f c1199fS = Ag.a.s(nameResolver, it.f9059c);
                        AbstractC3250C type = d0Var.getType();
                        kotlin.jvm.internal.l.e(type, "parameter.type");
                        a.b.c cVar = it.d;
                        kotlin.jvm.internal.l.e(cVar, "proto.value");
                        AbstractC2610g<?> abstractC2610gC = c(type, cVar, nameResolver);
                        jVar = b(abstractC2610gC, type, cVar) ? abstractC2610gC : null;
                        if (jVar == null) {
                            String message = "Unexpected argument value: actual type " + cVar.f9065c + " != expected type " + type;
                            kotlin.jvm.internal.l.f(message, "message");
                            jVar = new k.a(message);
                        }
                        jVar = new We.j(c1199fS, jVar);
                    }
                    if (jVar != null) {
                        arrayList.add(jVar);
                    }
                }
                mapP = Xe.G.P(arrayList);
            }
        }
        return new Cf.d(interfaceC0752eC.m(), mapP, U.f1202v);
    }

    public final boolean b(AbstractC2610g<?> abstractC2610g, AbstractC3250C abstractC3250C, a.b.c cVar) {
        a.b.c.EnumC0122c enumC0122c = cVar.f9065c;
        int i10 = enumC0122c == null ? -1 : a.f26846a[enumC0122c.ordinal()];
        if (i10 != 10) {
            Bf.B b = this.f26845a;
            if (i10 != 13) {
                return kotlin.jvm.internal.l.a(abstractC2610g.a(b), abstractC3250C);
            }
            if (abstractC2610g instanceof C2605b) {
                C2605b c2605b = (C2605b) abstractC2610g;
                if (((List) c2605b.f22162a).size() == cVar.f9071k.size()) {
                    AbstractC3250C abstractC3250CF = b.j().f(abstractC3250C);
                    Collection collection = (Collection) c2605b.f22162a;
                    kotlin.jvm.internal.l.f(collection, "<this>");
                    Iterable c3246d = new C3246d(0, collection.size() - 1, 1);
                    if ((c3246d instanceof Collection) && ((Collection) c3246d).isEmpty()) {
                        return true;
                    }
                    Iterator<Integer> it = c3246d.iterator();
                    while (((C3245c) it).f27966c) {
                        int iNextInt = ((Xe.C) it).nextInt();
                        AbstractC2610g<?> abstractC2610g2 = (AbstractC2610g) ((List) c2605b.f22162a).get(iNextInt);
                        a.b.c cVar2 = cVar.f9071k.get(iNextInt);
                        kotlin.jvm.internal.l.e(cVar2, "value.getArrayElement(i)");
                        if (!b(abstractC2610g2, abstractC3250CF, cVar2)) {
                        }
                    }
                    return true;
                }
            }
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC2610g).toString());
        }
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
        if (interfaceC0752e == null) {
            return true;
        }
        C1199f c1199f = yf.j.e;
        if (yf.j.b(interfaceC0752e, m.a.f30470P)) {
            return true;
        }
        return false;
    }

    public final AbstractC2610g<?> c(AbstractC3250C abstractC3250C, a.b.c value, Xf.c nameResolver) {
        AbstractC2610g<?> xVar;
        kotlin.jvm.internal.l.f(value, "value");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        boolean zBooleanValue = Xf.b.f10185M.c(value.f9073m).booleanValue();
        a.b.c.EnumC0122c enumC0122c = value.f9065c;
        switch (enumC0122c == null ? -1 : a.f26846a[enumC0122c.ordinal()]) {
            case 1:
                byte b = (byte) value.d;
                xVar = zBooleanValue ? new fg.x(b) : new C2607d(b);
                break;
            case 2:
                return new C2608e(Character.valueOf((char) value.d));
            case 3:
                short s9 = (short) value.d;
                xVar = zBooleanValue ? new C2602A(s9) : new fg.u(s9);
                break;
            case 4:
                int i10 = (int) value.d;
                xVar = zBooleanValue ? new fg.y(i10) : new fg.m(i10);
                break;
            case 5:
                long j10 = value.d;
                return zBooleanValue ? new fg.z(j10) : new fg.s(j10);
            case 6:
                return new fg.l(value.e);
            case 7:
                return new fg.i(value.f9066f);
            case 8:
                return new C2606c(Boolean.valueOf(value.d != 0));
            case 9:
                return new fg.v(nameResolver.getString(value.f9067g));
            case 10:
                return new fg.r(Ag.a.q(nameResolver, value.f9068h), value.f9072l);
            case 11:
                return new fg.j(Ag.a.q(nameResolver, value.f9068h), Ag.a.s(nameResolver, value.f9069i));
            case 12:
                Vf.a aVar = value.f9070j;
                kotlin.jvm.internal.l.e(aVar, "value.annotation");
                xVar = new C2604a(a(aVar, nameResolver));
                break;
            case 13:
                List<a.b.c> list = value.f9071k;
                kotlin.jvm.internal.l.e(list, "value.arrayElementList");
                List<a.b.c> list2 = list;
                ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
                for (a.b.c it : list2) {
                    rg.J jE = this.f26845a.j().e();
                    kotlin.jvm.internal.l.e(it, "it");
                    arrayList.add(c(jE, it, nameResolver));
                }
                return new fg.w(arrayList, abstractC3250C);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f9065c + " (expected " + abstractC3250C + ')').toString());
        }
        return xVar;
    }
}
