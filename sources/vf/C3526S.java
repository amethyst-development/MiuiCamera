package vf;

import Bf.InterfaceC0767u;
import Bf.d0;
import Vf.h;
import bg.AbstractC1377b;
import bg.C1379d;
import bg.C1381f;
import bg.C1385j;
import bg.InterfaceC1391p;
import cg.C1456d;
import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC2856d;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;
import sf.InterfaceC3332d;
import sf.InterfaceC3334f;
import sf.InterfaceC3335g;
import sf.InterfaceC3337i;
import sf.InterfaceC3340l;
import sf.InterfaceC3341m;
import sf.InterfaceC3342n;
import uf.C3425c;

/* JADX INFO: renamed from: vf.S, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3526S extends kotlin.jvm.internal.E {
    public static AbstractC3546p j(AbstractC2856d abstractC2856d) {
        InterfaceC3334f owner = abstractC2856d.getOwner();
        return owner instanceof AbstractC3546p ? (AbstractC3546p) owner : C3533c.b;
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3335g a(kotlin.jvm.internal.j jVar) {
        AbstractC3546p container = j(jVar);
        String name = jVar.getName();
        String signature = jVar.getSignature();
        Object boundReceiver = jVar.getBoundReceiver();
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(signature, "signature");
        return new C3550t(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3332d b(Class cls) {
        return C3532b.a(cls);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.jvm.internal.n, lf.l] */
    @Override // kotlin.jvm.internal.E
    public final InterfaceC3334f c(Class jClass, String str) {
        C5.b bVar = C3532b.f29508a;
        kotlin.jvm.internal.l.f(jClass, "jClass");
        C5.b bVar2 = C3532b.b;
        bVar2.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar2.b;
        Object obj = concurrentHashMap.get(jClass);
        if (obj == null) {
            Object objInvoke = ((Lambda) bVar2.f1660a).invoke(jClass);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, objInvoke);
            obj = objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
        }
        return (InterfaceC3334f) obj;
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3337i d(kotlin.jvm.internal.o oVar) {
        return new C3553w(j(oVar), oVar.getName(), oVar.getSignature(), oVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3340l e(kotlin.jvm.internal.s sVar) {
        return new C3511C(j(sVar), sVar.getName(), sVar.getSignature(), sVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3341m f(kotlin.jvm.internal.u uVar) {
        return new C3514F(j(uVar), uVar.getName(), uVar.getSignature(), uVar.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.E
    public final InterfaceC3342n g(kotlin.jvm.internal.w wVar) {
        return new C3515G(j(wVar), wVar.getName(), wVar.getSignature());
    }

    @Override // kotlin.jvm.internal.E
    public final String h(kotlin.jvm.internal.i iVar) throws C1385j {
        C3550t c3550tB;
        kotlin.jvm.internal.l.f(iVar, "<this>");
        Metadata metadata = (Metadata) iVar.getClass().getAnnotation(Metadata.class);
        C3550t c3550t = null;
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                String[] strings = metadata.d2();
                C1381f c1381f = Zf.h.f10616a;
                kotlin.jvm.internal.l.f(strings, "strings");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Zf.a.a(strArrD1));
                C1381f c1381f2 = Zf.h.f10616a;
                Zf.f fVarG = Zf.h.g(byteArrayInputStream, strings);
                h.a aVar = Vf.h.f9205w;
                C1381f c1381f3 = Zf.h.f10616a;
                aVar.getClass();
                C1379d c1379d = new C1379d(byteArrayInputStream);
                InterfaceC1391p interfaceC1391p = (InterfaceC1391p) aVar.a(c1379d, c1381f3);
                try {
                    c1379d.a(0);
                    AbstractC1377b.b(interfaceC1391p);
                    Vf.h hVar = (Vf.h) interfaceC1391p;
                    Zf.e eVar = new Zf.e((metadata.xi() & 8) != 0, metadata.mv());
                    Class<?> cls = iVar.getClass();
                    Vf.s sVar = hVar.f9217p;
                    kotlin.jvm.internal.l.e(sVar, "proto.typeTable");
                    c3550t = new C3550t(C3533c.b, (Bf.T) X.f(cls, hVar, fVarG, new Xf.g(sVar), eVar, C3425c.f28837a));
                } catch (C1385j e) {
                    e.f11526a = interfaceC1391p;
                    throw e;
                }
            }
        }
        if (c3550t == null || (c3550tB = X.b(c3550t)) == null) {
            return super.h(iVar);
        }
        C1456d c1456d = C3527T.f29500a;
        InterfaceC0767u interfaceC0767uP = c3550tB.l();
        StringBuilder sb2 = new StringBuilder();
        C3527T.a(interfaceC0767uP, sb2);
        List<d0> listE = interfaceC0767uP.e();
        kotlin.jvm.internal.l.e(listE, "invoke.valueParameters");
        Xe.u.Y(listE, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : C3528U.f29502a);
        sb2.append(" -> ");
        AbstractC3250C returnType = interfaceC0767uP.getReturnType();
        kotlin.jvm.internal.l.c(returnType);
        sb2.append(C3527T.d(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // kotlin.jvm.internal.E
    public final String i(Lambda lambda) {
        return h(lambda);
    }
}
