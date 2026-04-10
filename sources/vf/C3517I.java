package vf;

import Bf.EnumC0753f;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import Ef.C0817u;
import Zf.d;
import ag.C1195b;
import bg.C1381f;
import java.lang.reflect.Field;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import vf.AbstractC3535e;

/* JADX INFO: renamed from: vf.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3517I extends Lambda implements InterfaceC2906a<Field> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3516H<Object> f29485a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3517I(AbstractC3516H<Object> abstractC3516H) {
        super(0);
        this.f29485a = abstractC3516H;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    @Override // lf.InterfaceC2906a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Field invoke() {
        Class<?> enclosingClass;
        C1195b c1195b = C3529V.f29503a;
        AbstractC3516H<Object> abstractC3516H = this.f29485a;
        AbstractC3535e abstractC3535eB = C3529V.b(abstractC3516H.l());
        if (!(abstractC3535eB instanceof AbstractC3535e.c)) {
            if (abstractC3535eB instanceof AbstractC3535e.a) {
                return ((AbstractC3535e.a) abstractC3535eB).f29521a;
            }
            if ((abstractC3535eB instanceof AbstractC3535e.b) || (abstractC3535eB instanceof AbstractC3535e.d)) {
                return null;
            }
            throw new We.h();
        }
        AbstractC3535e.c cVar = (AbstractC3535e.c) abstractC3535eB;
        C1381f c1381f = Zf.h.f10616a;
        Vf.m mVar = cVar.b;
        boolean z4 = true;
        d.a aVarB = Zf.h.b(mVar, cVar.d, cVar.e, true);
        if (aVarB == null) {
            return null;
        }
        Bf.M m4 = cVar.f29523a;
        if (m4 == null) {
            Kf.m.a(0);
            throw null;
        }
        if (m4.getKind() != InterfaceC0749b.a.b) {
            InterfaceC0758k interfaceC0758kD = m4.d();
            if (interfaceC0758kD == null) {
                Kf.m.a(1);
                throw null;
            }
            if (dg.i.l(interfaceC0758kD)) {
                InterfaceC0758k interfaceC0758kD2 = interfaceC0758kD.d();
                if (dg.i.n(interfaceC0758kD2, EnumC0753f.f1212a) || dg.i.n(interfaceC0758kD2, EnumC0753f.f1213c)) {
                    LinkedHashSet linkedHashSet = yf.c.f30420a;
                    if (Ec.a.n((InterfaceC0752e) interfaceC0758kD)) {
                        if (dg.i.l(m4.d())) {
                            C0817u c0817uK = m4.K();
                            if (!((c0817uK == null || !c0817uK.getAnnotations().e(Kf.A.f4389a)) ? m4.getAnnotations().e(Kf.A.f4389a) : true)) {
                            }
                        } else {
                            z4 = false;
                        }
                    }
                }
            }
        }
        AbstractC3546p abstractC3546p = abstractC3516H.f29469f;
        if (z4 || Zf.h.d(mVar)) {
            enclosingClass = abstractC3546p.e().getEnclosingClass();
        } else {
            InterfaceC0758k interfaceC0758kD3 = m4.d();
            enclosingClass = interfaceC0758kD3 instanceof InterfaceC0752e ? X.j((InterfaceC0752e) interfaceC0758kD3) : abstractC3546p.e();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarB.f10609a);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
