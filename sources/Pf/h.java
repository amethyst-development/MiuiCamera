package Pf;

import A3.s2;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Cg.p;
import We.j;
import Xe.m;
import Xe.u;
import cg.C1456d;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kg.i;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.I;
import rg.J;
import rg.Y;
import rg.f0;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends AbstractC3275w implements I {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(J lowerBound, J upperBound) {
        super(lowerBound, upperBound);
        l.f(lowerBound, "lowerBound");
        l.f(upperBound, "upperBound");
        sg.d.f28356a.d(lowerBound, upperBound);
    }

    public static final ArrayList N0(C1456d c1456d, AbstractC3250C abstractC3250C) {
        List<f0> listB0 = abstractC3250C.B0();
        ArrayList arrayList = new ArrayList(m.y(listB0, 10));
        Iterator<T> it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(c1456d.e0((f0) it.next()));
        }
        return arrayList;
    }

    public static final String O0(String missingDelimiterValue, String str) {
        String strSubstring;
        if (!p.R(missingDelimiterValue, '<')) {
            return missingDelimiterValue;
        }
        StringBuilder sb2 = new StringBuilder();
        l.f(missingDelimiterValue, "<this>");
        l.f(missingDelimiterValue, "missingDelimiterValue");
        int iV = p.V(missingDelimiterValue, '<', 0, false, 6);
        if (iV == -1) {
            strSubstring = missingDelimiterValue;
        } else {
            strSubstring = missingDelimiterValue.substring(0, iV);
            l.e(strSubstring, "substring(...)");
        }
        sb2.append(strSubstring);
        sb2.append('<');
        sb2.append(str);
        sb2.append('>');
        sb2.append(p.k0('>', missingDelimiterValue, missingDelimiterValue));
        return sb2.toString();
    }

    @Override // rg.q0
    public final q0 H0(boolean z4) {
        return new h(this.b.H0(z4), this.f28034c.H0(z4));
    }

    @Override // rg.q0
    public final q0 J0(Y newAttributes) {
        l.f(newAttributes, "newAttributes");
        return new h(this.b.J0(newAttributes), this.f28034c.J0(newAttributes));
    }

    @Override // rg.AbstractC3275w
    public final J K0() {
        return this.b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // rg.AbstractC3275w
    public final String L0(C1456d c1456d, C1456d c1456d2) {
        J j10 = this.b;
        String strY = c1456d.Y(j10);
        J j11 = this.f28034c;
        String strY2 = c1456d.Y(j11);
        if (c1456d2.d.n()) {
            return "raw (" + strY + ".." + strY2 + ')';
        }
        if (j11.B0().isEmpty()) {
            return c1456d.F(strY, strY2, s2.i(this));
        }
        ArrayList arrayListN0 = N0(c1456d, j10);
        ArrayList arrayListN02 = N0(c1456d, j11);
        String strA0 = u.a0(arrayListN0, ", ", null, null, g.f7947a, 30);
        ArrayList<j> arrayListY0 = u.y0(arrayListN0, arrayListN02);
        if (arrayListY0.isEmpty()) {
            strY2 = O0(strY2, strA0);
        } else {
            for (j jVar : arrayListY0) {
                String str = (String) jVar.f9910a;
                String str2 = (String) jVar.b;
                if (!l.a(str, p.d0(str2, "out ")) && !str2.equals(CloudFilterItem.FILTER_TYPE_ALL)) {
                    break;
                }
            }
            strY2 = O0(strY2, strA0);
        }
        String strO0 = O0(strY, strA0);
        return l.a(strO0, strY2) ? strO0 : c1456d.F(strO0, strY2, s2.i(this));
    }

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final AbstractC3275w F0(sg.g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new h((J) kotlinTypeRefiner.c(this.b), (J) kotlinTypeRefiner.c(this.f28034c));
    }

    @Override // rg.AbstractC3275w, rg.AbstractC3250C
    public final i l() {
        InterfaceC0755h interfaceC0755hC = D0().c();
        InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
        if (interfaceC0752e != null) {
            i iVarU = interfaceC0752e.U(new f());
            l.e(iVarU, "classDescriptor.getMemberScope(RawSubstitution())");
            return iVarU;
        }
        throw new IllegalStateException(("Incorrect classifier: " + D0().c()).toString());
    }
}
