package Q6;

import J6.C;
import U6.h;
import Z6.P;
import java.io.IOException;
import java.nio.file.Path;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends P<Path> {
    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.O(((Path) obj).toUri().toString());
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, h hVar) throws IOException {
        Path path = (Path) obj;
        H6.c cVarD = hVar.d(path, EnumC3751l.VALUE_STRING);
        cVarD.b = Path.class;
        H6.c cVarE = hVar.e(abstractC3745f, cVarD);
        abstractC3745f.O(path.toUri().toString());
        hVar.f(abstractC3745f, cVarE);
    }
}
