package zf;

import Bf.E;
import Bf.InterfaceC0752e;
import Cg.m;
import Cg.p;
import Ef.I;
import Xe.u;
import Xe.y;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import zf.EnumC3790c;

/* JADX INFO: renamed from: zf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3788a implements Df.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.c f30789a;
    public final I b;

    public C3788a(qg.c cVar, I module) {
        l.f(module, "module");
        this.f30789a = cVar;
        this.b = module;
    }

    @Override // Df.b
    public final Collection<InterfaceC0752e> a(C1196c packageFqName) {
        l.f(packageFqName, "packageFqName");
        return y.f10170a;
    }

    @Override // Df.b
    public final InterfaceC0752e b(C1195b classId) {
        l.f(classId, "classId");
        if (classId.f10862c || !classId.b.e().d()) {
            return null;
        }
        String strB = classId.h().b();
        if (!p.Q(strB, "Function", false)) {
            return null;
        }
        C1196c c1196cG = classId.g();
        l.e(c1196cG, "classId.packageFqName");
        EnumC3790c.f30799c.getClass();
        EnumC3790c.a.C0462a c0462aA = EnumC3790c.a.a(strB, c1196cG);
        if (c0462aA == null) {
            return null;
        }
        List<E> listH = this.b.x(c1196cG).H();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof yf.b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof yf.e) {
                arrayList2.add(obj2);
            }
        }
        yf.b bVar = (yf.e) u.W(arrayList2);
        if (bVar == null) {
            bVar = (yf.b) u.U(arrayList);
        }
        return new C3789b(this.f30789a, bVar, c0462aA.f30804a, c0462aA.b);
    }

    @Override // Df.b
    public final boolean c(C1196c packageFqName, C1199f name) {
        l.f(packageFqName, "packageFqName");
        l.f(name, "name");
        String strB = name.b();
        l.e(strB, "name.asString()");
        if (!m.P(strB, "Function", false) && !m.P(strB, "KFunction", false) && !m.P(strB, "SuspendFunction", false) && !m.P(strB, "KSuspendFunction", false)) {
            return false;
        }
        EnumC3790c.f30799c.getClass();
        return EnumC3790c.a.a(strB, packageFqName) != null;
    }
}
