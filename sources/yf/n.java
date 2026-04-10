package yf;

import Bf.A;
import Bf.C0764q;
import Bf.InterfaceC0767u;
import Ef.C0809l;
import Ef.J;
import Ef.X;
import Ef.r;
import ag.C1199f;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import qg.c;
import rg.C3266m;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f30507a;

    static {
        C3393i c3393i = C3393i.f28580a;
        r rVar = new r(C3393i.b, m.e);
        C1199f c1199fF = m.f30445f.f();
        c.a aVar = qg.c.e;
        J j10 = new J(rVar, c1199fF, aVar);
        j10.f2266h = A.d;
        C0764q.h hVar = C0764q.e;
        if (hVar == null) {
            J.z0(9);
            throw null;
        }
        j10.f2267i = hVar;
        List listQ = Bg.l.q(X.F0(j10, 2, C1199f.f(ExifInterface.GPS_DIRECTION_TRUE), 0, aVar));
        if (j10.f2269k != null) {
            throw new IllegalStateException("Type parameters are already set for " + j10.getName());
        }
        ArrayList arrayList = new ArrayList(listQ);
        j10.f2269k = arrayList;
        j10.f2268j = new C3266m(j10, arrayList, j10.f2270l, j10.f2271m);
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            J.z0(13);
            throw null;
        }
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            ((C0809l) ((InterfaceC0767u) it.next())).K0(j10.m());
        }
        f30507a = j10;
    }
}
