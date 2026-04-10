package Of;

import Ag.b;
import Bf.InterfaceC0752e;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends b.AbstractC0003b<InterfaceC0752e, We.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f6377a;
    public final /* synthetic */ Set<Object> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Lambda f6378c;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.l */
    /* JADX WARN: Multi-variable type inference failed */
    public w(e eVar, Set set, lf.l lVar) {
        this.f6377a = eVar;
        this.b = set;
        this.f6378c = (Lambda) lVar;
    }

    @Override // Ag.b.d
    public final /* bridge */ /* synthetic */ Object a() {
        return We.s.f9920a;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.jvm.internal.n, lf.l] */
    @Override // Ag.b.d
    public final boolean b(Object obj) {
        InterfaceC0752e current = (InterfaceC0752e) obj;
        kotlin.jvm.internal.l.f(current, "current");
        if (current == this.f6377a) {
            return true;
        }
        kg.i iVarO0 = current.o0();
        kotlin.jvm.internal.l.e(iVarO0, "current.staticScope");
        if (!(iVarO0 instanceof y)) {
            return true;
        }
        this.b.addAll((Collection) this.f6378c.invoke(iVarO0));
        return false;
    }
}
