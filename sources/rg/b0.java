package rg;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<a0, f0> f28002c;
    public final /* synthetic */ boolean d;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<rg.a0, ? extends rg.f0> */
    /* JADX WARN: Multi-variable type inference failed */
    public b0(Map<a0, ? extends f0> map, boolean z4) {
        this.f28002c = map;
        this.d = z4;
    }

    @Override // rg.i0
    public final boolean a() {
        return this.d;
    }

    @Override // rg.i0
    public final boolean e() {
        return this.f28002c.isEmpty();
    }

    @Override // rg.c0
    public final f0 g(a0 key) {
        kotlin.jvm.internal.l.f(key, "key");
        return this.f28002c.get(key);
    }
}
