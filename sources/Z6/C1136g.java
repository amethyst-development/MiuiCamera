package Z6;

import java.io.IOException;
import java.nio.ByteBuffer;
import z6.AbstractC3745f;
import z6.C3741b;

/* JADX INFO: renamed from: Z6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1136g extends P<ByteBuffer> {
    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer.hasArray()) {
            int iPosition = byteBuffer.position();
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset() + iPosition;
            int iLimit = byteBuffer.limit() - iPosition;
            abstractC3745f.getClass();
            abstractC3745f.m(C3741b.f30567a, bArrArray, iArrayOffset, iLimit);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        if (byteBufferAsReadOnlyBuffer.position() > 0) {
            byteBufferAsReadOnlyBuffer.rewind();
        }
        b7.g gVar = new b7.g(byteBufferAsReadOnlyBuffer);
        int iRemaining = byteBufferAsReadOnlyBuffer.remaining();
        abstractC3745f.getClass();
        abstractC3745f.l(C3741b.f30567a, gVar, iRemaining);
        gVar.close();
    }
}
