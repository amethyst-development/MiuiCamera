package tg;

import Bf.B;
import Bf.I;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0760m;
import Cf.h;
import Xe.w;
import ag.C1196c;
import ag.C1199f;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: tg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3387c implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3387c f28542a = new C3387c();
    public static final C1199f b = C1199f.i("<Error module>");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f28543c = w.f10168a;
    public static final yf.d d = yf.d.f30421f;

    @Override // Bf.B
    public final <T> T D(G capability) {
        l.f(capability, "capability");
        return null;
    }

    @Override // Bf.B
    public final List<B> L() {
        return f28543c;
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k a() {
        return this;
    }

    @Override // Bf.InterfaceC0758k
    public final InterfaceC0758k d() {
        return null;
    }

    @Override // Bf.B
    public final Collection<C1196c> g(C1196c fqName, lf.l<? super C1199f, Boolean> nameFilter) {
        l.f(fqName, "fqName");
        l.f(nameFilter, "nameFilter");
        return w.f10168a;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return h.a.f1738a;
    }

    @Override // Bf.InterfaceC0758k
    public final C1199f getName() {
        return b;
    }

    @Override // Bf.B
    public final yf.j j() {
        return d;
    }

    @Override // Bf.InterfaceC0758k
    public final <R, D> R n0(InterfaceC0760m<R, D> interfaceC0760m, D d10) {
        return null;
    }

    @Override // Bf.B
    public final boolean t(B targetModule) {
        l.f(targetModule, "targetModule");
        return false;
    }

    @Override // Bf.B
    public final I x(C1196c fqName) {
        l.f(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }
}
