package Z6;

import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1135f extends Q<byte[]> {
    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return ((byte[]) obj).length == 0;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        byte[] bArr = (byte[]) obj;
        abstractC3745f.m(c6.f3931a.b.f4763g, bArr, 0, bArr.length);
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        byte[] bArr = (byte[]) obj;
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(bArr, EnumC3751l.VALUE_EMBEDDED_OBJECT));
        abstractC3745f.m(c6.f3931a.b.f4763g, bArr, 0, bArr.length);
        hVar.f(abstractC3745f, cVarE);
    }
}
