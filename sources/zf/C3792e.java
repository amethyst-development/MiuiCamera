package zf;

import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.P;
import Bf.U;
import Bf.Z;
import Bf.d0;
import Cf.h;
import Ef.AbstractC0820x;
import Ef.S;
import We.j;
import Xe.A;
import Xe.B;
import Xe.m;
import Xe.u;
import Xe.w;
import Xe.z;
import ag.C1199f;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.J;
import rg.m0;
import xg.t;
import yf.f;

/* JADX INFO: renamed from: zf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3792e extends S {

    /* JADX INFO: renamed from: zf.e$a */
    public static final class a {
        public static C3792e a(C3789b functionClass, boolean z4) {
            String lowerCase;
            l.f(functionClass, "functionClass");
            C3792e c3792e = new C3792e(functionClass, null, InterfaceC0749b.a.f1208a, z4);
            P pS = functionClass.S();
            w wVar = w.f10168a;
            List<Z> list = functionClass.f30797k;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Z) obj).r() != 2) {
                    break;
                }
                arrayList.add(obj);
            }
            A aX0 = u.x0(arrayList);
            ArrayList arrayList2 = new ArrayList(m.y(aX0, 10));
            Iterator it = aX0.iterator();
            while (true) {
                B b = (B) it;
                if (!b.f10149a.hasNext()) {
                    w wVar2 = wVar;
                    c3792e.F0(null, pS, wVar2, wVar2, arrayList2, ((Z) u.c0(list)).m(), Bf.A.d, C0764q.e);
                    c3792e.f2400y = true;
                    return c3792e;
                }
                z zVar = (z) b.next();
                int i10 = zVar.f10171a;
                Z z7 = (Z) zVar.b;
                String strB = z7.getName().b();
                l.e(strB, "typeParameter.name.asString()");
                if (strB.equals(ExifInterface.GPS_DIRECTION_TRUE)) {
                    lowerCase = "instance";
                } else if (strB.equals(ExifInterface.LONGITUDE_EAST)) {
                    lowerCase = "receiver";
                } else {
                    lowerCase = strB.toLowerCase(Locale.ROOT);
                    l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                h.a.C0016a c0016a = h.a.f1738a;
                C1199f c1199fF = C1199f.f(lowerCase);
                J jM = z7.m();
                l.e(jM, "typeParameter.defaultType");
                w wVar3 = wVar;
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(new Ef.Z(c3792e, null, i10, c0016a, c1199fF, jM, false, false, false, null, U.f1202v));
                arrayList2 = arrayList3;
                wVar = wVar3;
            }
        }
    }

    public C3792e(InterfaceC0758k interfaceC0758k, C3792e c3792e, InterfaceC0749b.a aVar, boolean z4) {
        super(interfaceC0758k, c3792e, h.a.f1738a, t.f30179g, aVar, U.f1202v);
        this.f2389m = true;
        this.f2398w = z4;
        this.f2399x = false;
    }

    @Override // Ef.S, Ef.AbstractC0820x
    public final AbstractC0820x C0(InterfaceC0749b.a kind, InterfaceC0758k newOwner, InterfaceC0767u interfaceC0767u, U u10, h annotations, C1199f c1199f) {
        l.f(newOwner, "newOwner");
        l.f(kind, "kind");
        l.f(annotations, "annotations");
        return new C3792e(newOwner, (C3792e) interfaceC0767u, kind, this.f2398w);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ef.AbstractC0820x
    public final AbstractC0820x D0(AbstractC0820x.a configuration) {
        C1199f c1199f;
        l.f(configuration, "configuration");
        C3792e c3792e = (C3792e) super.D0(configuration);
        if (c3792e == null) {
            return null;
        }
        List<d0> listE = c3792e.e();
        l.e(listE, "substituted.valueParameters");
        List<d0> list = listE;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c3792e;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC3250C type = ((d0) it.next()).getType();
            l.e(type, "it.type");
            if (f.c(type) != null) {
                List<d0> listE2 = c3792e.e();
                l.e(listE2, "substituted.valueParameters");
                List<d0> list2 = listE2;
                ArrayList arrayList = new ArrayList(m.y(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC3250C type2 = ((d0) it2.next()).getType();
                    l.e(type2, "it.type");
                    arrayList.add(f.c(type2));
                }
                int size = c3792e.e().size() - arrayList.size();
                boolean z4 = true;
                if (size == 0) {
                    List<d0> valueParameters = c3792e.e();
                    l.e(valueParameters, "valueParameters");
                    ArrayList<j> arrayListY0 = u.y0(arrayList, valueParameters);
                    if (arrayListY0.isEmpty()) {
                        return c3792e;
                    }
                    for (j jVar : arrayListY0) {
                        if (!l.a((C1199f) jVar.f9910a, ((d0) jVar.b).getName())) {
                        }
                    }
                    return c3792e;
                }
                List<d0> valueParameters2 = c3792e.e();
                l.e(valueParameters2, "valueParameters");
                List<d0> list3 = valueParameters2;
                ArrayList arrayList2 = new ArrayList(m.y(list3, 10));
                for (d0 d0Var : list3) {
                    C1199f name = d0Var.getName();
                    l.e(name, "it.name");
                    int index = d0Var.getIndex();
                    int i10 = index - size;
                    if (i10 >= 0 && (c1199f = (C1199f) arrayList.get(i10)) != null) {
                        name = c1199f;
                    }
                    arrayList2.add(d0Var.Q(c3792e, name, index));
                }
                AbstractC0820x.a aVarG0 = c3792e.G0(m0.b);
                if (arrayList.isEmpty()) {
                    z4 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((C1199f) it3.next()) == null) {
                            break;
                        }
                    }
                    z4 = false;
                }
                aVarG0.f2419v = Boolean.valueOf(z4);
                aVarG0.f2404g = arrayList2;
                aVarG0.e = c3792e.a();
                AbstractC0820x abstractC0820xD0 = super.D0(aVarG0);
                l.c(abstractC0820xD0);
                return abstractC0820xD0;
            }
        }
        return c3792e;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0772z
    public final boolean isExternal() {
        return false;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean s() {
        return false;
    }
}
