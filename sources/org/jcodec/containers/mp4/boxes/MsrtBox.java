package org.jcodec.containers.mp4.boxes;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public class MsrtBox extends Box {
    private static final String FOURCC = "msrt";
    private byte[] data;

    public MsrtBox(b bVar) {
        super(bVar);
    }

    public static MsrtBox createMsrtBox(byte[] bArr) {
        MsrtBox msrtBox = new MsrtBox(b.a(0L, FOURCC));
        msrtBox.data = bArr;
        return msrtBox;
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
