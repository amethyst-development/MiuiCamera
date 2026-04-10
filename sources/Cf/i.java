package Cf;

import Cf.h;
import ag.C1196c;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f1739a;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends Cf.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public i(List<? extends c> list) {
        this.f1739a = list;
    }

    @Override // Cf.h
    public final c a(C1196c c1196c) {
        return h.b.a(this, c1196c);
    }

    @Override // Cf.h
    public final boolean e(C1196c c1196c) {
        return h.b.b(this, c1196c);
    }

    @Override // Cf.h
    public final boolean isEmpty() {
        return this.f1739a.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<c> iterator() {
        return this.f1739a.iterator();
    }

    public final String toString() {
        return this.f1739a.toString();
    }
}
