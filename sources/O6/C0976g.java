package O6;

import java.io.IOException;
import java.nio.ByteBuffer;
import z6.AbstractC3748i;
import z6.C3741b;

/* JADX INFO: renamed from: O6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0976g extends E<ByteBuffer> {
    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        abstractC3748i.getClass();
        return ByteBuffer.wrap(abstractC3748i.h(C3741b.f30567a));
    }

    @Override // O6.E, J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        b7.h hVar = new b7.h(byteBuffer);
        abstractC3748i.Z(gVar.f3950c.b.f4763g, hVar);
        hVar.close();
        return byteBuffer;
    }

    @Override // O6.E, J6.j
    public final a7.f n() {
        return a7.f.f10723k;
    }
}
