package rg;

import Bf.InterfaceC0755h;

/* JADX INFO: renamed from: rg.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3278z extends i0 {
    public final Bf.Z[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0[] f28035c;
    public final boolean d;

    public C3278z() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3278z(Bf.Z[] parameters, f0[] arguments, boolean z4) {
        kotlin.jvm.internal.l.f(parameters, "parameters");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        this.b = parameters;
        this.f28035c = arguments;
        this.d = z4;
    }

    @Override // rg.i0
    public final boolean b() {
        return this.d;
    }

    @Override // rg.i0
    public final f0 d(AbstractC3250C abstractC3250C) {
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        Bf.Z z4 = interfaceC0755hC instanceof Bf.Z ? (Bf.Z) interfaceC0755hC : null;
        if (z4 == null) {
            return null;
        }
        int index = z4.getIndex();
        Bf.Z[] zArr = this.b;
        if (index >= zArr.length || !kotlin.jvm.internal.l.a(zArr[index].i(), z4.i())) {
            return null;
        }
        return this.f28035c[index];
    }

    @Override // rg.i0
    public final boolean e() {
        return this.f28035c.length == 0;
    }
}
