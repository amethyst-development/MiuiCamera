package Bf;

import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import sf.InterfaceC3334f;

/* JADX INFO: renamed from: Bf.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0766t {

    /* JADX INFO: renamed from: Bf.t$a */
    public /* synthetic */ class a extends kotlin.jvm.internal.j implements lf.l<C1195b, C1195b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1242a = new a(1);

        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "getOuterClassId";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return kotlin.jvm.internal.D.f23411a.b(C1195b.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final C1195b invoke(C1195b c1195b) {
            C1195b p02 = c1195b;
            kotlin.jvm.internal.l.f(p02, "p0");
            return p02.f();
        }
    }

    /* JADX INFO: renamed from: Bf.t$b */
    public static final class b extends Lambda implements lf.l<C1195b, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1243a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Integer invoke(C1195b c1195b) {
            C1195b it = c1195b;
            kotlin.jvm.internal.l.f(it, "it");
            return 0;
        }
    }

    public static final InterfaceC0752e a(B b4, C1195b classId) {
        kotlin.jvm.internal.l.f(b4, "<this>");
        kotlin.jvm.internal.l.f(classId, "classId");
        InterfaceC0755h interfaceC0755hB = b(b4, classId);
        if (interfaceC0755hB instanceof InterfaceC0752e) {
            return (InterfaceC0752e) interfaceC0755hB;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC0755h b(B b4, C1195b classId) {
        InterfaceC0755h interfaceC0755hE;
        kotlin.jvm.internal.l.f(b4, "<this>");
        kotlin.jvm.internal.l.f(classId, "classId");
        dg.t tVar = (dg.t) b4.D(dg.u.f21542a);
        B bA = tVar != null ? tVar.a() : null;
        Jf.b bVar = Jf.b.f4084g;
        if (bA == null) {
            C1196c c1196cG = classId.g();
            kotlin.jvm.internal.l.e(c1196cG, "classId.packageFqName");
            I iX = b4.x(c1196cG);
            List<C1199f> listE = classId.h().f10864a.e();
            kg.i iVarL = iX.l();
            Object objU = Xe.u.U(listE);
            kotlin.jvm.internal.l.e(objU, "segments.first()");
            interfaceC0755hE = ((kg.a) iVarL).e((C1199f) objU, bVar);
            if (interfaceC0755hE == null) {
                return null;
            }
            for (C1199f name : listE.subList(1, listE.size())) {
                if (!(interfaceC0755hE instanceof InterfaceC0752e)) {
                    return null;
                }
                kg.i iVarB = ((InterfaceC0752e) interfaceC0755hE).B();
                kotlin.jvm.internal.l.e(name, "name");
                InterfaceC0755h interfaceC0755hE2 = iVarB.e(name, bVar);
                interfaceC0755hE = interfaceC0755hE2 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE2 : null;
                if (interfaceC0755hE == null) {
                    return null;
                }
            }
        } else {
            C1196c c1196cG2 = classId.g();
            kotlin.jvm.internal.l.e(c1196cG2, "classId.packageFqName");
            I iX2 = bA.x(c1196cG2);
            List<C1199f> listE2 = classId.h().f10864a.e();
            kg.i iVarL2 = iX2.l();
            Object objU2 = Xe.u.U(listE2);
            kotlin.jvm.internal.l.e(objU2, "segments.first()");
            InterfaceC0755h interfaceC0755hE3 = ((kg.a) iVarL2).e((C1199f) objU2, bVar);
            if (interfaceC0755hE3 == null) {
                interfaceC0755hE3 = null;
                if (interfaceC0755hE3 == null) {
                    return interfaceC0755hE3;
                }
                C1196c c1196cG3 = classId.g();
                kotlin.jvm.internal.l.e(c1196cG3, "classId.packageFqName");
                I iX3 = b4.x(c1196cG3);
                List<C1199f> listE3 = classId.h().f10864a.e();
                kg.i iVarL3 = iX3.l();
                Object objU3 = Xe.u.U(listE3);
                kotlin.jvm.internal.l.e(objU3, "segments.first()");
                interfaceC0755hE = ((kg.a) iVarL3).e((C1199f) objU3, bVar);
                if (interfaceC0755hE == null) {
                    return null;
                }
                for (C1199f name2 : listE3.subList(1, listE3.size())) {
                    if (!(interfaceC0755hE instanceof InterfaceC0752e)) {
                        return null;
                    }
                    kg.i iVarB2 = ((InterfaceC0752e) interfaceC0755hE).B();
                    kotlin.jvm.internal.l.e(name2, "name");
                    InterfaceC0755h interfaceC0755hE4 = iVarB2.e(name2, bVar);
                    interfaceC0755hE = interfaceC0755hE4 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE4 : null;
                    if (interfaceC0755hE == null) {
                        return null;
                    }
                }
            } else {
                for (C1199f name3 : listE2.subList(1, listE2.size())) {
                    if (interfaceC0755hE3 instanceof InterfaceC0752e) {
                        kg.i iVarB3 = ((InterfaceC0752e) interfaceC0755hE3).B();
                        kotlin.jvm.internal.l.e(name3, "name");
                        InterfaceC0755h interfaceC0755hE5 = iVarB3.e(name3, bVar);
                        interfaceC0755hE3 = interfaceC0755hE5 instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hE5 : null;
                        if (interfaceC0755hE3 != null) {
                        }
                    }
                    interfaceC0755hE3 = null;
                }
                if (interfaceC0755hE3 == null) {
                }
            }
        }
        return interfaceC0755hE;
    }

    public static final InterfaceC0752e c(B b4, C1195b classId, D notFoundClasses) {
        kotlin.jvm.internal.l.f(b4, "<this>");
        kotlin.jvm.internal.l.f(classId, "classId");
        kotlin.jvm.internal.l.f(notFoundClasses, "notFoundClasses");
        InterfaceC0752e interfaceC0752eA = a(b4, classId);
        return interfaceC0752eA != null ? interfaceC0752eA : notFoundClasses.a(classId, Bg.w.K(Bg.w.I(Bg.q.B(a.f1242a, classId), b.f1243a)));
    }
}
