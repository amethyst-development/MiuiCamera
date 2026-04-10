package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class MtagBox extends Box {
    private static final String FOURCC = "mtag";
    private byte[] data;

    public MtagBox(b bVar) {
        super(bVar);
    }

    public static MtagBox createMtagBox(byte[] bArr) {
        MtagBox mtagBox = new MtagBox(b.a(0L, FOURCC));
        mtagBox.data = bArr;
        return mtagBox;
    }

    public static String fourcc() {
        return FOURCC;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void doWrite(ByteBuffer byteBuffer) {
        byteBuffer.put(this.data);
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public int estimateSize() {
        return this.data.length + 8;
    }

    public byte[] getData() {
        return this.data;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    public void parse(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBuffer.position(byteBuffer.limit());
        this.data = mj.b.h(byteBufferDuplicate);
    }
}
