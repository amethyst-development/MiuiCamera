package vf;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3513E extends Lambda implements InterfaceC2906a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3511C<Object> f29457a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3513E(C3511C<Object> c3511c) {
        super(0);
        this.f29457a = c3511c;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        C3511C<Object> c3511c = this.f29457a;
        return c3511c.p(c3511c.o(), null);
    }
}
