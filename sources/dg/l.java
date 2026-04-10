package dg;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.Y;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Comparator<InterfaceC0758k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f21531a = new l();

    public static int a(InterfaceC0758k interfaceC0758k) {
        if (i.m(interfaceC0758k)) {
            return 8;
        }
        if (interfaceC0758k instanceof InterfaceC0757j) {
            return 7;
        }
        if (interfaceC0758k instanceof M) {
            return ((M) interfaceC0758k).b0() == null ? 6 : 5;
        }
        if (interfaceC0758k instanceof InterfaceC0767u) {
            return ((InterfaceC0767u) interfaceC0758k).b0() == null ? 4 : 3;
        }
        if (interfaceC0758k instanceof InterfaceC0752e) {
            return 2;
        }
        return interfaceC0758k instanceof Y ? 1 : 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public final int compare(InterfaceC0758k interfaceC0758k, InterfaceC0758k interfaceC0758k2) {
        Integer numValueOf;
        InterfaceC0758k interfaceC0758k3 = interfaceC0758k;
        InterfaceC0758k interfaceC0758k4 = interfaceC0758k2;
        int iA = a(interfaceC0758k4) - a(interfaceC0758k3);
        if (iA != 0) {
            numValueOf = Integer.valueOf(iA);
        } else if (i.m(interfaceC0758k3) && i.m(interfaceC0758k4)) {
            numValueOf = 0;
        } else {
            int iCompareTo = interfaceC0758k3.getName().f10869a.compareTo(interfaceC0758k4.getName().f10869a);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
