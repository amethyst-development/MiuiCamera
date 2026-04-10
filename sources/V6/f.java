package V6;

import J6.InterfaceC0893c;
import y6.InterfaceC3664E;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8985c;

    public f(U6.f fVar, InterfaceC0893c interfaceC0893c, String str) {
        super(fVar, interfaceC0893c);
        this.f8985c = str;
    }

    @Override // U6.h
    public final U6.h a(InterfaceC0893c interfaceC0893c) {
        return this.b == interfaceC0893c ? this : new f(this.f9003a, interfaceC0893c, this.f8985c);
    }

    @Override // V6.t, U6.h
    public final String b() {
        return this.f8985c;
    }

    @Override // U6.h
    public final InterfaceC3664E.a c() {
        return InterfaceC3664E.a.d;
    }
}
