package vf;

import Bf.X;
import Df.a;
import Df.c;
import Ef.C0812o;
import Hf.C0873d;
import Kf.C0904e;
import Lf.k;
import Tf.v;
import ag.C1199f;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ng.C3054e;
import ng.s;
import og.C3112a;
import rg.C3269p;
import sg.k;
import zf.C3788a;

/* JADX INFO: renamed from: vf.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3524P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f29496a = new ConcurrentHashMap();

    public static final Gf.h a(Class<?> cls) {
        qg.c cVar;
        Df.a aVarJ;
        Df.c cVarJ;
        kotlin.jvm.internal.l.f(cls, "<this>");
        ClassLoader classLoaderD = C0873d.d(cls);
        Y y10 = new Y(classLoaderD);
        ConcurrentHashMap concurrentHashMap = f29496a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(y10);
        if (weakReference != null) {
            Gf.h hVar = (Gf.h) weakReference.get();
            if (hVar != null) {
                return hVar;
            }
            concurrentHashMap.remove(y10, weakReference);
        }
        Gf.e eVar = new Gf.e(classLoaderD);
        ClassLoader classLoader = We.s.class.getClassLoader();
        kotlin.jvm.internal.l.e(classLoader, "Unit::class.java.classLoader");
        Gf.e eVar2 = new Gf.e(classLoader);
        Af.m mVar = new Af.m(classLoaderD, 1);
        String moduleName = "runtime module for " + classLoaderD;
        Gf.g gVar = Gf.g.b;
        Gf.i iVar = Gf.i.f3155a;
        kotlin.jvm.internal.l.f(moduleName, "moduleName");
        qg.c cVar2 = new qg.c("DeserializationComponentsForJava.ModuleData");
        Af.h hVar2 = new Af.h(cVar2);
        Ef.I i10 = new Ef.I(C1199f.i("<" + moduleName + '>'), cVar2, hVar2, 56);
        qg.k kVar = cVar2.f27752a;
        kVar.lock();
        try {
            if (hVar2.f30425a == null) {
                hVar2.f30425a = i10;
                kVar.unlock();
                hVar2.f945f = new Af.k(i10);
                Tf.k kVar2 = new Tf.k();
                Nf.j jVar = new Nf.j();
                Bf.D d = new Bf.D(cVar2, i10);
                v.a aVar = v.a.f8676a;
                k.a aVar2 = Lf.k.f4988a;
                Lf.g gVar2 = Lf.g.f4980a;
                Xe.w wVar = Xe.w.f10168a;
                Eg.V v2 = new Eg.V(cVar2);
                X.a aVar3 = X.a.f1204a;
                Jf.a aVar4 = Jf.a.f4080a;
                yf.l lVar = new yf.l(i10, d);
                Kf.w javaTypeEnhancementState = Kf.w.d;
                kotlin.jvm.internal.l.f(javaTypeEnhancementState, "javaTypeEnhancementState");
                C0904e c0904e = new C0904e(javaTypeEnhancementState);
                Nf.d dVar = Nf.d.f5861a;
                Sf.s sVar = new Sf.s();
                Kf.q qVar = Kf.q.f4465a;
                sg.k.b.getClass();
                sg.l lVar2 = k.a.b;
                Y y11 = y10;
                ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                Nf.f fVar = new Nf.f(new Nf.c(cVar2, mVar, eVar, kVar2, aVar2, gVar, gVar2, v2, iVar, jVar, aVar, aVar3, aVar4, i10, lVar, c0904e, sVar, qVar, dVar, lVar2, javaTypeEnhancementState, new Ag.c()));
                Zf.e jvmMetadataVersion = Zf.e.f10611g;
                kotlin.jvm.internal.l.f(jvmMetadataVersion, "jvmMetadataVersion");
                O1.x xVar = new O1.x(eVar, kVar2);
                Tf.h hVar3 = new Tf.h(i10, d, cVar2, eVar);
                hVar3.f8649f = jvmMetadataVersion;
                List listQ = Bg.l.q(C3269p.f28031a);
                yf.j jVar2 = i10.d;
                Af.h hVar4 = jVar2 instanceof Af.h ? (Af.h) jVar2 : null;
                Tf.l lVar3 = Tf.l.f8661a;
                if (hVar4 == null || (aVarJ = hVar4.J()) == null) {
                    aVarJ = a.C0024a.f1979a;
                }
                Df.a aVar5 = aVarJ;
                if (hVar4 == null || (cVarJ = hVar4.J()) == null) {
                    cVarJ = c.b.f1981a;
                }
                ng.l lVar4 = new ng.l(cVar2, i10, xVar, hVar3, fVar, gVar, lVar3, wVar, d, aVar5, cVarJ, Zf.h.f10616a, lVar2, new Eg.V(cVar2), listQ, 262144);
                kVar2.f8660a = lVar4;
                jVar.f5872a = new Ef.F(fVar);
                Af.n additionalClassPartsProvider = hVar2.J();
                Af.n platformDependentDeclarationFilter = hVar2.J();
                Eg.V v10 = new Eg.V(cVar2);
                kotlin.jvm.internal.l.f(additionalClassPartsProvider, "additionalClassPartsProvider");
                kotlin.jvm.internal.l.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
                Af.v vVar = new Af.v(cVar2, eVar2, i10);
                Ad.b bVar = new Ad.b(vVar);
                C3112a c3112a = C3112a.f27259m;
                vVar.d = new ng.l(cVar2, i10, bVar, new C3054e(i10, d, c3112a), vVar, ng.r.f26885a, s.a.f26886a, Xe.m.A(new C3788a(cVar2, i10), new Af.f(cVar2, i10)), d, additionalClassPartsProvider, platformDependentDeclarationFilter, c3112a.f24156a, lVar2, v10, null, 786432);
                i10.f2260g = new Ef.F(Xe.k.T(new Ef.I[]{i10}));
                i10.f2261h = new C0812o(Xe.m.A(fVar, vVar), "CompositeProvider@RuntimeModuleData for " + i10);
                Gf.h hVar5 = new Gf.h(lVar4, new Gf.a(eVar, kVar2));
                while (true) {
                    Y y12 = y11;
                    ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                    WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(y12, new WeakReference(hVar5));
                    if (weakReference2 == null) {
                        return hVar5;
                    }
                    Gf.h hVar6 = (Gf.h) weakReference2.get();
                    if (hVar6 != null) {
                        return hVar6;
                    }
                    concurrentHashMap3.remove(y12, weakReference2);
                    y11 = y12;
                    concurrentHashMap2 = concurrentHashMap3;
                }
            } else {
                cVar = cVar2;
                try {
                    throw new AssertionError("Built-ins module is already set: " + hVar2.f30425a + " (attempting to reset to " + i10 + ")");
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cVar = cVar2;
        }
        try {
            cVar.b.getClass();
            throw th;
        } catch (Throwable th4) {
            kVar.unlock();
            throw th4;
        }
    }
}
