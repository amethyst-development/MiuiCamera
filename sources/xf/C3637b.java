package xf;

import Kf.B;
import Xe.m;
import ag.C1195b;
import ag.C1196c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: renamed from: xf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3637b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f30154a;
    public static final C1195b b;

    static {
        List listA = m.A(B.f4390a, B.f4394h, B.f4395i, B.f4391c, B.d, B.f4392f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(C1195b.j((C1196c) it.next()));
        }
        f30154a = linkedHashSet;
        b = C1195b.j(B.f4393g);
    }
}
