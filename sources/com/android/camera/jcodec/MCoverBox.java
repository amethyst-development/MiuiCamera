package com.android.camera.jcodec;

import java.nio.ByteBuffer;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.b;

/* JADX INFO: loaded from: classes2.dex */
public class MCoverBox extends Box {
    private static final String FOURCC = "mcvr";
    private byte[] data;

    public MCoverBox(b bVar) {
        super(bVar);
    }

    public static MCoverBox createCoverBox(byte[] bArr) {
        MCoverBox mCoverBox = new MCoverBox(b.a(0L, FOURCC));
        mCoverBox.data = bArr;
        return mCoverBox;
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
