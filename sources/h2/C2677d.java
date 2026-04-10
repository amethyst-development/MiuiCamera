package h2;

import h2.C2680g;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import kc.C2847b;
import o3.C3084g;

/* JADX INFO: renamed from: h2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2677d implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22307a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C2677d(Object obj, int i10) {
        this.f22307a = i10;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f22307a) {
            case 0:
                C2680g c2680g = (C2680g) this.b;
                c2680g.getClass();
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    C2680g.a aVar = (C2680g.a) it.next();
                    C3084g c3084g = aVar.b;
                    it.remove();
                    if (c2680g.b == null) {
                        HashSet hashSet = new HashSet();
                        c2680g.b = hashSet;
                        hashSet.add(Integer.valueOf(aVar.b.b));
                    }
                }
                break;
            default:
                C2847b.C0328b c0328b = (C2847b.C0328b) this.b;
                c0328b.f23300h = null;
                c0328b.h(obj, (Throwable) obj2);
                break;
        }
    }
}
