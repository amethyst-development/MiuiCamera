package tg;

import Bf.InterfaceC0755h;
import Bf.Z;
import Xe.w;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.a0;

/* JADX INFO: renamed from: tg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3391g implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC3392h f28549a;
    public final String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28550c;

    public C3391g(EnumC3392h kind, String... formatParams) {
        l.f(kind, "kind");
        l.f(formatParams, "formatParams");
        this.f28549a = kind;
        this.b = formatParams;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f28550c = String.format("[Error type: %s]", Arrays.copyOf(new Object[]{String.format(kind.f28579a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // rg.a0
    public final InterfaceC0755h c() {
        C3393i.f28580a.getClass();
        return C3393i.f28581c;
    }

    @Override // rg.a0
    public final boolean d() {
        return false;
    }

    @Override // rg.a0
    public final Collection<AbstractC3250C> g() {
        return w.f10168a;
    }

    @Override // rg.a0
    public final List<Z> getParameters() {
        return w.f10168a;
    }

    @Override // rg.a0
    public final yf.j j() {
        yf.d dVar = yf.d.f30421f;
        return yf.d.f30421f;
    }

    public final String toString() {
        return this.f28550c;
    }
}
