package t;

import androidx.annotation.Nullable;
import m.C2938j;
import o.InterfaceC3066b;
import s.C3285b;

/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28417a;
    public final C3285b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3285b f28418c;
    public final s.k d;
    public final boolean e;

    public l(String str, C3285b c3285b, C3285b c3285b2, s.k kVar, boolean z4) {
        this.f28417a = str;
        this.b = c3285b;
        this.f28418c = c3285b2;
        this.d = kVar;
        this.e = z4;
    }

    @Override // t.InterfaceC3359b
    @Nullable
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.o(c2938j, bVar, this);
    }
}
