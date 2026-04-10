package Af;

import Ag.b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0760m;
import Bf.InterfaceC0767u;
import Ef.AbstractC0801d;
import Ef.AbstractC0803f;
import Ef.AbstractC0808k;
import Ef.C;
import Ef.C0809l;
import Ef.E;
import Ef.I;
import Ef.K;
import Ef.N;
import Ef.O;
import Ef.P;
import Ef.Z;
import j.C2783b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kf.C2850a;
import rg.AbstractC3250C;
import vf.AbstractC3546p;
import vf.C3511C;
import vf.C3514F;
import vf.C3515G;
import vf.C3550t;
import vf.C3551u;
import vf.C3553w;
import vf.C3554x;

/* JADX INFO: loaded from: classes6.dex */
public class m implements b.c, InterfaceC0760m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f952a;
    public Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(int i10) {
        this.f952a = i10;
        switch (i10) {
            case 4:
                this.b = new ArrayList(5);
                break;
        }
    }

    @Override // Bf.InterfaceC0760m
    public Object a(Z z4, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object b(E e, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object c(AbstractC0808k abstractC0808k, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object d(K k10, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object e(P p10, Object obj) {
        return h(p10, obj);
    }

    @Override // Ag.b.c
    public Iterable f(Object obj) {
        n this$0 = (n) this.b;
        kotlin.jvm.internal.l.f(this$0, "this$0");
        Collection<AbstractC3250C> collectionG = ((InterfaceC0752e) obj).i().g();
        kotlin.jvm.internal.l.e(collectionG, "it.typeConstructor.supertypes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionG.iterator();
        while (it.hasNext()) {
            InterfaceC0755h interfaceC0755hC = ((AbstractC3250C) it.next()).D0().c();
            InterfaceC0755h interfaceC0755hA = interfaceC0755hC != null ? interfaceC0755hC.a() : null;
            InterfaceC0752e interfaceC0752e = interfaceC0755hA instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hA : null;
            Of.e eVarF = interfaceC0752e != null ? this$0.f(interfaceC0752e) : null;
            if (eVarF != null) {
                arrayList.add(eVarF);
            }
        }
        return arrayList;
    }

    @Override // Bf.InterfaceC0760m
    public Object g(N descriptor, Object obj) {
        We.s data = (We.s) obj;
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        kotlin.jvm.internal.l.f(data, "data");
        int i10 = (descriptor.f2295t != null ? 1 : 0) + (descriptor.f2296u != null ? 1 : 0);
        boolean z4 = descriptor.f2337f;
        AbstractC3546p abstractC3546p = (AbstractC3546p) this.b;
        if (z4) {
            if (i10 == 0) {
                return new C3551u(abstractC3546p, descriptor);
            }
            if (i10 == 1) {
                return new C3553w(abstractC3546p, descriptor);
            }
            if (i10 == 2) {
                return new C3554x(abstractC3546p, descriptor);
            }
        } else {
            if (i10 == 0) {
                return new C3511C(abstractC3546p, descriptor);
            }
            if (i10 == 1) {
                return new C3514F(abstractC3546p, descriptor);
            }
            if (i10 == 2) {
                return new C3515G(abstractC3546p, descriptor);
            }
        }
        throw new C2850a("Unsupported property: " + descriptor);
    }

    @Override // Bf.InterfaceC0760m
    public Object h(InterfaceC0767u interfaceC0767u, Object obj) {
        We.s data = (We.s) obj;
        kotlin.jvm.internal.l.f(data, "data");
        return new C3550t((AbstractC3546p) this.b, interfaceC0767u);
    }

    @Override // Bf.InterfaceC0760m
    public Object i(AbstractC0801d abstractC0801d, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object j(AbstractC0803f abstractC0803f, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object k(O o10, Object obj) {
        return h(o10, obj);
    }

    @Override // Bf.InterfaceC0760m
    public Object l(C0809l c0809l, Object obj) {
        return h(c0809l, obj);
    }

    @Override // Bf.InterfaceC0760m
    public Object m(C c6, Object obj) {
        return null;
    }

    @Override // Bf.InterfaceC0760m
    public Object n(I i10, Object obj) {
        return null;
    }

    public void o(C2783b c2783b) {
        ((ArrayList) this.b).add(c2783b);
    }

    public C2783b p(int i10) {
        return (C2783b) ((ArrayList) this.b).get(i10);
    }

    public String toString() {
        int i10;
        switch (this.f952a) {
            case 4:
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 1; i11 < ((ArrayList) this.b).size(); i11++) {
                    stringBuffer.append(p(i11));
                    if (i11 < ((ArrayList) this.b).size() - 1 && ((i10 = p(i11 + 1).b) == 1 || i10 == 2)) {
                        stringBuffer.append('/');
                    }
                }
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ m(Object obj, int i10) {
        this.f952a = i10;
        this.b = obj;
    }

    public m(AbstractC3546p container) {
        this.f952a = 5;
        kotlin.jvm.internal.l.f(container, "container");
        this.b = container;
    }
}
