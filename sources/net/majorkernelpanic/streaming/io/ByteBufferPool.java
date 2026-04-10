package net.majorkernelpanic.streaming.io;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface ByteBufferPool {
    ByteBuffer acquire(int i10, boolean z4);

    void clear();

    default ByteBuffer newByteBuffer(int i10, boolean z4) {
        return z4 ? ByteBuffer.allocateDirect(i10) : ByteBuffer.allocate(i10);
    }

    void release(ByteBuffer byteBuffer);

    void statistics();
}
