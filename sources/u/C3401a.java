package u;

import p.AbstractC3123a;
import p.C3125c;

/* JADX INFO: renamed from: u.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3401a implements AbstractC3123a.InterfaceC0375a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3125c f28594a;
    public final /* synthetic */ b b;

    public C3401a(b bVar, C3125c c3125c) {
        this.b = bVar;
        this.f28594a = c3125c;
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        boolean z4 = this.f28594a.k() == 1.0f;
        b bVar = this.b;
        if (z4 != bVar.f28612u) {
            bVar.f28612u = z4;
            bVar.f28604m.invalidateSelf();
        }
    }
}
