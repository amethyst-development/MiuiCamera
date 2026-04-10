package V6;

import J6.InterfaceC0893c;
import y6.InterfaceC3664E;

/* JADX INFO: loaded from: classes2.dex */
public class h extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8988c;

    public h(U6.f fVar, InterfaceC0893c interfaceC0893c, String str) {
        super(fVar, interfaceC0893c);
        this.f8988c = str;
    }

    @Override // V6.t, U6.h
    public final String b() {
        return this.f8988c;
    }

    @Override // V6.b, U6.h
    public InterfaceC3664E.a c() {
        return InterfaceC3664E.a.f30248a;
    }

    /* JADX DEBUG: Method merged with bridge method: a(LJ6/c;)LU6/h; */
    /* JADX DEBUG: Method merged with bridge method: g(LJ6/c;)LV6/b; */
    @Override // V6.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public h a(InterfaceC0893c interfaceC0893c) {
        return this.b == interfaceC0893c ? this : new h(this.f9003a, interfaceC0893c, this.f8988c);
    }
}
