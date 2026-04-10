package com.android.camera.jcodec;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.nio.ByteBuffer;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.b;

/* JADX INFO: loaded from: classes2.dex */
public class MHdrBox extends Box {
    private static final String FOURCC = "mhdr";
    private byte[] data;

    public MHdrBox(b bVar) {
        super(bVar);
    }

    public static MHdrBox createHdrBox(byte[] bArr) {
        MHdrBox mHdrBox = new MHdrBox(b.a(0L, FOURCC));
        mHdrBox.data = bArr;
        return mHdrBox;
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

    @JacocoForceIgnore
    public byte[] getData() {
        return this.data;
    }

    @Override // org.jcodec.containers.mp4.boxes.Box
    @JacocoForceIgnore
    public void parse(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBuffer.position(byteBuffer.limit());
        this.data = mj.b.h(byteBufferDuplicate);
    }
}
