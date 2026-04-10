package hg;

import Ag.b;
import Bf.InterfaceC0748a;
import Bf.d0;
import Xe.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: hg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2717a implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2717a f22505a = new C2717a();

    @Override // Ag.b.c
    public final Iterable f(Object obj) {
        int i10 = C2718b.f22506a;
        Collection<? extends InterfaceC0748a> collectionK = ((d0) obj).k();
        ArrayList arrayList = new ArrayList(m.y(collectionK, 10));
        Iterator<T> it = collectionK.iterator();
        while (it.hasNext()) {
            arrayList.add(((d0) it.next()).a());
        }
        return arrayList;
    }
}
