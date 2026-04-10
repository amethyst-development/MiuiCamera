package pg;

import A3.s2;
import Cf.h;
import ag.C1196c;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;

/* JADX INFO: renamed from: pg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3161a implements Cf.h {
    public static final /* synthetic */ InterfaceC3339k<Object>[] b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.i f27487a;

    static {
        E e = D.f23411a;
        b = new InterfaceC3339k[]{e.f(new v(e.b(C3161a.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public C3161a(qg.l storageManager, InterfaceC2906a<? extends List<? extends Cf.c>> interfaceC2906a) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        this.f27487a = storageManager.e(interfaceC2906a);
    }

    @Override // Cf.h
    public final Cf.c a(C1196c c1196c) {
        return h.b.a(this, c1196c);
    }

    @Override // Cf.h
    public final boolean e(C1196c c1196c) {
        return h.b.b(this, c1196c);
    }

    @Override // Cf.h
    public boolean isEmpty() {
        return ((List) s2.k(this.f27487a, b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Cf.c> iterator() {
        return ((List) s2.k(this.f27487a, b[0])).iterator();
    }
}
