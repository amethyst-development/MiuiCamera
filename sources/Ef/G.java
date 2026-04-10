package Ef;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class G extends Lambda implements InterfaceC2906a<C0812o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f2256a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(I i10) {
        super(0);
        this.f2256a = i10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final C0812o invoke() {
        I i10 = this.f2256a;
        F f10 = i10.f2260g;
        if (f10 == null) {
            StringBuilder sb2 = new StringBuilder("Dependencies of module ");
            String str = i10.getName().f10869a;
            kotlin.jvm.internal.l.e(str, "name.toString()");
            sb2.append(str);
            sb2.append(" were not set before querying module content");
            throw new AssertionError(sb2.toString());
        }
        List list = (List) f10.f2255a;
        i10.z0();
        list.contains(i10);
        List list2 = list;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((I) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Bf.F f11 = ((I) it2.next()).f2261h;
            kotlin.jvm.internal.l.c(f11);
            arrayList.add(f11);
        }
        return new C0812o(arrayList, "CompositeProvider@ModuleDescriptor for " + i10.getName());
    }
}
