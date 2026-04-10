package vf;

import java.util.Comparator;

/* JADX INFO: renamed from: vf.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3545o implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3549s f29572a;

    public C3545o(C3549s c3549s) {
        this.f29572a = c3549s;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C3549s tmp0 = this.f29572a;
        kotlin.jvm.internal.l.f(tmp0, "$tmp0");
        return ((Number) tmp0.mo1invoke(obj, obj2)).intValue();
    }
}
