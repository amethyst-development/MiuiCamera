package cf;

import af.InterfaceC1188e;
import af.InterfaceC1191h;

/* JADX INFO: renamed from: cf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1445b implements InterfaceC1188e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1445b f11835a = new C1445b();

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
