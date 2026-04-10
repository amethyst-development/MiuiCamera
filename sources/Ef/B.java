package Ef;

import ag.C1196c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kg.b;
import kg.i;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class B extends Lambda implements InterfaceC2906a<kg.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f2247a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C c6) {
        super(0);
        this.f2247a = c6;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final kg.i invoke() {
        C c6 = this.f2247a;
        if (c6.isEmpty()) {
            return i.b.b;
        }
        List<Bf.E> listH = c6.H();
        ArrayList arrayList = new ArrayList(Xe.m.y(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(((Bf.E) it.next()).l());
        }
        I i10 = c6.f2249c;
        C1196c c1196c = c6.d;
        return b.a.a("package view scope for " + c1196c + " in " + i10.getName(), Xe.u.g0(new T(i10, c1196c), arrayList));
    }
}
